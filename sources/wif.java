// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wif extends tt2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ vt2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wif(vt2 vt2Var, byte b) {
        super(vt2Var, (char) 0);
        this.f = b;
        this.h = vt2Var;
    }

    @Override // tt2
    public final Object b(int i) {
        byte b = this.f;
        vt2 vt2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = vt2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new ujf(vt2Var, i);
            default:
                Object[] objArr2 = vt2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
