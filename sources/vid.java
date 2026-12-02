// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class vid extends mq2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ oq2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vid(oq2 oq2Var, byte b) {
        super(oq2Var, (char) 0);
        this.f = b;
        this.h = oq2Var;
    }

    @Override // mq2
    public final Object b(int i) {
        byte b = this.f;
        oq2 oq2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = oq2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new ujd(oq2Var, i);
            default:
                Object[] objArr2 = oq2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
