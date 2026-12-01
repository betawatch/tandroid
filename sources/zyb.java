// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zyb extends azb {
    @Override // azb
    /* renamed from: B */
    public final azb s() {
        super.s();
        this.m = new ry();
        return this;
    }

    @Override // azb, lx5
    public final /* bridge */ /* synthetic */ lx5 s() {
        s();
        return this;
    }

    @Override // lx5
    public final String toString() {
        ry ryVar = this.m;
        if (ryVar == null || ryVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
