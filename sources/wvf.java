// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wvf extends aof {
    public final /* synthetic */ kxf n;

    public wvf(kxf kxfVar) {
        this.n = kxfVar;
    }

    @Override // aof
    public final String a() {
        jqf jqfVar = (jqf) this.n.a.get();
        return jqfVar == null ? "Completer object has been garbage collected, future will fail soon" : ho4.x("tag=[", String.valueOf(jqfVar.a), "]");
    }
}
