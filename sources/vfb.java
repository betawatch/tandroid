// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class vfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfb b;

    public /* synthetic */ vfb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                xfbVar.b();
                break;
            case 1:
                xfbVar.a();
                break;
            default:
                u51 u51Var = xfbVar.d;
                zfb zfbVar = xfbVar.q;
                vfb vfbVar = xfbVar.p;
                qh7 qh7Var = xfbVar.b;
                if (!xfbVar.l) {
                    xfbVar.l = true;
                    qh7Var.f((int) xfbVar.k, xfbVar.c(), true);
                    long j = zfbVar.g;
                    int i = zfbVar.a;
                    zfbVar.g = j + xfbVar.k;
                    v28.f(i).k(v28.E3, new Object[0]);
                    xfbVar.k = 0L;
                    v28.f(i).k(v28.q1, Long.valueOf(qh7.E0(qh7Var.k)), Integer.valueOf(qh7Var.i1()), qh7Var.k.reactions);
                }
                if (!xfbVar.m) {
                    xfbVar.m = true;
                    xfbVar.f.b = 5000L;
                    cn.r(vfbVar);
                    cn.h3(vfbVar, 5000L);
                    u51Var.k(true);
                    u51Var.w = vfbVar;
                }
                xfbVar.e.b.setText(xfbVar.d());
                break;
        }
    }
}
