// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class w0f extends x0f {
    @Override // x0f
    /* renamed from: B */
    public final x0f s() {
        super.s();
        this.m = new b00();
        return this;
    }

    @Override // x0f, zx5
    public final /* bridge */ /* synthetic */ zx5 s() {
        s();
        return this;
    }

    @Override // zx5
    public final String toString() {
        b00 b00Var = this.m;
        if (b00Var == null || b00Var.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
