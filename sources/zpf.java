// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class zpf {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case j38.u0 /* 58 */:
                    case j38.v0 /* 59 */:
                    case j38.w0 /* 60 */:
                    case j38.x0 /* 61 */:
                    case j38.y0 /* 62 */:
                    case j38.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case j38.b1 /* 91 */:
                            case j38.c1 /* 92 */:
                            case j38.d1 /* 93 */:
                                break;
                            default:
                        }
                }
            }
            return false;
        }
        return true;
    }
}
