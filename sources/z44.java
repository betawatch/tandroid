// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z44 {
    public final double a;
    public final y44 b = new y44(9.0d);
    public final y44 c = new y44(3.0d);
    public final y44 d = new y44(9.0d);

    public z44(double d) {
        this.a = d;
    }

    public final double a() {
        y44 y44Var = this.c;
        return y44Var.c >= 0.001d ? Math.min(y44Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        y44 y44Var = this.d;
        if (y44Var.c >= 0.001d) {
            return y44Var.a();
        }
        return 100.0d;
    }

    public final void c(double d, long j) {
        if (j <= 0) {
            return;
        }
        double max = (j * 8.0d) / (Math.max(d, 50.0d) / 1000.0d);
        this.c.b(1.0d, max);
        this.b.b(1.0d, max);
    }
}
