// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class y93 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea3 b;

    public /* synthetic */ y93(ea3 ea3Var, byte b) {
        this.a = b;
        this.b = ea3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ea3 ea3Var = this.b;
        switch (b) {
            case 0:
                ea3Var.a.invalidate();
                break;
            default:
                xfa xfaVar = ea3Var.c;
                if (xfaVar.getParent() != null) {
                    if (ea3Var.d) {
                        cn.F2(xfaVar);
                    } else {
                        try {
                            ea3Var.b.removeView(xfaVar);
                        } catch (Exception unused) {
                        }
                    }
                    s69 s69Var = ea3Var.q;
                    if (s69Var != null) {
                        s69Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
