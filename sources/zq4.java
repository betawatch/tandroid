// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zq4 implements kq4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj9 b;

    public /* synthetic */ zq4(mj9 mj9Var, byte b) {
        this.a = b;
        this.b = mj9Var;
    }

    @Override // kq4
    public final Object c(Object obj, nz2 nz2Var) {
        byte b = this.a;
        mj9 mj9Var = this.b;
        switch (b) {
            case 0:
                mj9Var.a = obj;
                throw new j1(this);
            default:
                mj9Var.a = obj;
                throw new j1(this);
        }
    }
}
