// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wp7 implements ec1, hxc {
    public final gc1 a;
    public final /* synthetic */ xp7 b;

    public wp7(xp7 xp7Var, gc1 gc1Var) {
        this.b = xp7Var;
        this.a = gc1Var;
    }

    @Override // hxc
    public final void a(e7a e7aVar, int i) {
        this.a.a(e7aVar, i);
    }

    @Override // ec1
    public final sv2 b(Object obj, vv4 vv4Var) {
        xp7 xp7Var = this.b;
        fc1 fc1Var = new fc1(xp7Var, this);
        sv2 E = this.a.E((whc) obj, fc1Var);
        if (E != null) {
            xp7.h.set(xp7Var, null);
        }
        return E;
    }

    @Override // ec1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // gz2
    public final tz2 getContext() {
        return this.a.e;
    }

    @Override // gz2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
