// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class ywd {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r6 == (-1)) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jj2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!cif.c(newPullParser, "x:xmpmeta")) {
            throw p88.a("Couldn't find xmp metadata", null);
        }
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (cif.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = cif.a(newPullParser, a[i2]);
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
                            String a3 = cif.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                jv5 jv5Var2 = lv5.b;
                                gk9Var = gk9.e;
                                break;
                            }
                            String a4 = cif.a(newPullParser, c[i]);
                            if (a4 != null) {
                                gk9Var = lv5.v(new dp7("image/jpeg", "Primary", 0L, 0L), new dp7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (cif.c(newPullParser, "Container:Directory")) {
                gk9Var = b(newPullParser, "Container", "Item");
            } else if (cif.c(newPullParser, "GContainer:Directory")) {
                gk9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (cif.b(newPullParser, "x:xmpmeta")) {
                if (!gk9Var.isEmpty()) {
                    return new jj2(j, gk9Var, b2);
                }
            }
        }
        return null;
    }

    public static gk9 b(XmlPullParser xmlPullParser, String str, String str2) {
        iv5 p = lv5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (cif.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = cif.a(xmlPullParser, concat3);
                String a3 = cif.a(xmlPullParser, concat4);
                String a4 = cif.a(xmlPullParser, concat5);
                String a5 = cif.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return gk9.e;
                }
                p.c(new dp7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!cif.b(xmlPullParser, concat2));
        return p.f();
    }
}
