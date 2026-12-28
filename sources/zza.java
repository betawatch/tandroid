// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class zza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ f35 c;

    public /* synthetic */ zza(c3b c3bVar, f35 f35Var, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = f35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f35 f35Var = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                if (f35Var != null) {
                    f35Var.dismiss();
                    c3bVar.P0 = true;
                }
                c3bVar.dismiss();
                break;
            default:
                if (f35Var != null) {
                    f35Var.dismiss();
                    c3bVar.P0 = true;
                }
                c3bVar.dismiss();
                break;
        }
    }
}
