// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zj2 extends zr5 {
    public static final Pattern e = on6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // zr5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hl6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        on6 on6Var = this.a;
        bz0 bz0Var = on6Var.i;
        if (bz0Var == null) {
            return e("]");
        }
        nob nobVar = (nob) bz0Var.e;
        boolean z2 = bz0Var.a;
        if (!bz0Var.c) {
            on6Var.i = (bz0) bz0Var.f;
            return e("]");
        }
        on6Var.g = i;
        if (on6Var.d() == '(') {
            this.d++;
            d();
            on6 on6Var2 = this.a;
            int i2 = this.d;
            on6Var2.g = i2;
            int a = fxe.a(i2, on6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = on6Var2.d();
                String str3 = on6Var2.f;
                int i3 = on6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                on6Var2.g = a;
                str = g54.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    on6 on6Var3 = this.a;
                    int i5 = this.d;
                    on6Var3.g = i5;
                    int c = fxe.c(i5, on6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = on6Var3.f.substring(on6Var3.g + 1, c - 1);
                        on6Var3.g = c;
                        str2 = g54.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                on6 on6Var4 = this.a;
                on6Var4.g = this.d;
                if (on6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    on6 on6Var5 = this.a;
                    on6Var5.g = i6;
                    if (i6 < on6Var5.f.length() && on6Var5.f.charAt(on6Var5.g) == '[') {
                        int i7 = on6Var5.g + 1;
                        int b = fxe.b(i7, on6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < on6Var5.f.length() && on6Var5.f.charAt(b) == ']') {
                            on6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !bz0Var.d ? this.c.substring(bz0Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = g54.a;
                        String replaceAll = g54.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        on6 on6Var6 = this.a;
                        on6Var6.getClass();
                        o86 o86Var = (o86) ((Map) on6Var6.a.c).get(replaceAll);
                        if (o86Var != null) {
                            str = o86Var.h;
                            str2 = o86Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    on6 on6Var7 = this.a;
                    on6Var7.i = (bz0) on6Var7.i.f;
                    return e("]");
                }
                ho5 ho5Var = z2 ? new ho5(str, str2, (byte) 0) : new ho5(str, str2, (byte) 1);
                hl6 hl6Var = (hl6) nobVar.f;
                while (hl6Var != null) {
                    hl6 hl6Var2 = (hl6) hl6Var.f;
                    ho5Var.b(hl6Var);
                    hl6Var = hl6Var2;
                }
                af3 af3Var = (af3) bz0Var.g;
                on6 on6Var8 = this.a;
                on6Var8.g = this.d;
                on6Var8.e(af3Var);
                this.d = this.a.g;
                hl6 hl6Var3 = (hl6) ho5Var.c;
                hl6 hl6Var4 = (hl6) ho5Var.d;
                if (hl6Var3 != hl6Var4) {
                    kue.b(hl6Var3, hl6Var4);
                }
                nobVar.g();
                on6 on6Var9 = this.a;
                bz0 bz0Var2 = (bz0) on6Var9.i.f;
                on6Var9.i = bz0Var2;
                if (!z2) {
                    while (bz0Var2 != null) {
                        if (!bz0Var2.a) {
                            bz0Var2.c = false;
                        }
                        bz0Var2 = (bz0) bz0Var2.f;
                    }
                }
                return ho5Var;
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

    @Override // zr5
    public final char c() {
        return ']';
    }
}
