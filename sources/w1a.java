// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class w1a extends rpe {
    public final /* synthetic */ a2a a;

    public w1a(a2a a2aVar) {
        this.a = a2aVar;
    }

    @Override // rpe
    public final boolean a(int i, int i2) {
        a2a a2aVar = this.a;
        return ((x1a) a2aVar.n.get(i)).equals(a2aVar.r.get(i2));
    }

    @Override // rpe
    public final boolean b(int i, int i2) {
        a2a a2aVar = this.a;
        return ((x1a) a2aVar.n.get(i)).a.h == ((x1a) a2aVar.r.get(i2)).a.h;
    }

    @Override // rpe
    public final int c() {
        return this.a.r.size();
    }

    @Override // rpe
    public final int d() {
        return this.a.n.size();
    }
}
