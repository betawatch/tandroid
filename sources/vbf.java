// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class vbf {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case uv7.u0 /* 58 */:
                    case uv7.v0 /* 59 */:
                    case uv7.w0 /* 60 */:
                    case uv7.x0 /* 61 */:
                    case uv7.y0 /* 62 */:
                    case uv7.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case uv7.b1 /* 91 */:
                            case uv7.c1 /* 92 */:
                            case uv7.d1 /* 93 */:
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
