// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wwb extends xwb {
    @Override // xwb
    /* renamed from: B */
    public final xwb s() {
        super.s();
        this.m = new fz();
        return this;
    }

    @Override // xwb, ew5
    public final /* bridge */ /* synthetic */ ew5 s() {
        s();
        return this;
    }

    @Override // ew5
    public final String toString() {
        fz fzVar = this.m;
        if (fzVar == null || fzVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
