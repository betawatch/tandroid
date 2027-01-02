// default package

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z01 {
    public static final long[] Q = {300000, 1000000, 3300000};
    public final boolean F;
    public HashMap I;
    public t01 L;
    public boolean M;
    public int N;
    public n01 O;
    public final o01 a;
    public int b;
    public long e;
    public boolean h;
    public int i;
    public long j;
    public long k;
    public n01 l;
    public n01 m;
    public n01 n;
    public long o;
    public boolean q;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public long w;
    public byte c = 0;
    public final TreeMap d = new TreeMap();
    public long f = -1;
    public long g = -1;
    public long p = -1;
    public float r = 1.0f;
    public int x = -1;
    public boolean y = false;
    public final z44[] z = new z44[2];
    public final boolean[] A = new boolean[2];
    public final long[][] B = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 3, 10);
    public final int[] C = new int[3];
    public final int[] D = new int[3];
    public byte E = 2;
    public final ArrayDeque G = new ArrayDeque();
    public final ArrayList H = new ArrayList();
    public final HashMap J = new HashMap();
    public final HashMap K = new HashMap();
    public final ArrayList P = new ArrayList();

    public z01(o01 o01Var, boolean z) {
        this.a = o01Var;
        this.F = z;
    }

    public static void d(n01 n01Var) {
        if (n01Var != null) {
            n01Var.cancel();
        }
    }

    public static long m(long j) {
        long j2 = j / 1000;
        if (j - (1000 * j2) != 0 && (((j ^ 1000) >> 63) | 1) < 0) {
            j2--;
        }
        return j2 * 1000;
    }

    public final void A(long j, long j2, boolean z) {
        if (z && this.v == 0) {
            double d = j2 - j;
            k().d.b(Math.exp((-Math.pow(d / 1000.0d, 2.0d)) / 2.0d) * 1.4142135623730951d, Math.max(d, 5.0d));
        }
    }

    public final void B() {
        d(this.n);
        this.n = this.a.j(new i01(this, (byte) 4), 100L);
    }

    public final void C() {
        if (this.c == 4) {
            return;
        }
        this.a.d("stop");
        this.c = (byte) 4;
        this.b++;
        e(true);
        d(this.l);
        d(this.m);
        d(this.n);
        d(this.O);
        this.O = null;
        this.n = null;
        this.m = null;
        this.l = null;
        this.G.clear();
        this.L = null;
        int i = 0;
        this.M = false;
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f((u01) obj);
        }
        arrayList.clear();
    }

    public final long D() {
        if (this.G.isEmpty()) {
            return 0L;
        }
        return (r0.size() * 1000) - (this.L == null ? this.N : 0);
    }

    public final void E() {
        long j = this.k;
        o01 o01Var = this.a;
        long h = (j <= 0 || this.p < 0) ? -1L : ((o01Var.h() - this.k) + this.j) - this.p;
        float f = 1.0f;
        if (!this.F && this.c == 2 && this.q && !this.h && this.g < 0 && h >= 0 && this.f - this.p > 1000) {
            if (h - (Math.min(this.i * 1000, 1000L) + 3000) > (this.r > 1.0f ? 100L : 500L)) {
                if (o01Var.h() - this.k > 10000) {
                    if (!this.s) {
                        this.s = true;
                        o01Var.e(new f01(this, this.b, (byte) 0));
                    }
                    f = this.r;
                } else {
                    f = 1.05f;
                }
            }
        }
        if (f != this.r) {
            this.r = f;
            o01Var.d("playback rate " + f + ", latency " + h + " ms, target " + (Math.min(this.i * 1000, 1000L) + 3000) + " ms");
            o01Var.a(f);
        }
    }

    public final int a(z44 z44Var, long j, long j2, int i, int i2, long j3) {
        double b = z44Var.b();
        double max = j - Math.max(j2, this.w);
        if (max <= Math.max(b, 500.0d)) {
            return -1;
        }
        double c = c();
        double a = z44Var.a();
        double d = b / 1000.0d;
        double s = ((s(i) * 1.0d) / a) + d;
        if (s <= c) {
            return -1;
        }
        int i3 = i - 1;
        double d2 = Double.POSITIVE_INFINITY;
        int i4 = i;
        while (true) {
            if (i3 < i2) {
                i3 = i4;
                break;
            }
            double d3 = d;
            d2 = ((s(i3) * 1.0d) / a) + d3;
            if (d2 < Math.min(c, d3 + 1.0d)) {
                break;
            }
            i4 = i3;
            i3--;
            d = d3;
        }
        if (i3 == i || d2 >= s || d2 > 10.0d) {
            return -1;
        }
        double s2 = s(i3);
        if (z44Var.a() * 0.7d > s2) {
            this.z[this.y ? 1 : 0] = new z44(s2);
            this.A[this.y ? 1 : 0] = true;
        }
        this.a.d("abandon " + j3 + " q" + i + " -> q" + i3 + ", loading " + ((long) max) + " ms, buffer " + String.format("%.2f", Double.valueOf(c)) + " s");
        return i3;
    }

    public final long b() {
        long j = this.g;
        long m = j >= 0 ? m(j) : Math.max(this.f, 0L);
        while (true) {
            p01 p01Var = (p01) this.d.get(Long.valueOf(m));
            if (p01Var == null || !p01Var.a()) {
                break;
            }
            m += 1000;
        }
        if (this.g >= 0 || this.f >= 0) {
            return m;
        }
        return 0L;
    }

    public final double c() {
        long max;
        if (this.g >= 0) {
            return 0.0d;
        }
        long j = this.f;
        if (j < 0) {
            return 0.0d;
        }
        if (this.F) {
            max = t();
        } else {
            long j2 = this.p;
            if (j2 >= 0) {
                j = j2;
            }
            max = Math.max(0L, b() - j);
        }
        return max / 1000.0d;
    }

    public final void e(boolean z) {
        Iterator it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            p01 p01Var = (p01) ((Map.Entry) it.next()).getValue();
            n01 n01Var = p01Var.c;
            if (n01Var != null) {
                n01Var.cancel();
                p01Var.c = null;
                p01Var.e++;
                this.v--;
            }
            d(p01Var.d);
            p01Var.d = null;
            Iterator it2 = p01Var.k.values().iterator();
            while (it2.hasNext()) {
                g((x01) it2.next());
            }
            if (z || !p01Var.a()) {
                it.remove();
            }
        }
        this.e = b();
    }

    public final void f(u01 u01Var) {
        n01 n01Var = u01Var.e;
        if (n01Var != null) {
            n01Var.cancel();
            u01Var.e = null;
            this.v--;
        }
        u01Var.g++;
        d(u01Var.f);
        u01Var.f = null;
    }

    public final void g(x01 x01Var) {
        n01 n01Var = x01Var.d;
        if (n01Var != null) {
            n01Var.cancel();
            x01Var.d = null;
            this.v--;
        }
        x01Var.f++;
        d(x01Var.e);
        x01Var.e = null;
    }

    public final int[] h() {
        int[] iArr;
        int i;
        int i2;
        int intValue;
        long j;
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = ((w01) arrayList.get(i4)).b;
        }
        z44 z44Var = this.z[this.y ? 1 : 0];
        if (!o(z44Var) || size == 0) {
            return iArr2;
        }
        Integer[] numArr = new Integer[size];
        for (int i5 = 0; i5 < size; i5++) {
            numArr[i5] = Integer.valueOf(i5);
        }
        Arrays.sort(numArr, new l01(this, (byte) 0));
        double a = z44Var.a();
        double b = z44Var.b() / 1000.0d;
        double t = ((this.g >= 0 || this.f < 0) ? 0L : t()) / 1000.0d;
        int i6 = 0;
        while (true) {
            HashMap hashMap = this.J;
            if (i6 >= 2) {
                int[] iArr3 = iArr2;
                int i7 = i3;
                int[] iArr4 = new int[size];
                long j2 = 0;
                long j3 = 0;
                while (i3 < size) {
                    w01 w01Var = (w01) arrayList.get(i3);
                    w01Var.getClass();
                    iArr4[i3] = i7;
                    int i8 = i7;
                    j2 += s(i8);
                    Integer num = (Integer) hashMap.get(w01Var.a);
                    j3 = s(num != null ? num.intValue() : w01Var.b) + j3;
                    i3++;
                    i7 = i8;
                }
                int i9 = i7;
                if (j2 < j3) {
                    return iArr4;
                }
                for (int i10 = i9; i10 < size; i10++) {
                    Integer num2 = (Integer) hashMap.get(((w01) arrayList.get(i10)).a);
                    iArr3[i10] = num2 != null ? num2.intValue() : ((w01) arrayList.get(i10)).b;
                }
                return iArr3;
            }
            double d = i6 == 0 ? t : t + 1.0d;
            int[] iArr5 = (int[]) iArr2.clone();
            while (true) {
                iArr = iArr2;
                int i11 = i3;
                i = i11;
                i2 = i6;
                long j4 = 100000;
                while (i11 < iArr5.length) {
                    long s = s(iArr5[i11]) + j4;
                    Integer num3 = (Integer) hashMap.get(((w01) arrayList.get(i11)).a);
                    if (num3 != null) {
                        j = s;
                        if (iArr5[i11] > num3.intValue()) {
                            i = 1;
                        }
                    } else {
                        j = s;
                    }
                    i11++;
                    j4 = j;
                }
                double d2 = j4;
                if (d2 <= (i != 0 ? 0.7d : 0.95d) * a && ((d2 * 1.0d) / a) + b <= d) {
                    return iArr5;
                }
                for (int i12 = i; i12 < size; i12++) {
                    intValue = numArr[i12].intValue();
                    int i13 = iArr5[intValue];
                    ((w01) arrayList.get(intValue)).getClass();
                    if (i13 > 0) {
                        break;
                    }
                }
                iArr5[intValue] = iArr5[intValue] - 1;
                i3 = i;
                i6 = i2;
                iArr2 = iArr;
            }
            i6 = i2 + 1;
            i3 = i;
            iArr2 = iArr;
        }
    }

    public final void i(p01 p01Var, long j) {
        boolean a = p01Var.a();
        LinkedHashMap linkedHashMap = p01Var.k;
        if (a) {
            if (linkedHashMap.isEmpty() && p01Var.j == 0) {
                this.w = j;
                j();
                w();
                return;
            }
            z44 k = k();
            long j2 = p01Var.f;
            boolean z = p01Var.g;
            for (x01 x01Var : linkedHashMap.values()) {
                long j3 = x01Var.g;
                if (j3 < j2) {
                    z = x01Var.h;
                    j2 = j3;
                }
            }
            double max = j - Math.max(j2, this.w);
            if (z) {
                max -= k.b();
            }
            k.c(max, p01Var.l);
            this.w = j;
            j();
            w();
        }
    }

    public final void j() {
        boolean z = this.F;
        o01 o01Var = this.a;
        if (!z) {
            if (this.g >= 0) {
                long b = b();
                long j = this.g;
                if (b - j >= 2000) {
                    this.g = -1L;
                    this.h = false;
                    o01Var.d("player starts at " + j);
                    this.u = true;
                    o01Var.c(j);
                    this.f = m(j);
                    n();
                    return;
                }
                return;
            }
            long j2 = this.f;
            if (j2 >= 0) {
                if (this.h) {
                    long j3 = this.p;
                    if (j3 >= 0) {
                        j2 = j3;
                    }
                    if (b() - j2 < 2000) {
                        return;
                    }
                    o01Var.d("resume buffer loaded ahead of " + j2);
                    this.h = false;
                    this.u = true;
                }
                n();
                return;
            }
            return;
        }
        long j4 = this.g;
        TreeMap treeMap = this.d;
        if (j4 >= 0) {
            long m = m(j4);
            p01 p01Var = (p01) treeMap.get(Long.valueOf(m));
            if (p01Var == null || !p01Var.a()) {
                return;
            }
            this.N = (int) (this.g - m);
            this.f = m;
            this.g = -1L;
        }
        if (this.f >= 0) {
            while (true) {
                p01 p01Var2 = (p01) treeMap.get(Long.valueOf(this.f));
                if (p01Var2 == null) {
                    break;
                }
                LinkedHashMap linkedHashMap = p01Var2.k;
                if (!p01Var2.a()) {
                    break;
                }
                treeMap.remove(Long.valueOf(this.f));
                this.f += 1000;
                v01 v01Var = new v01(p01Var2.a, 0, p01Var2.h, p01Var2.i, linkedHashMap.isEmpty() ? p01Var2.j : 1000);
                for (x01 x01Var : linkedHashMap.values()) {
                    String str = x01Var.a;
                    v01Var.f.add(new y01(str, x01Var.b, x01Var.c, x01Var.i, x01Var.j));
                    Integer num = (Integer) this.K.put(str, Integer.valueOf(x01Var.c));
                    if (num == null || num.intValue() != x01Var.c) {
                        o01Var.d("video " + str + " quality " + num + " -> " + x01Var.c + " at " + p01Var2.a);
                    }
                }
                o01Var.b(v01Var);
                this.G.addLast(v01Var);
            }
            u();
        }
    }

    public final z44 k() {
        boolean z = this.y;
        z44[] z44VarArr = this.z;
        z44 z44Var = z44VarArr[z ? 1 : 0];
        if (z44Var != null) {
            return z44Var;
        }
        z44 z44Var2 = new z44(500000.0d);
        z44VarArr[z ? 1 : 0] = z44Var2;
        return z44Var2;
    }

    public final w01 l(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w01 w01Var = (w01) obj;
            if (w01Var.a.equals(str)) {
                return w01Var;
            }
        }
        return null;
    }

    public final void n() {
        while (true) {
            Long valueOf = Long.valueOf(this.f);
            TreeMap treeMap = this.d;
            p01 p01Var = (p01) treeMap.get(valueOf);
            if (p01Var == null || p01Var.h == null) {
                return;
            }
            treeMap.remove(Long.valueOf(this.f));
            this.f += 1000;
            this.a.b(new v01(p01Var.a, p01Var.b, p01Var.h, p01Var.i, p01Var.j));
        }
    }

    public final boolean o(z44 z44Var) {
        if (z44Var != null) {
            return z44Var.c.c >= 0.001d || this.A[this.y ? 1 : 0];
        }
        return false;
    }

    public final void p(p01 p01Var) {
        p01Var.d = null;
        o01 o01Var = this.a;
        p01Var.f = o01Var.h();
        int i = this.v;
        p01Var.g = i == 0;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = p01Var.e + 1;
        p01Var.e = i3;
        long j = p01Var.a;
        s01 s01Var = this.F ? new s01(j, 0, 0) : new s01(j, 1, p01Var.b);
        p01Var.c = new gn0((byte) 14);
        ri i4 = o01Var.i(s01Var, new g01(this, i2, p01Var, i3, (byte) 0));
        if (p01Var.e != i3 || p01Var.c == null) {
            return;
        }
        p01Var.c = i4;
    }

    public final void q(u01 u01Var) {
        u01Var.f = null;
        o01 o01Var = this.a;
        u01Var.h = o01Var.h();
        int i = this.v;
        u01Var.i = i == 0;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = u01Var.g + 1;
        u01Var.g = i3;
        u01Var.e = new gn0((byte) 14);
        ri i4 = o01Var.i(new s01(u01Var.a.a, u01Var.c, u01Var.d), new g01(this, i2, u01Var, i3, (byte) 1));
        if (u01Var.g != i3 || u01Var.e == null) {
            return;
        }
        u01Var.e = i4;
    }

    public final void r(final p01 p01Var, final x01 x01Var) {
        x01Var.e = null;
        o01 o01Var = this.a;
        x01Var.g = o01Var.h();
        int i = this.v;
        x01Var.h = i == 0;
        this.v = i + 1;
        final int i2 = this.b;
        final int i3 = x01Var.f + 1;
        x01Var.f = i3;
        x01Var.d = new gn0((byte) 14);
        ri i4 = o01Var.i(new s01(p01Var.a, x01Var.b, x01Var.c), new r01() { // from class: m01
            @Override // r01
            public final void b(q01 q01Var) {
                z01 z01Var = z01.this;
                z01Var.a.j(new k01(z01Var, i2, x01Var, i3, p01Var, q01Var), 0L);
            }
        });
        if (x01Var.f != i3 || x01Var.d == null) {
            return;
        }
        x01Var.d = i4;
    }

    public final long s(int i) {
        int i2 = this.C[i];
        if (i2 == 0) {
            return Q[i];
        }
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j += this.B[i][i3];
        }
        return j / i2;
    }

    public final long t() {
        long D = D();
        t01 t01Var = this.L;
        if (t01Var == null || !this.M) {
            return D;
        }
        return Math.max(0L, (Math.max(1000 - t01Var.c, 0L) + t01Var.b) - this.a.h()) + D;
    }

    public final void u() {
        long j;
        if (this.c != 4) {
            d(this.O);
            this.O = null;
            o01 o01Var = this.a;
            long h = o01Var.h();
            boolean z = this.M;
            ArrayDeque arrayDeque = this.G;
            if (z) {
                j = h;
            } else {
                long j2 = this.L == null ? 1000L : 2000L;
                if (arrayDeque.isEmpty() || D() < j2) {
                    return;
                }
                int i = this.L == null ? this.N : 0;
                v01 v01Var = (v01) arrayDeque.pollFirst();
                this.L = new t01(v01Var, h, i);
                o01Var.g(v01Var.a, i, h);
                j = h;
                this.M = true;
                if (!this.t) {
                    this.t = true;
                    B();
                }
            }
            long j3 = this.L.b;
            if (j3 > j) {
                this.O = o01Var.j(new i01(this, (byte) 1), j3 - j);
                return;
            }
            long max = Math.max(1000 - r1.c, 0L) + j3;
            if (!arrayDeque.isEmpty()) {
                long min = Math.min(this.L.b + Math.max(r1.d - r1.c, 0), max);
                if (min < max && (arrayDeque.size() - 1) * 1000 < 1000) {
                    min = max;
                }
                long max2 = Math.max(min, j);
                if (max2 <= max) {
                    v01 v01Var2 = (v01) arrayDeque.pollFirst();
                    this.L = new t01(v01Var2, max2, 0);
                    o01Var.g(v01Var2.a, 0, max2);
                    this.O = o01Var.j(new i01(this, (byte) 2), max2 - j);
                    return;
                }
            }
            if (j < max) {
                this.O = o01Var.j(new i01(this, (byte) 3), max - j);
                return;
            }
            this.M = false;
            this.i++;
            o01Var.d("stall after " + this.L.a + ", buffered to " + this.f);
            u();
        }
    }

    public final void v(p01 p01Var, HashMap hashMap) {
        if (hashMap != null) {
            ArrayList arrayList = this.H;
            if (arrayList.isEmpty()) {
                return;
            }
            int[] h = h();
            for (int i = 0; i < arrayList.size(); i++) {
                String str = ((w01) arrayList.get(i)).a;
                Integer num = (Integer) hashMap.get(str);
                LinkedHashMap linkedHashMap = p01Var.k;
                x01 x01Var = (x01) linkedHashMap.get(str);
                if (num == null) {
                    if (x01Var != null) {
                        g(x01Var);
                        linkedHashMap.remove(str);
                    }
                } else if (x01Var == null) {
                    x01 x01Var2 = new x01(str, num.intValue(), h[i]);
                    linkedHashMap.put(str, x01Var2);
                    r(p01Var, x01Var2);
                } else if (x01Var.b != num.intValue()) {
                    g(x01Var);
                    x01Var.b = num.intValue();
                    x01Var.i = null;
                    r(p01Var, x01Var);
                }
            }
        }
    }

    public final void w() {
        o01 o01Var;
        long j;
        long j2;
        long j3;
        int i;
        int i2;
        int i3 = 2;
        if (this.c != 2) {
            return;
        }
        d(this.l);
        this.l = null;
        while (true) {
            TreeMap treeMap = this.d;
            Iterator it = treeMap.values().iterator();
            int i4 = 0;
            while (it.hasNext()) {
                if (!((p01) it.next()).a()) {
                    i4++;
                }
            }
            if (i4 >= i3) {
                return;
            }
            o01 o01Var2 = this.a;
            boolean z = this.F;
            if (!z || this.g >= 0 || this.f < 0) {
                long j4 = this.e;
                if (z) {
                    j2 = this.g;
                    if (j2 >= 0) {
                        o01Var = o01Var2;
                        j = 1000;
                    } else {
                        long h = o01Var2.h();
                        t01 t01Var = this.L;
                        if (t01Var == null || !this.M) {
                            o01Var = o01Var2;
                            j = 1000;
                        } else {
                            j = 1000;
                            long j5 = t01Var.b;
                            if (j5 <= h) {
                                long j6 = t01Var.a;
                                o01Var = o01Var2;
                                long j7 = t01Var.c;
                                j2 = Math.min(h - j5, 1000 - j7) + j6 + j7;
                            } else {
                                o01Var = o01Var2;
                            }
                        }
                        ArrayDeque arrayDeque = this.G;
                        j2 = !arrayDeque.isEmpty() ? ((v01) arrayDeque.peekFirst()).a : Math.max(this.f, 0L);
                    }
                } else {
                    o01Var = o01Var2;
                    j = 1000;
                    j2 = this.g;
                    if (j2 < 0) {
                        j2 = this.p;
                        if (j2 < 0) {
                            j2 = Math.max(this.f, 0L);
                        }
                    }
                }
                j3 = j4 - j2;
            } else {
                j3 = (this.e - this.f) + t();
                o01Var = o01Var2;
                j = 1000;
            }
            if (j3 >= 30000) {
                return;
            }
            long h2 = (o01Var.h() - this.k) + this.j;
            long j8 = this.e;
            long j9 = j8 + j;
            if (j9 > h2) {
                this.l = o01Var.j(new i01(this, (byte) 5), j9 - h2);
                return;
            }
            o01 o01Var3 = o01Var;
            p01 p01Var = new p01(j8);
            treeMap.put(Long.valueOf(p01Var.a), p01Var);
            this.e += j;
            if (z) {
                i2 = 0;
            } else {
                z44 z44Var = this.z[this.y ? 1 : 0];
                if (o(z44Var)) {
                    double a = z44Var.a();
                    double b = z44Var.b() / 1000.0d;
                    double c = c();
                    int i5 = 0;
                    while (true) {
                        i = 1;
                        if (i5 < 2) {
                            double d = 1.0d;
                            double d2 = i5 == 0 ? c : c + 1.0d;
                            int i6 = this.E;
                            while (i6 >= 1) {
                                double d3 = d;
                                long s = s(i6);
                                int i7 = this.x;
                                double d4 = s;
                                if (d4 <= ((i7 < 0 || i6 <= i7) ? 0.95d : 0.7d) * a && ((d4 * d3) / a) + b <= d2) {
                                    i = i6;
                                    break;
                                } else {
                                    i6--;
                                    d = d3;
                                }
                            }
                            i5++;
                        } else {
                            int i8 = this.x;
                            int i9 = this.E;
                            if (i8 >= 0) {
                                i9 = Math.min(i8, i9);
                            }
                            if (s(1) >= s(i9)) {
                                i = i9;
                            }
                        }
                    }
                } else {
                    i = this.E;
                }
                i2 = i;
            }
            p01Var.b = i2;
            o01Var3.h();
            p(p01Var);
            if (z) {
                v(p01Var, this.I);
            }
            i3 = 2;
        }
    }

    public final void x(int i, int i2) {
        long[] jArr = this.B[i];
        int[] iArr = this.D;
        int i3 = iArr[i];
        jArr[i3] = ((i2 << 3) * 1000) / 1000;
        iArr[i] = (i3 + 1) % 10;
        int[] iArr2 = this.C;
        iArr2[i] = Math.min(iArr2[i] + 1, 10);
    }

    public final void y() {
        this.c = (byte) 1;
        this.a.e(new f01(this, this.b, (byte) 1));
    }

    public final void z(long j) {
        e(false);
        d(this.l);
        this.l = null;
        if (j <= 0) {
            y();
            return;
        }
        this.j = j;
        o01 o01Var = this.a;
        this.k = o01Var.h();
        long min = Math.min(Math.max(j - 30000, j - (Math.min(this.i * 1000, 1000L) + 3000)), j - 1000);
        if (this.f < 0) {
            this.g = min;
            this.e = m(min);
        } else {
            long m = m(min);
            long b = b();
            if (m > b) {
                e(true);
                ArrayList arrayList = this.P;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    f((u01) obj);
                }
                arrayList.clear();
                this.h = false;
                this.f = m;
                this.e = m;
            } else {
                this.e = b;
            }
        }
        StringBuilder o = qm8.o(j, "listener resync at server time ", ", fetching from ");
        o.append(this.e);
        o01Var.d(o.toString());
        w();
    }
}
