// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vx7 implements xd1, zbd {
    public final zd1 a;
    public final /* synthetic */ wx7 b;

    public vx7(wx7 wx7Var, zd1 zd1Var) {
        this.b = wx7Var;
        this.a = zd1Var;
    }

    @Override // zbd
    public final void a(rha rhaVar, int i) {
        this.a.a(rhaVar, i);
    }

    @Override // xd1
    public final e36 b(Object obj, s15 s15Var) {
        wx7 wx7Var = this.b;
        yd1 yd1Var = new yd1(wx7Var, this);
        e36 E = this.a.E((nuc) obj, yd1Var);
        if (E != null) {
            wx7.h.set(wx7Var, null);
        }
        return E;
    }

    @Override // xd1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // x13
    public final k23 getContext() {
        return this.a.e;
    }

    @Override // x13
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
