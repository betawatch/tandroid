// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class wa7 implements kb7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ wa7(lb7 lb7Var, long j, byte b) {
        this.a = b;
        this.b = lb7Var;
        this.c = j;
    }

    @Override // kb7
    public final void a(s97 s97Var) {
        byte b = this.a;
        long j = this.c;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                ta7 ta7Var = lb7Var.j;
                ta7Var.t();
                ta7Var.t.W((int) j);
                break;
            default:
                ta7 ta7Var2 = lb7Var.j;
                ta7Var2.t();
                ta7Var2.t.c(j);
                break;
        }
    }
}
