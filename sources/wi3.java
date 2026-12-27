// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wi3 extends yi3 implements Comparable {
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

    public wi3(int i, i4e i4eVar, int i2, vi3 vi3Var, int i3, String str, String str2) {
        super(i, i4eVar, i2);
        int i4;
        boolean z = false;
        this.f = dd9.c(i3, false);
        int i5 = this.d.e;
        int i6 = vi3Var.C;
        up9 up9Var = vi3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        up9 u = str2 != null ? r06.u(str2) : up9Var.isEmpty() ? r06.u("") : up9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = aj3.g(this.d, (String) u.get(i8), vi3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : vi3Var.A;
        int i10 = this.d.f;
        s98 s98Var = aj3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        bx4 bx4Var = this.d;
        this.H = (bx4Var.f & 1088) != 0;
        int f = aj3.f(bx4Var, vi3Var.z);
        this.x = f;
        int g = aj3.g(this.d, str, aj3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (up9Var.isEmpty() && bitCount > 0) || ((up9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || vi3Var.x));
        if (dd9.c(i3, vi3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // yi3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // yi3
    public final boolean b(yi3 yi3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(wi3 wi3Var) {
        zt2 d = zt2.a.d(this.f, wi3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(wi3Var.r);
        dy7 dy7Var = dy7.b;
        dy7 dy7Var2 = dy7.c;
        zt2 c = d.c(valueOf, valueOf2, dy7Var2);
        int i = wi3Var.s;
        int i2 = this.s;
        zt2 a = c.a(i2, i);
        int i3 = wi3Var.w;
        int i4 = this.w;
        zt2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(wi3Var.x), dy7Var2).d(this.h, wi3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(wi3Var.n);
        if (i2 != 0) {
            dy7Var = dy7Var2;
        }
        zt2 a2 = d2.c(valueOf3, valueOf4, dy7Var).a(this.y, wi3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, wi3Var.H);
        }
        return a2.f();
    }
}
