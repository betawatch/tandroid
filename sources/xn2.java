// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xn2 extends a26 {
    public static final Pattern e = ky6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // a26
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cw6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        ky6 ky6Var = this.a;
        s11 s11Var = ky6Var.i;
        if (s11Var == null) {
            return e("]");
        }
        wmd wmdVar = (wmd) s11Var.e;
        boolean z2 = s11Var.a;
        if (!s11Var.c) {
            ky6Var.i = (s11) s11Var.f;
            return e("]");
        }
        ky6Var.g = i;
        if (ky6Var.d() == '(') {
            this.d++;
            d();
            ky6 ky6Var2 = this.a;
            int i2 = this.d;
            ky6Var2.g = i2;
            int a = uyg.a(i2, ky6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = ky6Var2.d();
                String str3 = ky6Var2.f;
                int i3 = ky6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                ky6Var2.g = a;
                str = pb4.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    ky6 ky6Var3 = this.a;
                    int i5 = this.d;
                    ky6Var3.g = i5;
                    int c = uyg.c(i5, ky6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = ky6Var3.f.substring(ky6Var3.g + 1, c - 1);
                        ky6Var3.g = c;
                        str2 = pb4.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                ky6 ky6Var4 = this.a;
                ky6Var4.g = this.d;
                if (ky6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    ky6 ky6Var5 = this.a;
                    ky6Var5.g = i6;
                    if (i6 < ky6Var5.f.length() && ky6Var5.f.charAt(ky6Var5.g) == '[') {
                        int i7 = ky6Var5.g + 1;
                        int b = uyg.b(i7, ky6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < ky6Var5.f.length() && ky6Var5.f.charAt(b) == ']') {
                            ky6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !s11Var.d ? this.c.substring(s11Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = pb4.a;
                        String replaceAll = pb4.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        ky6 ky6Var6 = this.a;
                        ky6Var6.getClass();
                        gj6 gj6Var = (gj6) ((Map) ky6Var6.a.c).get(replaceAll);
                        if (gj6Var != null) {
                            str = gj6Var.h;
                            str2 = gj6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    ky6 ky6Var7 = this.a;
                    ky6Var7.i = (s11) ky6Var7.i.f;
                    return e("]");
                }
                ey5 ey5Var = z2 ? new ey5(str, str2, (byte) 0) : new ey5(str, str2, (byte) 1);
                cw6 cw6Var = (cw6) wmdVar.f;
                while (cw6Var != null) {
                    cw6 cw6Var2 = (cw6) cw6Var.f;
                    ey5Var.b(cw6Var);
                    cw6Var = cw6Var2;
                }
                uk3 uk3Var = (uk3) s11Var.g;
                ky6 ky6Var8 = this.a;
                ky6Var8.g = this.d;
                ky6Var8.e(uk3Var);
                this.d = this.a.g;
                cw6 cw6Var3 = (cw6) ey5Var.c;
                cw6 cw6Var4 = (cw6) ey5Var.d;
                if (cw6Var3 != cw6Var4) {
                    wvg.b(cw6Var3, cw6Var4);
                }
                wmdVar.g();
                ky6 ky6Var9 = this.a;
                s11 s11Var2 = (s11) ky6Var9.i.f;
                ky6Var9.i = s11Var2;
                if (!z2) {
                    while (s11Var2 != null) {
                        if (!s11Var2.a) {
                            s11Var2.c = false;
                        }
                        s11Var2 = (s11) s11Var2.f;
                    }
                }
                return ey5Var;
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

    @Override // a26
    public final char c() {
        return ']';
    }
}
