// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class ypf {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r6 == (-1)) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static gl2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!bch.c(newPullParser, "x:xmpmeta")) {
            throw we8.a("Couldn't find xmp metadata", null);
        }
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (bch.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = bch.a(newPullParser, a[i2]);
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
                            String a3 = bch.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                vv4 vv4Var2 = t06.b;
                                tq9Var = tq9.e;
                                break;
                            }
                            String a4 = bch.a(newPullParser, c[i]);
                            if (a4 != null) {
                                tq9Var = t06.v(new av7("image/jpeg", "Primary", 0L, 0L), new av7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (bch.c(newPullParser, "Container:Directory")) {
                tq9Var = b(newPullParser, "Container", "Item");
            } else if (bch.c(newPullParser, "GContainer:Directory")) {
                tq9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (bch.b(newPullParser, "x:xmpmeta")) {
                if (!tq9Var.isEmpty()) {
                    return new gl2(j, tq9Var, b2);
                }
            }
        }
        return null;
    }

    public static tq9 b(XmlPullParser xmlPullParser, String str, String str2) {
        r06 p = t06.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (bch.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = bch.a(xmlPullParser, concat3);
                String a3 = bch.a(xmlPullParser, concat4);
                String a4 = bch.a(xmlPullParser, concat5);
                String a5 = bch.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return tq9.e;
                }
                p.c(new av7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!bch.b(xmlPullParser, concat2));
        return p.g();
    }
}
