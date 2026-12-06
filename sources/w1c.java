// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w1c {
    public static final char[] r;
    public static final int[] s = {8364, yt7.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, yt7.W5, 8249, yt7.I5, yt7.W1, 381, yt7.Y1, yt7.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, yt7.X5, 8250, yt7.J5, yt7.m2, 382, 376};
    public final pl1 a;
    public final s48 b;
    public vy5 d;
    public r1c i;
    public final q1c j;
    public final p1c k;
    public final l1c l;
    public final n1c m;
    public final m1c n;
    public String o;
    public final int[] p;
    public final int[] q;
    public m4c c = m4c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public w1c(pl1 pl1Var, s48 s48Var) {
        q1c q1cVar = new q1c(2);
        q1cVar.m = new kz();
        this.j = q1cVar;
        this.k = new p1c(3);
        this.l = new l1c(5, (byte) 2);
        this.m = new n1c();
        this.n = new m1c();
        this.p = new int[1];
        this.q = new int[2];
        this.a = pl1Var;
        this.b = s48Var;
    }

    public final void a(m4c m4cVar) {
        this.a.a();
        this.c = m4cVar;
    }

    public final void b(String str) {
        s48 s48Var = this.b;
        if (s48Var.size() < 0) {
            pl1 pl1Var = this.a;
            s48Var.add(new ym5(pl1Var.f + pl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(w1c.r, r3[r1.e]) >= 0) goto L11;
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
        pl1 pl1Var = this.a;
        String[] strArr = pl1Var.h;
        char[] cArr = pl1Var.a;
        if (!pl1Var.j() && (ch == null || ch.charValue() != pl1Var.i())) {
            pl1Var.b();
            if (!pl1Var.j()) {
            }
            pl1Var.g = pl1Var.e;
            boolean k = pl1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = pl1Var.l("X");
                if (l) {
                    pl1Var.b();
                    int i6 = pl1Var.e;
                    while (true) {
                        i5 = pl1Var.e;
                        iArr = null;
                        if (i5 >= pl1Var.c) {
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
                        pl1Var.e = i5 + 1;
                    }
                    c6 = pl1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    pl1Var.b();
                    int i7 = pl1Var.e;
                    while (true) {
                        i3 = pl1Var.e;
                        if (i3 >= pl1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        pl1Var.e = i3 + 1;
                    }
                    c6 = pl1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    pl1Var.e = pl1Var.g;
                    return iArr;
                }
                if (!pl1Var.k(";")) {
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
            pl1Var.b();
            int i8 = pl1Var.e;
            while (true) {
                int i9 = pl1Var.e;
                if (i9 >= pl1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                pl1Var.e++;
            }
            while (true) {
                i = pl1Var.e;
                if (i >= pl1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                pl1Var.e = i + 1;
            }
            String c9 = pl1.c(cArr, strArr, i8, i - i8);
            boolean m = pl1Var.m(';');
            Map map = zo2.a;
            if (!map.containsKey(c9) || !m) {
                pl1Var.e = pl1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (pl1Var.o() || ((!pl1Var.j() && (c2 = cArr[pl1Var.e]) >= '0' && c2 <= '9') || pl1Var.n('=', '-', '_')))) {
                pl1Var.e = pl1Var.g;
                return null;
            }
            if (!pl1Var.k(";")) {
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
            eg6.i("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final r1c d(boolean z) {
        r1c r1cVar;
        if (z) {
            r1cVar = this.j;
            r1cVar.s();
        } else {
            r1cVar = this.k;
            r1cVar.s();
        }
        this.i = r1cVar;
        return r1cVar;
    }

    public final void e() {
        vy5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(vy5 vy5Var) {
        if (this.e) {
            eg6.i("There is an unread token pending!");
            return;
        }
        this.d = vy5Var;
        this.e = true;
        int i = vy5Var.b;
        if (i == 2) {
            this.o = ((q1c) vy5Var).e;
            return;
        }
        if (i != 3 || ((p1c) vy5Var).m == null) {
            return;
        }
        s48 s48Var = this.b;
        if (s48Var.size() < 0) {
            pl1 pl1Var = this.a;
            int i2 = pl1Var.f + pl1Var.e;
            ym5 ym5Var = new ym5();
            ym5Var.b = i2;
            ym5Var.c = "Attributes incorrectly present on end tag";
            s48Var.add(ym5Var);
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
        r1c r1cVar = this.i;
        if (r1cVar.g != null) {
            r1cVar.A();
        }
        g(this.i);
    }

    public final void l(m4c m4cVar) {
        s48 s48Var = this.b;
        if (s48Var.size() < 0) {
            pl1 pl1Var = this.a;
            s48Var.add(new ym5(pl1Var.f + pl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{m4cVar}));
        }
    }

    public final void m(m4c m4cVar) {
        s48 s48Var = this.b;
        if (s48Var.size() < 0) {
            pl1 pl1Var = this.a;
            s48Var.add(new ym5(pl1Var.f + pl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(pl1Var.i()), m4cVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
