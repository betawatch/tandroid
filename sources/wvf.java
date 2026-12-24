// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class wvf extends bof {
    public final /* synthetic */ kxf n;

    public wvf(kxf kxfVar) {
        this.n = kxfVar;
    }

    @Override // bof
    public final String a() {
        kqf kqfVar = (kqf) this.n.a.get();
        return kqfVar == null ? "Completer object has been garbage collected, future will fail soon" : ho4.x("tag=[", String.valueOf(kqfVar.a), "]");
    }
}
