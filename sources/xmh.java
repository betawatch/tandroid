// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xmh extends dfh {
    public final /* synthetic */ loh n;

    public xmh(loh lohVar) {
        this.n = lohVar;
    }

    @Override // dfh
    public final String a() {
        lhh lhhVar = (lhh) this.n.a.get();
        return lhhVar == null ? "Completer object has been garbage collected, future will fail soon" : cz6.n("tag=[", String.valueOf(lhhVar.a), "]");
    }
}
