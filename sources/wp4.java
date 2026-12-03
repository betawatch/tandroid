// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class wp4 implements hp4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd9 b;

    public /* synthetic */ wp4(zd9 zd9Var, byte b) {
        this.a = b;
        this.b = zd9Var;
    }

    @Override // hp4
    public final Object c(Object obj, xy2 xy2Var) {
        byte b = this.a;
        zd9 zd9Var = this.b;
        switch (b) {
            case 0:
                zd9Var.a = obj;
                throw new j1(this);
            default:
                zd9Var.a = obj;
                throw new j1(this);
        }
    }
}
