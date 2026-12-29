// default package

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class zjg {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r6 == (-1)) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ui2 a(String str) {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!o6i.c(newPullParser, "x:xmpmeta")) {
            throw u88.a("Couldn't find xmp metadata", null);
        }
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            byte b2 = 4;
            if (o6i.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = o6i.a(newPullParser, a[i2]);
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
                            String a3 = o6i.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                yr4 yr4Var2 = fv5.b;
                                gj9Var = gj9.e;
                                break;
                            }
                            String a4 = o6i.a(newPullParser, c[i]);
                            if (a4 != null) {
                                gj9Var = fv5.v(new cp7("image/jpeg", "Primary", 0L, 0L), new cp7("video/mp4", "MotionPhoto", Long.parseLong(a4), 0L));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (o6i.c(newPullParser, "Container:Directory")) {
                gj9Var = b(newPullParser, "Container", "Item");
            } else if (o6i.c(newPullParser, "GContainer:Directory")) {
                gj9Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (o6i.b(newPullParser, "x:xmpmeta")) {
                if (!gj9Var.isEmpty()) {
                    return new ui2(j, gj9Var, b2);
                }
            }
        }
        return null;
    }

    public static gj9 b(XmlPullParser xmlPullParser, String str, String str2) {
        dv5 p = fv5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (o6i.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = o6i.a(xmlPullParser, concat3);
                String a3 = o6i.a(xmlPullParser, concat4);
                String a4 = o6i.a(xmlPullParser, concat5);
                String a5 = o6i.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return gj9.e;
                }
                p.c(new cp7(a2, a3, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L));
            }
        } while (!o6i.b(xmlPullParser, concat2));
        return p.g();
    }
}
