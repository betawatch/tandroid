// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do1 b;

    public /* synthetic */ zn1(do1 do1Var, byte b) {
        this.a = b;
        this.b = do1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        do1 do1Var = this.b;
        switch (b) {
            case 0:
                ao1 ao1Var = do1Var.o0;
                if (ao1Var != null) {
                    ao1Var.A0(do1Var);
                    break;
                }
                break;
            default:
                do1Var.requestLayout();
                break;
        }
    }
}
