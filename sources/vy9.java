// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vy9 extends nle {
    public final /* synthetic */ zy9 a;

    public vy9(zy9 zy9Var) {
        this.a = zy9Var;
    }

    @Override // nle
    public final boolean a(int i, int i2) {
        zy9 zy9Var = this.a;
        return ((wy9) zy9Var.n.get(i)).equals(zy9Var.r.get(i2));
    }

    @Override // nle
    public final boolean b(int i, int i2) {
        zy9 zy9Var = this.a;
        return ((wy9) zy9Var.n.get(i)).a.h == ((wy9) zy9Var.r.get(i2)).a.h;
    }

    @Override // nle
    public final int c() {
        return this.a.r.size();
    }

    @Override // nle
    public final int d() {
        return this.a.n.size();
    }
}
