// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yhf extends ut2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ wt2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yhf(wt2 wt2Var, byte b) {
        super(wt2Var, (byte) 0);
        this.f = b;
        this.h = wt2Var;
    }

    @Override // ut2
    public final Object b(int i) {
        byte b = this.f;
        wt2 wt2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = wt2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new mjf(wt2Var, i);
            default:
                Object[] objArr2 = wt2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
