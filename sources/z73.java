// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class z73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g73 b;
    public final /* synthetic */ u45 c;

    public /* synthetic */ z73(g73 g73Var, u45 u45Var, byte b) {
        this.a = b;
        this.b = g73Var;
        this.c = u45Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        g73 g73Var = this.b;
        switch (b) {
            case 0:
                g73Var.b(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new t45("No provider data returned", (byte) 2);
                }
                g73Var.b(obj);
                break;
            default:
                g73Var.b(obj);
                break;
        }
    }
}
