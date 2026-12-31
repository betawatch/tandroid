// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vt2 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public vt2(float f, int i, long j) {
        a7i.f(j > 0);
        a7i.f(f > 0.0f);
        a7i.f(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((j / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final vt2 a() {
        return new vt2(this.a, 0, this.d);
    }

    public final boolean b() {
        return this.e < this.c;
    }
}
