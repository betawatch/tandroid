// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z3a extends xre {
    public final /* synthetic */ d4a a;

    public z3a(d4a d4aVar) {
        this.a = d4aVar;
    }

    @Override // xre
    public final boolean a(int i, int i2) {
        d4a d4aVar = this.a;
        return ((a4a) d4aVar.n.get(i)).equals(d4aVar.r.get(i2));
    }

    @Override // xre
    public final boolean b(int i, int i2) {
        d4a d4aVar = this.a;
        return ((a4a) d4aVar.n.get(i)).a.h == ((a4a) d4aVar.r.get(i2)).a.h;
    }

    @Override // xre
    public final int c() {
        return this.a.r.size();
    }

    @Override // xre
    public final int d() {
        return this.a.n.size();
    }
}
