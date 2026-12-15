// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wkb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xkb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ wkb(xkb xkbVar, Runnable runnable, boolean z) {
        this.b = xkbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        xkb xkbVar = this.b;
        switch (b) {
            case 0:
                xkbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                xlb xlbVar = xkbVar.a;
                rm5 rm5Var = xlbVar.U0;
                rm5Var.a.t(ii6.M0(z ? 2131744217 : 2131744218, null), false, true);
                rm5Var.invalidate();
                xlbVar.f(true, true);
                xlbVar.d0(true);
                xlbVar.J0.a(false, true);
                xlbVar.K0.b(true, true);
                xlbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ wkb(xkb xkbVar, boolean z, Runnable runnable) {
        this.b = xkbVar;
        this.d = z;
        this.c = runnable;
    }
}
