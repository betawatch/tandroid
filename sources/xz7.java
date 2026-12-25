// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o08 b;
    public final /* synthetic */ p08 c;

    public /* synthetic */ xz7(o08 o08Var, p08 p08Var, byte b) {
        this.a = b;
        this.b = o08Var;
        this.c = p08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p08 p08Var = this.c;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                o08Var.F0(p08Var.g);
                break;
            case 1:
                o08Var.F0(p08Var.h);
                break;
            case 2:
                o08Var.F0(p08Var.d);
                break;
            default:
                o08Var.getClass();
                if (!p08Var.j) {
                    p08Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        j08 j08Var = o08Var.b[i].h;
                        if (j08Var != null) {
                            j08Var.j3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
