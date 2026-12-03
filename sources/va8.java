// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class va8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gib b;

    public /* synthetic */ va8(gib gibVar, byte b) {
        this.a = b;
        this.b = gibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        gib gibVar = this.b;
        switch (b) {
            case 0:
                gibVar.U();
                break;
            case 1:
                gibVar.d0 = true;
                gibVar.k(true);
                break;
            case 2:
                if (gibVar.G != null) {
                    vhb vhbVar = gibVar.w;
                    if (vhbVar != null) {
                        mm5.c = true;
                        vhbVar.setLayerType(2, null);
                    }
                    gibVar.G.addListener(new phb(gibVar, b2));
                    gibVar.G.setDuration(320L);
                    gibVar.G.setInterpolator(j63.h);
                    gibVar.G.start();
                    break;
                }
                break;
            case 3:
                gibVar.w0 = null;
                gibVar.U();
                break;
            case 4:
                gibVar.P(true);
                break;
            case 5:
                gibVar.W();
                dib dibVar = gibVar.t0;
                ImageReceiver imageReceiver = dibVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = dibVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                gibVar.h();
                break;
        }
    }
}
