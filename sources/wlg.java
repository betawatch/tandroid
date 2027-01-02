// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wlg extends uo2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ wo2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wlg(wo2 wo2Var, byte b) {
        super(wo2Var, (char) 0);
        this.f = b;
        this.h = wo2Var;
    }

    @Override // uo2
    public final Object b(int i) {
        byte b = this.f;
        wo2 wo2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = wo2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new vmg(wo2Var, i);
            default:
                Object[] objArr2 = wo2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
