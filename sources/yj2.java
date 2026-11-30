// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yj2 extends vq5 {
    public static final Pattern e = lm6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // vq5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dk6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        lm6 lm6Var = this.a;
        bz0 bz0Var = lm6Var.i;
        if (bz0Var == null) {
            return e("]");
        }
        fnb fnbVar = (fnb) bz0Var.e;
        boolean z2 = bz0Var.a;
        if (!bz0Var.c) {
            lm6Var.i = (bz0) bz0Var.f;
            return e("]");
        }
        lm6Var.g = i;
        if (lm6Var.d() == '(') {
            this.d++;
            d();
            lm6 lm6Var2 = this.a;
            int i2 = this.d;
            lm6Var2.g = i2;
            int a = hve.a(i2, lm6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = lm6Var2.d();
                String str3 = lm6Var2.f;
                int i3 = lm6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                lm6Var2.g = a;
                str = d54.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    lm6 lm6Var3 = this.a;
                    int i5 = this.d;
                    lm6Var3.g = i5;
                    int c = hve.c(i5, lm6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = lm6Var3.f.substring(lm6Var3.g + 1, c - 1);
                        lm6Var3.g = c;
                        str2 = d54.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                lm6 lm6Var4 = this.a;
                lm6Var4.g = this.d;
                if (lm6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    lm6 lm6Var5 = this.a;
                    lm6Var5.g = i6;
                    if (i6 < lm6Var5.f.length() && lm6Var5.f.charAt(lm6Var5.g) == '[') {
                        int i7 = lm6Var5.g + 1;
                        int b = hve.b(i7, lm6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < lm6Var5.f.length() && lm6Var5.f.charAt(b) == ']') {
                            lm6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !bz0Var.d ? this.c.substring(bz0Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = d54.a;
                        String replaceAll = d54.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        lm6 lm6Var6 = this.a;
                        lm6Var6.getClass();
                        l76 l76Var = (l76) ((Map) lm6Var6.a.c).get(replaceAll);
                        if (l76Var != null) {
                            str = l76Var.h;
                            str2 = l76Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    lm6 lm6Var7 = this.a;
                    lm6Var7.i = (bz0) lm6Var7.i.f;
                    return e("]");
                }
                dn5 dn5Var = z2 ? new dn5(str, str2, (byte) 0) : new dn5(str, str2, (byte) 1);
                dk6 dk6Var = (dk6) fnbVar.f;
                while (dk6Var != null) {
                    dk6 dk6Var2 = (dk6) dk6Var.f;
                    dn5Var.b(dk6Var);
                    dk6Var = dk6Var2;
                }
                xe3 xe3Var = (xe3) bz0Var.g;
                lm6 lm6Var8 = this.a;
                lm6Var8.g = this.d;
                lm6Var8.e(xe3Var);
                this.d = this.a.g;
                dk6 dk6Var3 = (dk6) dn5Var.c;
                dk6 dk6Var4 = (dk6) dn5Var.d;
                if (dk6Var3 != dk6Var4) {
                    pse.b(dk6Var3, dk6Var4);
                }
                fnbVar.g();
                lm6 lm6Var9 = this.a;
                bz0 bz0Var2 = (bz0) lm6Var9.i.f;
                lm6Var9.i = bz0Var2;
                if (!z2) {
                    while (bz0Var2 != null) {
                        if (!bz0Var2.a) {
                            bz0Var2.c = false;
                        }
                        bz0Var2 = (bz0) bz0Var2.f;
                    }
                }
                return dn5Var;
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

    @Override // vq5
    public final char c() {
        return ']';
    }
}
