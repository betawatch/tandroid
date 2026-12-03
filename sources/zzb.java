// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zzb {
    public static final char[] r;
    public static final int[] s = {8364, ds7.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, ds7.W5, 8249, ds7.I5, ds7.W1, 381, ds7.Y1, ds7.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, ds7.X5, 8250, ds7.J5, ds7.m2, 382, 376};
    public final jl1 a;
    public final d38 b;
    public ey5 d;
    public uzb i;
    public final tzb j;
    public final szb k;
    public final ozb l;
    public final qzb m;
    public final pzb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public p2c c = p2c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public zzb(jl1 jl1Var, d38 d38Var) {
        tzb tzbVar = new tzb(2);
        tzbVar.m = new ez();
        this.j = tzbVar;
        this.k = new szb(3);
        this.l = new ozb(5, (byte) 2);
        this.m = new qzb();
        this.n = new pzb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = jl1Var;
        this.b = d38Var;
    }

    public final void a(p2c p2cVar) {
        this.a.a();
        this.c = p2cVar;
    }

    public final void b(String str) {
        d38 d38Var = this.b;
        if (d38Var.size() < 0) {
            jl1 jl1Var = this.a;
            d38Var.add(new jm5(jl1Var.f + jl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(zzb.r, r3[r1.e]) >= 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] c(Character ch, boolean z) {
        int i;
        char c;
        int i2;
        char c2;
        char c3;
        char c4;
        char c5;
        int[] iArr;
        int i3;
        String c6;
        char c7;
        int i4;
        int i5;
        jl1 jl1Var = this.a;
        String[] strArr = jl1Var.h;
        char[] cArr = jl1Var.a;
        if (!jl1Var.j() && (ch == null || ch.charValue() != jl1Var.i())) {
            jl1Var.b();
            if (!jl1Var.j()) {
            }
            jl1Var.g = jl1Var.e;
            boolean k = jl1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = jl1Var.l("X");
                if (l) {
                    jl1Var.b();
                    int i6 = jl1Var.e;
                    while (true) {
                        i5 = jl1Var.e;
                        iArr = null;
                        if (i5 >= jl1Var.c) {
                            c5 = 0;
                            break;
                        }
                        char c8 = cArr[i5];
                        if (c8 < '0' || c8 > '9') {
                            c5 = 0;
                            if (c8 >= 'A') {
                                if (c8 <= 'F') {
                                    continue;
                                }
                            }
                            if (c8 < 'a' || c8 > 'f') {
                                break;
                            }
                        }
                        jl1Var.e = i5 + 1;
                    }
                    c6 = jl1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    jl1Var.b();
                    int i7 = jl1Var.e;
                    while (true) {
                        i3 = jl1Var.e;
                        if (i3 >= jl1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        jl1Var.e = i3 + 1;
                    }
                    c6 = jl1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    jl1Var.e = jl1Var.g;
                    return iArr;
                }
                if (!jl1Var.k(";")) {
                    b("missing semicolon");
                }
                try {
                    i4 = Integer.valueOf(c6, l ? 16 : 10).intValue();
                } catch (NumberFormatException unused) {
                    i4 = -1;
                }
                if (i4 == -1 || ((i4 >= 55296 && i4 <= 57343) || i4 > 1114111)) {
                    b("character outside of valid range");
                    iArr2[c5] = 65533;
                    return iArr2;
                }
                if (i4 >= 128 && i4 < 160) {
                    b("character is not a valid unicode code point");
                    i4 = s[i4 - 128];
                }
                iArr2[c5] = i4;
                return iArr2;
            }
            jl1Var.b();
            int i8 = jl1Var.e;
            while (true) {
                int i9 = jl1Var.e;
                if (i9 >= jl1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                jl1Var.e++;
            }
            while (true) {
                i = jl1Var.e;
                if (i >= jl1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                jl1Var.e = i + 1;
            }
            String c9 = jl1.c(cArr, strArr, i8, i - i8);
            boolean m = jl1Var.m(';');
            Map map = uo2.a;
            if (!map.containsKey(c9) || !m) {
                jl1Var.e = jl1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (jl1Var.o() || ((!jl1Var.j() && (c2 = cArr[jl1Var.e]) >= '0' && c2 <= '9') || jl1Var.n('=', '-', '_')))) {
                jl1Var.e = jl1Var.g;
                return null;
            }
            if (!jl1Var.k(";")) {
                b("missing semicolon");
            }
            String str = (String) map.get(c9);
            int[] iArr3 = this.q;
            if (str != null) {
                i2 = str.length();
                c = 0;
                if (i2 == 1) {
                    iArr3[0] = str.charAt(0);
                } else {
                    iArr3[0] = str.charAt(0);
                    iArr3[1] = str.charAt(1);
                }
            } else {
                c = 0;
                i2 = 0;
            }
            if (i2 == 1) {
                iArr2[c] = iArr3[c];
                return iArr2;
            }
            if (i2 == 2) {
                return iArr3;
            }
            nf6.i("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final uzb d(boolean z) {
        uzb uzbVar;
        if (z) {
            uzbVar = this.j;
            uzbVar.s();
        } else {
            uzbVar = this.k;
            uzbVar.s();
        }
        this.i = uzbVar;
        return uzbVar;
    }

    public final void e() {
        ey5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(ey5 ey5Var) {
        if (this.e) {
            nf6.i("There is an unread token pending!");
            return;
        }
        this.d = ey5Var;
        this.e = true;
        int i = ey5Var.b;
        if (i == 2) {
            this.o = ((tzb) ey5Var).e;
            return;
        }
        if (i != 3 || ((szb) ey5Var).m == null) {
            return;
        }
        d38 d38Var = this.b;
        if (d38Var.size() < 0) {
            jl1 jl1Var = this.a;
            int i2 = jl1Var.f + jl1Var.e;
            jm5 jm5Var = new jm5();
            jm5Var.b = i2;
            jm5Var.c = "Attributes incorrectly present on end tag";
            d38Var.add(jm5Var);
        }
    }

    public final void h(String str) {
        if (this.f == null) {
            this.f = str;
            return;
        }
        StringBuilder sb = this.g;
        if (sb.length() == 0) {
            sb.append(this.f);
        }
        sb.append(str);
    }

    public final void i() {
        g(this.n);
    }

    public final void j() {
        g(this.m);
    }

    public final void k() {
        uzb uzbVar = this.i;
        if (uzbVar.g != null) {
            uzbVar.A();
        }
        g(this.i);
    }

    public final void l(p2c p2cVar) {
        d38 d38Var = this.b;
        if (d38Var.size() < 0) {
            jl1 jl1Var = this.a;
            d38Var.add(new jm5(jl1Var.f + jl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{p2cVar}));
        }
    }

    public final void m(p2c p2cVar) {
        d38 d38Var = this.b;
        if (d38Var.size() < 0) {
            jl1 jl1Var = this.a;
            d38Var.add(new jm5(jl1Var.f + jl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(jl1Var.i()), p2cVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
