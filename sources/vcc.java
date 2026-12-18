// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vcc {
    public static final char[] r;
    public static final int[] s = {8364, v18.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, v18.W5, 8249, v18.I5, v18.W1, 381, v18.Y1, v18.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, v18.X5, 8250, v18.J5, v18.m2, 382, 376};
    public final qm1 a;
    public final kd8 b;
    public b66 d;
    public qcc i;
    public final pcc j;
    public final occ k;
    public final kcc l;
    public final mcc m;
    public final lcc n;
    public String o;
    public final int[] p;
    public final int[] q;
    public lfc c = lfc.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public vcc(qm1 qm1Var, kd8 kd8Var) {
        pcc pccVar = new pcc(2);
        pccVar.m = new uz();
        this.j = pccVar;
        this.k = new occ(3);
        this.l = new kcc(5, (byte) 2);
        this.m = new mcc();
        this.n = new lcc();
        this.p = new int[1];
        this.q = new int[2];
        this.a = qm1Var;
        this.b = kd8Var;
    }

    public final void a(lfc lfcVar) {
        this.a.a();
        this.c = lfcVar;
    }

    public final void b(String str) {
        kd8 kd8Var = this.b;
        if (kd8Var.size() < 0) {
            qm1 qm1Var = this.a;
            kd8Var.add(new tt5(qm1Var.f + qm1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(vcc.r, r3[r1.e]) >= 0) goto L11;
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
        qm1 qm1Var = this.a;
        String[] strArr = qm1Var.h;
        char[] cArr = qm1Var.a;
        if (!qm1Var.j() && (ch == null || ch.charValue() != qm1Var.i())) {
            qm1Var.b();
            if (!qm1Var.j()) {
            }
            qm1Var.g = qm1Var.e;
            boolean k = qm1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = qm1Var.l("X");
                if (l) {
                    qm1Var.b();
                    int i6 = qm1Var.e;
                    while (true) {
                        i5 = qm1Var.e;
                        iArr = null;
                        if (i5 >= qm1Var.c) {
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
                        qm1Var.e = i5 + 1;
                    }
                    c6 = qm1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    qm1Var.b();
                    int i7 = qm1Var.e;
                    while (true) {
                        i3 = qm1Var.e;
                        if (i3 >= qm1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        qm1Var.e = i3 + 1;
                    }
                    c6 = qm1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    qm1Var.e = qm1Var.g;
                    return iArr;
                }
                if (!qm1Var.k(";")) {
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
            qm1Var.b();
            int i8 = qm1Var.e;
            while (true) {
                int i9 = qm1Var.e;
                if (i9 >= qm1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                qm1Var.e++;
            }
            while (true) {
                i = qm1Var.e;
                if (i >= qm1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                qm1Var.e = i + 1;
            }
            String c9 = qm1.c(cArr, strArr, i8, i - i8);
            boolean m = qm1Var.m(';');
            Map map = uq2.a;
            if (!map.containsKey(c9) || !m) {
                qm1Var.e = qm1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (qm1Var.o() || ((!qm1Var.j() && (c2 = cArr[qm1Var.e]) >= '0' && c2 <= '9') || qm1Var.n('=', '-', '_')))) {
                qm1Var.e = qm1Var.g;
                return null;
            }
            if (!qm1Var.k(";")) {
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
            nn6.k("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final qcc d(boolean z) {
        qcc qccVar;
        if (z) {
            qccVar = this.j;
            qccVar.s();
        } else {
            qccVar = this.k;
            qccVar.s();
        }
        this.i = qccVar;
        return qccVar;
    }

    public final void e() {
        b66.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(b66 b66Var) {
        if (this.e) {
            nn6.k("There is an unread token pending!");
            return;
        }
        this.d = b66Var;
        this.e = true;
        int i = b66Var.b;
        if (i == 2) {
            this.o = ((pcc) b66Var).e;
            return;
        }
        if (i != 3 || ((occ) b66Var).m == null) {
            return;
        }
        kd8 kd8Var = this.b;
        if (kd8Var.size() < 0) {
            qm1 qm1Var = this.a;
            int i2 = qm1Var.f + qm1Var.e;
            tt5 tt5Var = new tt5();
            tt5Var.b = i2;
            tt5Var.c = "Attributes incorrectly present on end tag";
            kd8Var.add(tt5Var);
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
        qcc qccVar = this.i;
        if (qccVar.g != null) {
            qccVar.A();
        }
        g(this.i);
    }

    public final void l(lfc lfcVar) {
        kd8 kd8Var = this.b;
        if (kd8Var.size() < 0) {
            qm1 qm1Var = this.a;
            kd8Var.add(new tt5(qm1Var.f + qm1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{lfcVar}));
        }
    }

    public final void m(lfc lfcVar) {
        kd8 kd8Var = this.b;
        if (kd8Var.size() < 0) {
            qm1 qm1Var = this.a;
            kd8Var.add(new tt5(qm1Var.f + qm1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(qm1Var.i()), lfcVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
