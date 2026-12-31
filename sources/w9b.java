// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class w9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qab b;
    public final /* synthetic */ oh2 c;

    public /* synthetic */ w9b(qab qabVar, oh2 oh2Var, byte b) {
        this.a = b;
        this.b = qabVar;
        this.c = oh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        oh2 oh2Var = this.c;
        qab qabVar = this.b;
        switch (b) {
            case 0:
                if (!qabVar.i) {
                    qabVar.f = oh2Var;
                    qabVar.a();
                    Runnable runnable2 = qabVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (oh2Var != null) {
                    qab.T = qabVar.b;
                    qab.U = oh2Var;
                }
                if (!qabVar.i) {
                    qabVar.f = oh2Var;
                    if (oh2Var != null && (runnable = qabVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
