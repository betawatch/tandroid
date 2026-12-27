// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yxd extends zxd {
    @Override // zxd
    /* renamed from: B */
    public final zxd s() {
        super.s();
        this.m = new u00();
        return this;
    }

    @Override // zxd, b76
    public final /* bridge */ /* synthetic */ b76 s() {
        s();
        return this;
    }

    @Override // b76
    public final String toString() {
        u00 u00Var = this.m;
        if (u00Var == null || u00Var.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
