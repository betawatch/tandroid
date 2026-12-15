// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wbd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xbd b;

    public /* synthetic */ wbd(xbd xbdVar, byte b) {
        this.a = b;
        this.b = xbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xbd xbdVar = this.b;
        switch (b) {
            case 0:
                z zVar = xbdVar.e;
                if (zVar != null) {
                    zVar.f(xbdVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = xbdVar.e;
                if (zVar2 != null) {
                    zVar2.f(xbdVar.w);
                    break;
                }
                break;
        }
    }
}
