// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xq2 extends zq2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ br2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xq2(br2 br2Var, byte b) {
        super(br2Var);
        this.f = b;
        this.h = br2Var;
    }

    @Override // zq2
    public final Object a(int i) {
        byte b = this.f;
        br2 br2Var = this.h;
        switch (b) {
            case 0:
                return br2Var.g(i);
            case 1:
                return new ar2(br2Var, i);
            default:
                return br2Var.l(i);
        }
    }
}
