// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xi8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public xi8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(xi8 xi8Var) {
        return (float) Math.sqrt(Math.pow(this.c - xi8Var.c, 2.0d) + Math.pow(this.b - xi8Var.b, 2.0d) + Math.pow(this.a - xi8Var.a, 2.0d));
    }

    public final xi8 b(xi8 xi8Var) {
        return new xi8((this.a + xi8Var.a) * 0.5d, (this.b + xi8Var.b) * 0.5d, (this.c + xi8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xi8)) {
            return false;
        }
        xi8 xi8Var = (xi8) obj;
        return this.a == xi8Var.a && this.b == xi8Var.b && this.c == xi8Var.c;
    }

    public xi8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
