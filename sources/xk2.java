// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xk2 extends rr5 {
    public static final Pattern e = fn6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // rr5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yk6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        fn6 fn6Var = this.a;
        a01 a01Var = fn6Var.i;
        if (a01Var == null) {
            return e("]");
        }
        rnb rnbVar = (rnb) a01Var.e;
        boolean z2 = a01Var.a;
        if (!a01Var.c) {
            fn6Var.i = (a01) a01Var.f;
            return e("]");
        }
        fn6Var.g = i;
        if (fn6Var.d() == '(') {
            this.d++;
            d();
            fn6 fn6Var2 = this.a;
            int i2 = this.d;
            fn6Var2.g = i2;
            int a = xve.a(i2, fn6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = fn6Var2.d();
                String str3 = fn6Var2.f;
                int i3 = fn6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                fn6Var2.g = a;
                str = z54.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    fn6 fn6Var3 = this.a;
                    int i5 = this.d;
                    fn6Var3.g = i5;
                    int c = xve.c(i5, fn6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = fn6Var3.f.substring(fn6Var3.g + 1, c - 1);
                        fn6Var3.g = c;
                        str2 = z54.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                fn6 fn6Var4 = this.a;
                fn6Var4.g = this.d;
                if (fn6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    fn6 fn6Var5 = this.a;
                    fn6Var5.g = i6;
                    if (i6 < fn6Var5.f.length() && fn6Var5.f.charAt(fn6Var5.g) == '[') {
                        int i7 = fn6Var5.g + 1;
                        int b = xve.b(i7, fn6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < fn6Var5.f.length() && fn6Var5.f.charAt(b) == ']') {
                            fn6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !a01Var.d ? this.c.substring(a01Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = z54.a;
                        String replaceAll = z54.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        fn6 fn6Var6 = this.a;
                        fn6Var6.getClass();
                        g86 g86Var = (g86) ((Map) fn6Var6.a.c).get(replaceAll);
                        if (g86Var != null) {
                            str = g86Var.h;
                            str2 = g86Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    fn6 fn6Var7 = this.a;
                    fn6Var7.i = (a01) fn6Var7.i.f;
                    return e("]");
                }
                yn5 yn5Var = z2 ? new yn5(str, str2, (byte) 0) : new yn5(str, str2, (byte) 1);
                yk6 yk6Var = (yk6) rnbVar.f;
                while (yk6Var != null) {
                    yk6 yk6Var2 = (yk6) yk6Var.f;
                    yn5Var.b(yk6Var);
                    yk6Var = yk6Var2;
                }
                xf3 xf3Var = (xf3) a01Var.g;
                fn6 fn6Var8 = this.a;
                fn6Var8.g = this.d;
                fn6Var8.e(xf3Var);
                this.d = this.a.g;
                yk6 yk6Var3 = (yk6) yn5Var.c;
                yk6 yk6Var4 = (yk6) yn5Var.d;
                if (yk6Var3 != yk6Var4) {
                    cte.b(yk6Var3, yk6Var4);
                }
                rnbVar.g();
                fn6 fn6Var9 = this.a;
                a01 a01Var2 = (a01) fn6Var9.i.f;
                fn6Var9.i = a01Var2;
                if (!z2) {
                    while (a01Var2 != null) {
                        if (!a01Var2.a) {
                            a01Var2.c = false;
                        }
                        a01Var2 = (a01) a01Var2.f;
                    }
                }
                return yn5Var;
            }
            z = false;
        } else {
            z = false;
            str = null;
        }
        str2 = null;
        if (!z) {
        }
        if (z) {
        }
    }

    @Override // rr5
    public final char c() {
        return ']';
    }
}
