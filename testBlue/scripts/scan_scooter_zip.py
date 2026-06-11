import zipfile, io, json, sys, os
zip_path = r'd:\project\client\testBlue\ScooterHackingUtility_src.zip'
if not os.path.exists(zip_path):
    print('ERROR: zip not found:', zip_path)
    sys.exit(2)

def scan_zipfile_bytes(bts, prefix):
    try:
        z = zipfile.ZipFile(io.BytesIO(bts))
    except Exception as e:
        # not a zip
        return []
    results = []
    for name in z.namelist():
        lname = name.lower()
        if lname.endswith('info.json'):
            try:
                data = z.read(name).decode('utf-8')
                j = json.loads(data)
                results.append((prefix + name, 'info.json', j))
            except Exception as e:
                results.append((prefix + name, 'info.json', 'PARSE_ERROR'))
        if os.path.basename(lname) in ('firm.bin','firm.bin.enc'):
            results.append((prefix + name, os.path.basename(lname), len(z.read(name))))
        # also if nested zip, note it
        if lname.endswith('.zip') or lname.endswith('.apk'):
            results.append((prefix + name, 'nested_zip', None))
    return results

print('Scanning:', zip_path)
with zipfile.ZipFile(zip_path) as z:
    names = z.namelist()
    print('Total entries:', len(names))
    candidates = []
    for name in names:
        ln = name.lower()
        if ln.endswith('info.json'):
            try:
                data = z.read(name).decode('utf-8')
                j = json.loads(data)
                candidates.append((name, 'info.json', j))
            except Exception as e:
                candidates.append((name, 'info.json', 'PARSE_ERROR'))
        if os.path.basename(ln) in ('firm.bin','firm.bin.enc'):
            candidates.append((name, os.path.basename(ln), len(z.read(name))))
        if ln.endswith('.zip') or ln.endswith('.apk'):
            # scan nested
            try:
                nested_bytes = z.read(name)
                nested = scan_zipfile_bytes(nested_bytes, name + '/')
                if nested:
                    candidates.extend(nested)
            except Exception:
                pass

    if not candidates:
        print('No firmware candidates (info.json or FIRM.bin) found inside the zip.')
    else:
        print('Found candidates:')
        for c in candidates:
            print(' -', c[0], c[1])
            if c[1] == 'info.json' and isinstance(c[2], dict):
                # print summary
                print('   schemaVersion:', c[2].get('schemaVersion'))
                fw = c[2].get('firmware')
                if fw:
                    print('   firmware.type:', fw.get('type'), 'model:', fw.get('model'), 'displayName:', fw.get('displayName'))

print('Done')
