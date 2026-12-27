// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xi3 extends zi3 implements Comparable {
    public final boolean H;
    public final boolean e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public xi3(int i, v5e v5eVar, int i2, wi3 wi3Var, int i3, String str, String str2) {
        super(i, v5eVar, i2);
        int i4;
        boolean z = false;
        this.f = de9.c(i3, false);
        int i5 = this.d.e;
        int i6 = wi3Var.C;
        tq9 tq9Var = wi3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        tq9 u = str2 != null ? t06.u(str2) : tq9Var.isEmpty() ? t06.u("") : tq9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = bj3.g(this.d, (String) u.get(i8), wi3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : wi3Var.A;
        int i10 = this.d.f;
        qa8 qa8Var = bj3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        cx4 cx4Var = this.d;
        this.H = (cx4Var.f & 1088) != 0;
        int f = bj3.f(cx4Var, wi3Var.z);
        this.x = f;
        int g = bj3.g(this.d, str, bj3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (tq9Var.isEmpty() && bitCount > 0) || ((tq9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || wi3Var.x));
        if (de9.c(i3, wi3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // zi3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // zi3
    public final boolean b(zi3 zi3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(xi3 xi3Var) {
        au2 d = au2.a.d(this.f, xi3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(xi3Var.r);
        ry7 ry7Var = ry7.b;
        ry7 ry7Var2 = ry7.c;
        au2 c = d.c(valueOf, valueOf2, ry7Var2);
        int i = xi3Var.s;
        int i2 = this.s;
        au2 a = c.a(i2, i);
        int i3 = xi3Var.w;
        int i4 = this.w;
        au2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(xi3Var.x), ry7Var2).d(this.h, xi3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(xi3Var.n);
        if (i2 != 0) {
            ry7Var = ry7Var2;
        }
        au2 a2 = d2.c(valueOf3, valueOf4, ry7Var).a(this.y, xi3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, xi3Var.H);
        }
        return a2.f();
    }
}
