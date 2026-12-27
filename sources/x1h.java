// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class x1h {
    public static boolean a(int i, CharSequence charSequence) {
        if (i >= charSequence.length()) {
            return false;
        }
        char charAt = charSequence.charAt(i);
        switch (charAt) {
            case '!':
            case '\"':
            case '#':
            case '$':
            case '%':
            case '&':
            case '\'':
            case '(':
            case ')':
            case '*':
            case '+':
            case ',':
            case '-':
            case '.':
            case '/':
                return true;
            default:
                switch (charAt) {
                    case q28.u0 /* 58 */:
                    case q28.v0 /* 59 */:
                    case q28.w0 /* 60 */:
                    case q28.x0 /* 61 */:
                    case q28.y0 /* 62 */:
                    case q28.z0 /* 63 */:
                    case '@':
                        return true;
                    default:
                        switch (charAt) {
                            case q28.b1 /* 91 */:
                            case q28.c1 /* 92 */:
                            case q28.d1 /* 93 */:
                            case q28.e1 /* 94 */:
                            case q28.f1 /* 95 */:
                            case '`':
                                return true;
                            default:
                                switch (charAt) {
                                    case '{':
                                    case q28.H1 /* 124 */:
                                    case q28.I1 /* 125 */:
                                    case q28.J1 /* 126 */:
                                        return true;
                                    default:
                                        return false;
                                }
                        }
                }
        }
    }

    public static int b(char c, String str, int i, int i2) {
        while (i < i2) {
            if (str.charAt(i) != c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int c(int i, int i2, CharSequence charSequence) {
        while (i < i2) {
            char charAt = charSequence.charAt(i);
            if (charAt != '\t' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }
}
