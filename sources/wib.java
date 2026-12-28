// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wib implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xib b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ wib(xib xibVar, Runnable runnable, boolean z) {
        this.b = xibVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        xib xibVar = this.b;
        switch (b) {
            case 0:
                xibVar.g(runnable, z);
                break;
            default:
                runnable.run();
                xjb xjbVar = xibVar.a;
                um5 um5Var = xjbVar.X0;
                um5Var.a.t(ki6.M0(z ? 2131744110 : 2131744111, null), false, true);
                um5Var.invalidate();
                xjbVar.f(true, true);
                xjbVar.d0(true);
                xjbVar.M0.a(false, true);
                xjbVar.N0.b(true, true);
                xjbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ wib(xib xibVar, boolean z, Runnable runnable) {
        this.b = xibVar;
        this.d = z;
        this.c = runnable;
    }
}
