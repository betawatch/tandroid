// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class zqd {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r6 == (-1)) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ti2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!ccf.c(newPullParser, "x:xmpmeta")) {
            throw u48.a("Couldn't find xmp metadata", null);
        }
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            if (ccf.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = ccf.a(newPullParser, a[i2]);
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
                            String a3 = ccf.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                ws5 ws5Var2 = ys5.b;
                                ig9Var = ig9.e;
                                break;
                            }
                            String a4 = ccf.a(newPullParser, c[i]);
                            if (a4 != null) {
                                ig9Var = ys5.v(new fm7("image/jpeg", "Primary", 0L, 0L), new fm7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (ccf.c(newPullParser, "Container:Directory")) {
                ig9Var = b(newPullParser, "Container", "Item");
            } else if (ccf.c(newPullParser, "GContainer:Directory")) {
                ig9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (ccf.b(newPullParser, "x:xmpmeta")) {
                if (!ig9Var.isEmpty()) {
                    return new ti2(j, (Object) ig9Var, (byte) 3);
                }
            }
        }
        return null;
    }

    public static ig9 b(XmlPullParser xmlPullParser, String str, String str2) {
        vs5 p = ys5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (ccf.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = ccf.a(xmlPullParser, concat3);
                String a3 = ccf.a(xmlPullParser, concat4);
                String a4 = ccf.a(xmlPullParser, concat5);
                String a5 = ccf.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return ig9.e;
                }
                p.c(new fm7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!ccf.b(xmlPullParser, concat2));
        return p.f();
    }
}
