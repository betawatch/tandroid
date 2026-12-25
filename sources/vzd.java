// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vzd extends au2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ cu2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vzd(cu2 cu2Var, byte b) {
        super(cu2Var, (char) 0);
        this.f = b;
        this.h = cu2Var;
    }

    @Override // au2
    public final Object b(int i) {
        byte b = this.f;
        cu2 cu2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = cu2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new t0e(cu2Var, i);
            default:
                Object[] objArr2 = cu2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
