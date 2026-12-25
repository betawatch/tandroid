// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yx0 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r04 b;

    public /* synthetic */ yx0(r04 r04Var, byte b) {
        this.a = b;
        this.b = r04Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        r04 r04Var = this.b;
        switch (b) {
            case 0:
                cn.x1(r04Var);
                cn.h3((Runnable) obj, 80L);
                break;
            default:
                r04Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
