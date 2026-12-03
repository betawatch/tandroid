// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class w1a extends spe {
    public final /* synthetic */ a2a a;

    public w1a(a2a a2aVar) {
        this.a = a2aVar;
    }

    @Override // spe
    public final boolean a(int i, int i2) {
        a2a a2aVar = this.a;
        return ((x1a) a2aVar.n.get(i)).equals(a2aVar.r.get(i2));
    }

    @Override // spe
    public final boolean b(int i, int i2) {
        a2a a2aVar = this.a;
        return ((x1a) a2aVar.n.get(i)).a.h == ((x1a) a2aVar.r.get(i2)).a.h;
    }

    @Override // spe
    public final int c() {
        return this.a.r.size();
    }

    @Override // spe
    public final int d() {
        return this.a.n.size();
    }
}
