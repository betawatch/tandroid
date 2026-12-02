// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
