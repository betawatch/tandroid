// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class x6c extends y6c {
    @Override // y6c
    /* renamed from: B */
    public final y6c s() {
        super.s();
        this.m = new pz();
        return this;
    }

    @Override // y6c, j16
    public final /* bridge */ /* synthetic */ j16 s() {
        s();
        return this;
    }

    @Override // j16
    public final String toString() {
        pz pzVar = this.m;
        if (pzVar == null || pzVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
