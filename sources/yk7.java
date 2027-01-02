// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yk7 implements pb1, oxf {
    public final rb1 a;
    public final /* synthetic */ zk7 b;

    public yk7(zk7 zk7Var, rb1 rb1Var) {
        this.b = zk7Var;
        this.a = rb1Var;
    }

    @Override // oxf
    public final void a(zy9 zy9Var, int i) {
        this.a.a(zy9Var, i);
    }

    @Override // pb1
    public final za4 b(Object obj, dt4 dt4Var) {
        zk7 zk7Var = this.b;
        qb1 qb1Var = new qb1(zk7Var, this);
        za4 E = this.a.E((egf) obj, qb1Var);
        if (E != null) {
            zk7.h.set(zk7Var, null);
        }
        return E;
    }

    @Override // pb1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // iw2
    public final uw2 getContext() {
        return this.a.e;
    }

    @Override // iw2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
