// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class xci {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case ws7.u0 /* 58 */:
                    case ws7.v0 /* 59 */:
                    case ws7.w0 /* 60 */:
                    case ws7.x0 /* 61 */:
                    case ws7.y0 /* 62 */:
                    case ws7.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case ws7.b1 /* 91 */:
                            case ws7.c1 /* 92 */:
                            case ws7.d1 /* 93 */:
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
