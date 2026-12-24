// default package

import android.util.Pair;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class y4c {
    public static final u4c a = new u4c();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = spc.a;
        b = "0";
        c = "1";
        d = "2";
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == it6.h ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, v4c v4cVar, x4c x4cVar, int i2, boolean z) {
        int i3 = f(i, v4cVar, false).c;
        if (m(i3, x4cVar, 0L).n != i) {
            return i + 1;
        }
        int e = e(i3, i2, z);
        if (e == -1) {
            return -1;
        }
        return m(e, x4cVar, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                cub.a();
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
            if (obj instanceof y4c) {
                y4c y4cVar = (y4c) obj;
                if (y4cVar.o() == o() && y4cVar.h() == h()) {
                    x4c x4cVar = new x4c();
                    v4c v4cVar = new v4c();
                    x4c x4cVar2 = new x4c();
                    v4c v4cVar2 = new v4c();
                    int i = 0;
                    while (true) {
                        if (i >= o()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= h()) {
                                    int a2 = a(true);
                                    if (a2 == y4cVar.a(true) && (c2 = c(true)) == y4cVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == y4cVar.e(a2, 0, true)) {
                                                a2 = e;
                                            }
                                        }
                                    }
                                } else {
                                    if (!f(i2, v4cVar, true).equals(y4cVar.f(i2, v4cVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (!m(i, x4cVar, 0L).equals(y4cVar.m(i, x4cVar2, 0L))) {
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

    public v4c f(int i, v4c v4cVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = it6.h;
        } else {
            num = null;
            obj = null;
        }
        ha haVar = ha.c;
        v4cVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return v4cVar;
    }

    public v4c g(Object obj, v4c v4cVar) {
        return f(b(obj), v4cVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        x4c x4cVar = new x4c();
        v4c v4cVar = new v4c();
        int o = o() + xw7.t3;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, x4cVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, v4cVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(x4c x4cVar, v4c v4cVar, int i, long j) {
        Pair j2 = j(x4cVar, v4cVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(x4c x4cVar, v4c v4cVar, int i, long j, long j2) {
        vaf.j(i, o());
        m(i, x4cVar, j2);
        if (j == -9223372036854775807L) {
            j = x4cVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = x4cVar.m;
        f(i2, v4cVar, false);
        while (i2 < x4cVar.n && v4cVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, v4cVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, v4cVar, true);
        long j3 = j - v4cVar.e;
        long j4 = v4cVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = v4cVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                cub.a();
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
        return it6.h;
    }

    public x4c m(int i, x4c x4cVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, x4c x4cVar) {
        m(i, x4cVar, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
