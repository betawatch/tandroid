// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ys2 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public ys2(float f, int i, long j) {
        d7i.f(j > 0);
        d7i.f(f > 0.0f);
        d7i.f(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((j / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final ys2 a() {
        return new ys2(this.a, 0, this.d);
    }

    public final boolean b() {
        return this.e < this.c;
    }
}
