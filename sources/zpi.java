// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zpi extends gii {
    public final /* synthetic */ nri n;

    public zpi(nri nriVar) {
        this.n = nriVar;
    }

    @Override // gii
    public final String a() {
        oki okiVar = (oki) this.n.a.get();
        return okiVar == null ? "Completer object has been garbage collected, future will fail soon" : zo6.o("tag=[", String.valueOf(okiVar.a), "]");
    }
}
