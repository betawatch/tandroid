// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ykb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ zkb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ykb(zkb zkbVar, Runnable runnable, boolean z) {
        this.b = zkbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        zkb zkbVar = this.b;
        switch (b) {
            case 0:
                zkbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                zlb zlbVar = zkbVar.a;
                tm5 tm5Var = zlbVar.U0;
                tm5Var.a.t(ki6.M0(z ? 2131744217 : 2131744218, null), false, true);
                tm5Var.invalidate();
                zlbVar.f(true, true);
                zlbVar.d0(true);
                zlbVar.J0.a(false, true);
                zlbVar.K0.b(true, true);
                zlbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ ykb(zkb zkbVar, boolean z, Runnable runnable) {
        this.b = zkbVar;
        this.d = z;
        this.c = runnable;
    }
}
