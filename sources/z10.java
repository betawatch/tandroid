// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class z10 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final x00 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public z10(y10 y10Var) {
        this.a = y10Var.a;
        this.b = y10Var.b;
        this.c = y10Var.c;
        this.d = y10Var.d;
        this.e = y10Var.e;
        this.f = y10Var.f;
        this.g = y10Var.g;
        this.h = y10Var.h;
        this.i = y10Var.i;
        this.j = y10Var.j;
        this.k = y10Var.k;
    }

    public final y10 a() {
        y10 y10Var = new y10();
        y10Var.a = this.a;
        y10Var.b = this.b;
        y10Var.c = this.c;
        y10Var.d = this.d;
        y10Var.e = this.e;
        y10Var.f = this.f;
        y10Var.g = this.g;
        y10Var.h = this.h;
        y10Var.i = this.i;
        y10Var.j = this.j;
        y10Var.k = this.k;
        return y10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z10.class != obj.getClass()) {
            return false;
        }
        z10 z10Var = (z10) obj;
        return this.a == z10Var.a && this.b == z10Var.b && this.c == z10Var.c && this.d == z10Var.d && this.e == z10Var.e && this.f == z10Var.f && this.h == z10Var.h && this.i == z10Var.i && this.j == z10Var.j && this.k == z10Var.k && this.g.equals(z10Var.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
