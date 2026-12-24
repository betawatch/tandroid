// default package

import android.util.Pair;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class wcc {
    public static final scc a = new scc();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ayc.a;
        b = "0";
        c = "1";
        d = "2";
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == kz6.h ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, tcc tccVar, vcc vccVar, int i2, boolean z) {
        int i3 = f(i, tccVar, false).c;
        if (m(i3, vccVar, 0L).n != i) {
            return i + 1;
        }
        int e = e(i3, i2, z);
        if (e == -1) {
            return -1;
        }
        return m(e, vccVar, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                w5c.e();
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
            if (obj instanceof wcc) {
                wcc wccVar = (wcc) obj;
                if (wccVar.o() == o() && wccVar.h() == h()) {
                    vcc vccVar = new vcc();
                    tcc tccVar = new tcc();
                    vcc vccVar2 = new vcc();
                    tcc tccVar2 = new tcc();
                    int i = 0;
                    while (true) {
                        if (i >= o()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= h()) {
                                    int a2 = a(true);
                                    if (a2 == wccVar.a(true) && (c2 = c(true)) == wccVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == wccVar.e(a2, 0, true)) {
                                                a2 = e;
                                            }
                                        }
                                    }
                                } else {
                                    if (!f(i2, tccVar, true).equals(wccVar.f(i2, tccVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (!m(i, vccVar, 0L).equals(wccVar.m(i, vccVar2, 0L))) {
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

    public tcc f(int i, tcc tccVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = kz6.h;
        } else {
            num = null;
            obj = null;
        }
        ha haVar = ha.c;
        tccVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return tccVar;
    }

    public tcc g(Object obj, tcc tccVar) {
        return f(b(obj), tccVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        vcc vccVar = new vcc();
        tcc tccVar = new tcc();
        int o = o() + j38.t3;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, vccVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, tccVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(vcc vccVar, tcc tccVar, int i, long j) {
        Pair j2 = j(vccVar, tccVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(vcc vccVar, tcc tccVar, int i, long j, long j2) {
        alf.j(i, o());
        m(i, vccVar, j2);
        if (j == -9223372036854775807L) {
            j = vccVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = vccVar.m;
        f(i2, tccVar, false);
        while (i2 < vccVar.n && tccVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, tccVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, tccVar, true);
        long j3 = j - tccVar.e;
        long j4 = tccVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = tccVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                w5c.e();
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
        return kz6.h;
    }

    public vcc m(int i, vcc vccVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, vcc vccVar) {
        m(i, vccVar, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
