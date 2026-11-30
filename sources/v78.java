// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cfb b;

    public /* synthetic */ v78(cfb cfbVar, byte b) {
        this.a = b;
        this.b = cfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        cfb cfbVar = this.b;
        switch (b) {
            case 0:
                cfbVar.U();
                break;
            case 1:
                cfbVar.d0 = true;
                cfbVar.k(true);
                break;
            case 2:
                if (cfbVar.G != null) {
                    reb rebVar = cfbVar.w;
                    if (rebVar != null) {
                        rj5.c = true;
                        rebVar.setLayerType(2, null);
                    }
                    cfbVar.G.addListener(new leb(cfbVar, b2));
                    cfbVar.G.setDuration(320L);
                    cfbVar.G.setInterpolator(t43.h);
                    cfbVar.G.start();
                    break;
                }
                break;
            case 3:
                cfbVar.w0 = null;
                cfbVar.U();
                break;
            case 4:
                cfbVar.P(true);
                break;
            case 5:
                cfbVar.W();
                zeb zebVar = cfbVar.t0;
                ImageReceiver imageReceiver = zebVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = zebVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                cfbVar.i();
                break;
        }
    }
}
