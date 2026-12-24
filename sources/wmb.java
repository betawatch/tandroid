// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wmb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xmb b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ wmb(xmb xmbVar, Runnable runnable, boolean z) {
        this.b = xmbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        xmb xmbVar = this.b;
        switch (b) {
            case 0:
                xmbVar.g(runnable, z);
                break;
            default:
                runnable.run();
                xnb xnbVar = xmbVar.a;
                en5 en5Var = xnbVar.U0;
                en5Var.a.t(wi6.M0(z ? 2131744138 : 2131744139, null), false, true);
                en5Var.invalidate();
                xnbVar.f(true, true);
                xnbVar.d0(true);
                xnbVar.J0.a(false, true);
                xnbVar.K0.b(true, true);
                xnbVar.i0(true, true);
                break;
        }
    }

    public /* synthetic */ wmb(xmb xmbVar, boolean z, Runnable runnable) {
        this.b = xmbVar;
        this.d = z;
        this.c = runnable;
    }
}
