// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xrb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ esb b;

    public /* synthetic */ xrb(esb esbVar, byte b) {
        this.a = b;
        this.b = esbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        esb esbVar = this.b;
        switch (b) {
            case 0:
                esbVar.b();
                break;
            case 1:
                an.h3(new xrb(esbVar, (byte) 0));
                break;
            case 2:
                esbVar.dismiss();
                break;
            default:
                rx9 rx9Var = esbVar.L;
                if (rx9Var != null) {
                    rx9Var.a(null);
                    esbVar.L = null;
                }
                esbVar.dismiss();
                break;
        }
    }
}
