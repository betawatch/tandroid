// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zvd {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final String E;
    public static final Object p = new Object();
    public static final l67 q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public Object a = p;
    public l67 b = q;
    public Object c;
    public long d;
    public long e;
    public long f;
    public boolean g;
    public boolean h;
    public f67 i;
    public boolean j;
    public long k;
    public long l;
    public int m;
    public int n;
    public long o;

    static {
        y57 y57Var = new y57();
        y57Var.b = "androidx.media3.common.Timeline";
        y57Var.e = Uri.EMPTY;
        q = y57Var.a();
        r = "1";
        s = "2";
        t = "3";
        u = "4";
        v = "5";
        w = "6";
        x = "7";
        y = "8";
        z = "9";
        A = "a";
        B = "b";
        C = "c";
        D = "d";
        E = "e";
    }

    public final boolean a() {
        return this.i != null;
    }

    public final void b(Object obj, l67 l67Var, Object obj2, long j, long j2, long j3, boolean z2, boolean z3, f67 f67Var, long j4, long j5, int i, int i2, long j6) {
        this.a = obj;
        if (l67Var == null) {
            l67Var = q;
        }
        this.b = l67Var;
        this.c = obj2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = z2;
        this.h = z3;
        this.i = f67Var;
        this.k = j4;
        this.l = j5;
        this.m = i;
        this.n = i2;
        this.o = j6;
        this.j = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !zvd.class.equals(obj.getClass())) {
            return false;
        }
        zvd zvdVar = (zvd) obj;
        return Objects.equals(this.a, zvdVar.a) && Objects.equals(this.b, zvdVar.b) && Objects.equals(this.c, zvdVar.c) && Objects.equals(this.i, zvdVar.i) && this.d == zvdVar.d && this.e == zvdVar.e && this.f == zvdVar.f && this.g == zvdVar.g && this.h == zvdVar.h && this.j == zvdVar.j && this.k == zvdVar.k && this.l == zvdVar.l && this.m == zvdVar.m && this.n == zvdVar.n && this.o == zvdVar.o;
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + ((this.a.hashCode() + e38.t3) * 31)) * 31;
        Object obj = this.c;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        f67 f67Var = this.i;
        int hashCode3 = (hashCode2 + (f67Var != null ? f67Var.hashCode() : 0)) * 31;
        long j = this.d;
        int i = (hashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31;
        long j4 = this.k;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.l;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.m) * 31) + this.n) * 31;
        long j6 = this.o;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
