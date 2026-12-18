// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class y3e {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r6 == (-1)) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mk2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!spf.c(newPullParser, "x:xmpmeta")) {
            throw md8.a("Couldn't find xmp metadata", null);
        }
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (spf.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = spf.a(newPullParser, a[i2]);
                    if (a2 == null) {
                        i2++;
                    } else {
                        if (Integer.parseInt(a2) != 1) {
                            break;
                        }
                        int i3 = 0;
                        while (true) {
                            if (i3 >= 4) {
                                break;
                            }
                            String a3 = spf.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                xu4 xu4Var2 = uz5.b;
                                hp9Var = hp9.e;
                                break;
                            }
                            String a4 = spf.a(newPullParser, c[i]);
                            if (a4 != null) {
                                hp9Var = uz5.v(new st7("image/jpeg", "Primary", 0L, 0L), new st7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (spf.c(newPullParser, "Container:Directory")) {
                hp9Var = b(newPullParser, "Container", "Item");
            } else if (spf.c(newPullParser, "GContainer:Directory")) {
                hp9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (spf.b(newPullParser, "x:xmpmeta")) {
                if (!hp9Var.isEmpty()) {
                    return new mk2(j, hp9Var, b2);
                }
            }
        }
        return null;
    }

    public static hp9 b(XmlPullParser xmlPullParser, String str, String str2) {
        sz5 p = uz5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (spf.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = spf.a(xmlPullParser, concat3);
                String a3 = spf.a(xmlPullParser, concat4);
                String a4 = spf.a(xmlPullParser, concat5);
                String a5 = spf.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return hp9.e;
                }
                p.c(new st7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!spf.b(xmlPullParser, concat2));
        return p.g();
    }
}
