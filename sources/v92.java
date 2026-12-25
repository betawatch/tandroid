// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class v92 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ v92(ta2 ta2Var, int i, byte b) {
        this.a = b;
        this.b = ta2Var;
        this.c = i;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        ta2 ta2Var = this.b;
        switch (b) {
            case 0:
                ta2Var.w0(i, (ax8) obj);
                break;
            default:
                ta2Var.w0(i, new fx8((String) obj));
                break;
        }
    }
}
