// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya6 implements my2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs8 b;

    public /* synthetic */ ya6(fs8 fs8Var, byte b) {
        this.a = b;
        this.b = fs8Var;
    }

    @Override // my2
    public final void accept(Object obj) {
        byte b = this.a;
        fs8 fs8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                fs8Var.h0(num);
                break;
            default:
                fs8Var.g0(num);
                break;
        }
    }
}
