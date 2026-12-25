// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yt2 extends au2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ cu2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yt2(cu2 cu2Var, byte b) {
        super(cu2Var);
        this.f = b;
        this.h = cu2Var;
    }

    @Override // au2
    public final Object a(int i) {
        byte b = this.f;
        cu2 cu2Var = this.h;
        switch (b) {
            case 0:
                return cu2Var.g(i);
            case 1:
                return new bu2(cu2Var, i);
            default:
                return cu2Var.l(i);
        }
    }
}
