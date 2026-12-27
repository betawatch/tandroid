// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fz8 b;

    public /* synthetic */ xy8(fz8 fz8Var, boolean z) {
        this.a = (byte) 0;
        this.b = fz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fz8 fz8Var = this.b;
        switch (b) {
            case 0:
                an.h3(new xy8(fz8Var, (byte) 3));
                wf2 wf2Var = fz8Var.P;
                if (wf2Var != null) {
                    wf2Var.setVisibility(0);
                    wf2 wf2Var2 = fz8Var.P;
                    wf2Var2.j6 = null;
                    wf2Var2.invalidate();
                }
                jw1 jw1Var = fz8Var.i0;
                if (jw1Var != null) {
                    an.h3(jw1Var);
                    fz8Var.i0 = null;
                    break;
                }
                break;
            case 1:
                fz8Var.b(false);
                break;
            case 2:
                fz8Var.b(false);
                break;
            default:
                fz8Var.c();
                break;
        }
    }

    public /* synthetic */ xy8(fz8 fz8Var, byte b) {
        this.a = b;
        this.b = fz8Var;
    }
}
