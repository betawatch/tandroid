// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wa8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hib b;

    public /* synthetic */ wa8(hib hibVar, byte b) {
        this.a = b;
        this.b = hibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        hib hibVar = this.b;
        switch (b) {
            case 0:
                hibVar.U();
                break;
            case 1:
                hibVar.d0 = true;
                hibVar.k(true);
                break;
            case 2:
                if (hibVar.G != null) {
                    whb whbVar = hibVar.w;
                    if (whbVar != null) {
                        om5.c = true;
                        whbVar.setLayerType(2, null);
                    }
                    hibVar.G.addListener(new qhb(hibVar, b2));
                    hibVar.G.setDuration(320L);
                    hibVar.G.setInterpolator(k63.h);
                    hibVar.G.start();
                    break;
                }
                break;
            case 3:
                hibVar.w0 = null;
                hibVar.U();
                break;
            case 4:
                hibVar.P(true);
                break;
            case 5:
                hibVar.W();
                eib eibVar = hibVar.t0;
                ImageReceiver imageReceiver = eibVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = eibVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                hibVar.h();
                break;
        }
    }
}
