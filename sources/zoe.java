// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zoe extends ape {
    @Override // ape
    /* renamed from: B */
    public final ape s() {
        super.s();
        this.m = new f00();
        return this;
    }

    @Override // ape, j16
    public final /* bridge */ /* synthetic */ j16 s() {
        s();
        return this;
    }

    @Override // j16
    public final String toString() {
        f00 f00Var = this.m;
        if (f00Var == null || f00Var.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
