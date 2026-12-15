// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class w3c extends x3c {
    @Override // x3c
    /* renamed from: B */
    public final x3c s() {
        super.s();
        this.m = new pz();
        return this;
    }

    @Override // x3c, t06
    public final /* bridge */ /* synthetic */ t06 s() {
        s();
        return this;
    }

    @Override // t06
    public final String toString() {
        pz pzVar = this.m;
        if (pzVar == null || pzVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
