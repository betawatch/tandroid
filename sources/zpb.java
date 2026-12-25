// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class zpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rqb b;
    public final /* synthetic */ z63 c;

    public /* synthetic */ zpb(rqb rqbVar, z63 z63Var, byte b) {
        this.a = b;
        this.b = rqbVar;
        this.c = z63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        z63 z63Var = this.c;
        rqb rqbVar = this.b;
        switch (b) {
            case 0:
                if (!rqbVar.i) {
                    rqbVar.f = z63Var;
                    rqbVar.a();
                    Runnable runnable2 = rqbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (z63Var != null) {
                    rqb.M = rqbVar.b;
                    rqb.N = z63Var;
                }
                if (!rqbVar.i) {
                    rqbVar.f = z63Var;
                    if (z63Var != null && (runnable = rqbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
