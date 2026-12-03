// default package

import android.util.Pair;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class wxb {
    public static final sxb a = new sxb();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = hic.a;
        b = "0";
        c = "1";
        d = "2";
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == kp6.h ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, txb txbVar, vxb vxbVar, int i2, boolean z) {
        int i3 = f(i, txbVar, false).c;
        if (m(i3, vxbVar, 0L).n != i) {
            return i + 1;
        }
        int e = e(i3, i2, z);
        if (e == -1) {
            return -1;
        }
        return m(e, vxbVar, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                knb.c();
                return 0;
            }
            if (i == c(z)) {
                return a(z);
            }
        } else if (i == c(z)) {
            return -1;
        }
        return i + 1;
    }

    public final boolean equals(Object obj) {
        int c2;
        if (this != obj) {
            if (obj instanceof wxb) {
                wxb wxbVar = (wxb) obj;
                if (wxbVar.o() == o() && wxbVar.h() == h()) {
                    vxb vxbVar = new vxb();
                    txb txbVar = new txb();
                    vxb vxbVar2 = new vxb();
                    txb txbVar2 = new txb();
                    int i = 0;
                    while (true) {
                        if (i >= o()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= h()) {
                                    int a2 = a(true);
                                    if (a2 == wxbVar.a(true) && (c2 = c(true)) == wxbVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == wxbVar.e(a2, 0, true)) {
                                                a2 = e;
                                            }
                                        }
                                    }
                                } else {
                                    if (!f(i2, txbVar, true).equals(wxbVar.f(i2, txbVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (!m(i, vxbVar, 0L).equals(wxbVar.m(i, vxbVar2, 0L))) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public txb f(int i, txb txbVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = kp6.h;
        } else {
            num = null;
            obj = null;
        }
        ea eaVar = ea.c;
        txbVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return txbVar;
    }

    public txb g(Object obj, txb txbVar) {
        return f(b(obj), txbVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        vxb vxbVar = new vxb();
        txb txbVar = new txb();
        int o = o() + es7.t3;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, vxbVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, txbVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(vxb vxbVar, txb txbVar, int i, long j) {
        Pair j2 = j(vxbVar, txbVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(vxb vxbVar, txb txbVar, int i, long j, long j2) {
        v2f.j(i, o());
        m(i, vxbVar, j2);
        if (j == -9223372036854775807L) {
            j = vxbVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = vxbVar.m;
        f(i2, txbVar, false);
        while (i2 < vxbVar.n && txbVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, txbVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, txbVar, true);
        long j3 = j - txbVar.e;
        long j4 = txbVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = txbVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                knb.c();
                return 0;
            }
            if (i == a(z)) {
                return c(z);
            }
        } else if (i == a(z)) {
            return -1;
        }
        return i - 1;
    }

    public Object l(int i) {
        return kp6.h;
    }

    public vxb m(int i, vxb vxbVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, vxb vxbVar) {
        m(i, vxbVar, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
