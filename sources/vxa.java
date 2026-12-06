// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vxa implements bz2, yz2 {
    public final bz2 a;
    public final oz2 b;

    public vxa(bz2 bz2Var, oz2 oz2Var) {
        this.a = bz2Var;
        this.b = oz2Var;
    }

    @Override // yz2
    public final yz2 getCallerFrame() {
        bz2 bz2Var = this.a;
        if (bz2Var instanceof yz2) {
            return (yz2) bz2Var;
        }
        return null;
    }

    @Override // bz2
    public final oz2 getContext() {
        return this.b;
    }

    @Override // bz2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
