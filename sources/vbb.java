// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ icb b;

    public /* synthetic */ vbb(icb icbVar, byte b) {
        this.a = b;
        this.b = icbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                icbVar.j1.f();
                break;
            case 1:
                icbVar.j1.f();
                break;
            case 2:
                icbVar.dismiss();
                yw6.d0(icbVar.a).i2(icbVar.getContext(), icbVar.I1, 1, icbVar.B1, false, false);
                break;
            case 3:
                qh7.s1(icbVar.a).I3("stickers", icbVar.B1, 1, null);
                break;
            default:
                icbVar.dismiss();
                yw6.d0(icbVar.a).i2(icbVar.getContext(), icbVar.I1, 1, icbVar.B1, false, false);
                break;
        }
    }
}
