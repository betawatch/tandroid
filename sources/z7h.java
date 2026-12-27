// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class z7h {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case q28.u0 /* 58 */:
                    case q28.v0 /* 59 */:
                    case q28.w0 /* 60 */:
                    case q28.x0 /* 61 */:
                    case q28.y0 /* 62 */:
                    case q28.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case q28.b1 /* 91 */:
                            case q28.c1 /* 92 */:
                            case q28.d1 /* 93 */:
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
