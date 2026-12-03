// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
