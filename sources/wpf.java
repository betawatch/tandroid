// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wpf extends bif {
    public final /* synthetic */ krf n;

    public wpf(krf krfVar) {
        this.n = krfVar;
    }

    @Override // bif
    public final String a() {
        kkf kkfVar = (kkf) this.n.a.get();
        return kkfVar == null ? "Completer object has been garbage collected, future will fail soon" : xg4.y("tag=[", String.valueOf(kkfVar.a), "]");
    }
}
