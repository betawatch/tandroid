// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xj2 extends et5 {
    public static final Pattern e = mp6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // et5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final an6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        mp6 mp6Var = this.a;
        h01 h01Var = mp6Var.i;
        if (h01Var == null) {
            return e("]");
        }
        pre preVar = (pre) h01Var.e;
        boolean z2 = h01Var.a;
        if (!h01Var.b) {
            mp6Var.i = (h01) h01Var.f;
            return e("]");
        }
        mp6Var.g = i;
        if (mp6Var.d() == '(') {
            this.d++;
            d();
            mp6 mp6Var2 = this.a;
            int i2 = this.d;
            mp6Var2.g = i2;
            int a = v2i.a(i2, mp6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = mp6Var2.d();
                String str3 = mp6Var2.f;
                int i3 = mp6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                mp6Var2.g = a;
                str = a64.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    mp6 mp6Var3 = this.a;
                    int i5 = this.d;
                    mp6Var3.g = i5;
                    int c = v2i.c(i5, mp6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = mp6Var3.f.substring(mp6Var3.g + 1, c - 1);
                        mp6Var3.g = c;
                        str2 = a64.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                mp6 mp6Var4 = this.a;
                mp6Var4.g = this.d;
                if (mp6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    mp6 mp6Var5 = this.a;
                    mp6Var5.g = i6;
                    if (i6 < mp6Var5.f.length() && mp6Var5.f.charAt(mp6Var5.g) == '[') {
                        int i7 = mp6Var5.g + 1;
                        int b = v2i.b(i7, mp6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < mp6Var5.f.length() && mp6Var5.f.charAt(b) == ']') {
                            mp6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !h01Var.c ? this.c.substring(h01Var.d, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = a64.a;
                        String replaceAll = a64.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        mp6 mp6Var6 = this.a;
                        mp6Var6.getClass();
                        t96 t96Var = (t96) ((Map) mp6Var6.a.c).get(replaceAll);
                        if (t96Var != null) {
                            str = t96Var.h;
                            str2 = t96Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    mp6 mp6Var7 = this.a;
                    mp6Var7.i = (h01) mp6Var7.i.f;
                    return e("]");
                }
                mp5 mp5Var = z2 ? new mp5(str, str2, (byte) 0) : new mp5(str, str2, (byte) 1);
                an6 an6Var = (an6) preVar.f;
                while (an6Var != null) {
                    an6 an6Var2 = (an6) an6Var.f;
                    mp5Var.b(an6Var);
                    an6Var = an6Var2;
                }
                ig3 ig3Var = (ig3) h01Var.g;
                mp6 mp6Var8 = this.a;
                mp6Var8.g = this.d;
                mp6Var8.e(ig3Var);
                this.d = this.a.g;
                an6 an6Var3 = (an6) mp5Var.c;
                an6 an6Var4 = (an6) mp5Var.d;
                if (an6Var3 != an6Var4) {
                    x0i.b(an6Var3, an6Var4);
                }
                preVar.g();
                mp6 mp6Var9 = this.a;
                h01 h01Var2 = (h01) mp6Var9.i.f;
                mp6Var9.i = h01Var2;
                if (!z2) {
                    while (h01Var2 != null) {
                        if (!h01Var2.a) {
                            h01Var2.b = false;
                        }
                        h01Var2 = (h01) h01Var2.f;
                    }
                }
                return mp5Var;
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

    @Override // et5
    public final char c() {
        return ']';
    }
}
