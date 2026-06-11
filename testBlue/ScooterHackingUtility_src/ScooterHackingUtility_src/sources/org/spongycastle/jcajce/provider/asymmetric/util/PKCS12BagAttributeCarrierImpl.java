package org.spongycastle.jcajce.provider.asymmetric.util;

import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import l4.e;
import l4.j;
import l4.q;
import w5.n;

/* loaded from: classes.dex */
public class PKCS12BagAttributeCarrierImpl implements n {
    private Hashtable pkcs12Attributes;
    private Vector pkcs12Ordering;

    public PKCS12BagAttributeCarrierImpl() {
        this(new Hashtable(), new Vector());
    }

    PKCS12BagAttributeCarrierImpl(Hashtable hashtable, Vector vector) {
        this.pkcs12Attributes = hashtable;
        this.pkcs12Ordering = vector;
    }

    Hashtable getAttributes() {
        return this.pkcs12Attributes;
    }

    public e getBagAttribute(l4.n nVar) {
        return (e) this.pkcs12Attributes.get(nVar);
    }

    public Enumeration getBagAttributeKeys() {
        return this.pkcs12Ordering.elements();
    }

    Vector getOrdering() {
        return this.pkcs12Ordering;
    }

    public void readObject(ObjectInputStream objectInputStream) {
        Object readObject = objectInputStream.readObject();
        if (readObject instanceof Hashtable) {
            this.pkcs12Attributes = (Hashtable) readObject;
            this.pkcs12Ordering = (Vector) objectInputStream.readObject();
            return;
        }
        j jVar = new j((byte[]) readObject);
        while (true) {
            l4.n nVar = (l4.n) jVar.C();
            if (nVar != null) {
                setBagAttribute(nVar, jVar.C());
            } else {
                return;
            }
        }
    }

    public void setBagAttribute(l4.n nVar, e eVar) {
        if (this.pkcs12Attributes.containsKey(nVar)) {
            this.pkcs12Attributes.put(nVar, eVar);
            return;
        }
        this.pkcs12Attributes.put(nVar, eVar);
        this.pkcs12Ordering.addElement(nVar);
    }

    int size() {
        return this.pkcs12Ordering.size();
    }

    public void writeObject(ObjectOutputStream objectOutputStream) {
        if (this.pkcs12Ordering.size() == 0) {
            objectOutputStream.writeObject(new Hashtable());
            objectOutputStream.writeObject(new Vector());
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        q qVar = new q(byteArrayOutputStream);
        Enumeration bagAttributeKeys = getBagAttributeKeys();
        while (bagAttributeKeys.hasMoreElements()) {
            l4.n nVar = (l4.n) bagAttributeKeys.nextElement();
            qVar.j(nVar);
            qVar.j((e) this.pkcs12Attributes.get(nVar));
        }
        objectOutputStream.writeObject(byteArrayOutputStream.toByteArray());
    }
}
