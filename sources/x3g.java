// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x3g extends dwf {
    public final /* synthetic */ l5g n;

    public x3g(l5g l5gVar) {
        this.n = l5gVar;
    }

    @Override // dwf
    public final String a() {
        lyf lyfVar = (lyf) this.n.a.get();
        return lyfVar == null ? "Completer object has been garbage collected, future will fail soon" : jz6.n("tag=[", String.valueOf(lyfVar.a), "]");
    }
}
