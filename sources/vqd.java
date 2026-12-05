// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class vqd {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r6 == (-1)) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static oi2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!wbf.c(newPullParser, "x:xmpmeta")) {
            throw o48.a("Couldn't find xmp metadata", null);
        }
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            if (wbf.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = wbf.a(newPullParser, a[i2]);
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
                            String a3 = wbf.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                ps5 ps5Var2 = rs5.b;
                                yf9Var = yf9.e;
                                break;
                            }
                            String a4 = wbf.a(newPullParser, c[i]);
                            if (a4 != null) {
                                yf9Var = rs5.v(new zl7("image/jpeg", "Primary", 0L, 0L), new zl7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (wbf.c(newPullParser, "Container:Directory")) {
                yf9Var = b(newPullParser, "Container", "Item");
            } else if (wbf.c(newPullParser, "GContainer:Directory")) {
                yf9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (wbf.b(newPullParser, "x:xmpmeta")) {
                if (!yf9Var.isEmpty()) {
                    return new oi2(j, (Object) yf9Var, (byte) 3);
                }
            }
        }
        return null;
    }

    public static yf9 b(XmlPullParser xmlPullParser, String str, String str2) {
        os5 p = rs5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (wbf.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = wbf.a(xmlPullParser, concat3);
                String a3 = wbf.a(xmlPullParser, concat4);
                String a4 = wbf.a(xmlPullParser, concat5);
                String a5 = wbf.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return yf9.e;
                }
                p.c(new zl7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!wbf.b(xmlPullParser, concat2));
        return p.f();
    }
}
