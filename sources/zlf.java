// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zlf extends eef {
    public final /* synthetic */ nnf n;

    public zlf(nnf nnfVar) {
        this.n = nnfVar;
    }

    @Override // eef
    public final String a() {
        ngf ngfVar = (ngf) this.n.a.get();
        return ngfVar == null ? "Completer object has been garbage collected, future will fail soon" : uv6.o("tag=[", String.valueOf(ngfVar.a), "]");
    }
}
