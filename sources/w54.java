// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w54 {
    public final double a;
    public final v54 b = new v54(9.0d);
    public final v54 c = new v54(3.0d);
    public final v54 d = new v54(9.0d);

    public w54(double d) {
        this.a = d;
    }

    public final double a() {
        v54 v54Var = this.c;
        return v54Var.c >= 0.001d ? Math.min(v54Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        v54 v54Var = this.d;
        if (v54Var.c >= 0.001d) {
            return v54Var.a();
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
