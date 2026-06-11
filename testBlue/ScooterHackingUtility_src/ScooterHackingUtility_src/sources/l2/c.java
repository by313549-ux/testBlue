package l2;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.io.InputStream;
import n2.a;
import n2.f;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p2.b;
import q2.d;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c {
    private static void a(XmlPullParser xmlPullParser, a aVar, a aVar2) {
        if (xmlPullParser != null && aVar != null) {
            while (xmlPullParser.getEventType() != 1) {
                if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("release")) {
                    c(xmlPullParser, aVar, aVar2);
                }
                xmlPullParser.next();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static a b(Context context, int i8, a aVar, f fVar) {
        XmlPullParser xmlPullParser;
        try {
            String resourceTypeName = context.getResources().getResourceTypeName(i8);
            if (resourceTypeName.equals("raw")) {
                InputStream openRawResource = context.getResources().openRawResource(i8);
                xmlPullParser = Xml.newPullParser();
                xmlPullParser.setInput(openRawResource, null);
            } else if (resourceTypeName.equals("xml")) {
                xmlPullParser = context.getResources().getXml(i8);
            } else {
                throw new RuntimeException("Wrong changelog resource type, provide xml or raw resource!");
            }
            a aVar2 = new a();
            a(xmlPullParser, aVar2, aVar);
            aVar2.c(fVar);
            return aVar2;
        } catch (IOException e8) {
            Log.d("Changelog Library", "IOException with changelog.xml", e8);
            throw e8;
        } catch (XmlPullParserException e9) {
            Log.d("Changelog Library", "XmlPullParseException while parsing changelog file", e9);
            throw e9;
        }
    }

    private static void c(XmlPullParser xmlPullParser, a aVar, a aVar2) {
        if (xmlPullParser != null && aVar != null) {
            xmlPullParser.require(2, null, "release");
            String attributeValue = xmlPullParser.getAttributeValue(null, "versionName");
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "versionCode");
            int i8 = -1;
            if (attributeValue2 != null) {
                try {
                    i8 = Integer.parseInt(attributeValue2);
                } catch (NumberFormatException unused) {
                    Log.w("Changelog Library", String.format("Could not parse versionCode value '%s' to an Integer, found following value: '%s'. Filtering based on versionCode can't work in this case!", new Object[0]));
                }
            }
            String attributeValue3 = xmlPullParser.getAttributeValue(null, "date");
            String attributeValue4 = xmlPullParser.getAttributeValue(null, "filter");
            if (attributeValue == null) {
                attributeValue = aVar2.i(i8);
            }
            b bVar = new b(attributeValue, i8, attributeValue3, attributeValue4);
            aVar.a(bVar);
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    d a8 = d.b().a(xmlPullParser.getName());
                    if (a8 != null) {
                        d(a8, xmlPullParser, aVar, bVar);
                    }
                }
            }
        }
    }

    private static void d(d dVar, XmlPullParser xmlPullParser, a aVar, b bVar) {
        if (xmlPullParser != null && aVar != null) {
            String str = null;
            String attributeValue = xmlPullParser.getAttributeValue(null, "title");
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "filter");
            boolean equalsIgnoreCase = "summary".equalsIgnoreCase(xmlPullParser.getAttributeValue(null, "type"));
            if (xmlPullParser.next() == 4) {
                str = xmlPullParser.getText();
                if (str != null) {
                    xmlPullParser.nextTag();
                } else {
                    throw new o2.d("ChangeLogText required in changeLogText node");
                }
            }
            bVar.d(new p2.c(bVar, dVar, attributeValue, str, attributeValue2, equalsIgnoreCase));
        }
    }
}
