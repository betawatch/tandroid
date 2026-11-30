// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfb b;

    public /* synthetic */ xb1(gfb gfbVar, byte b) {
        this.a = b;
        this.b = gfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gfb gfbVar = this.b;
        switch (b) {
            case 0:
                gfbVar.n();
                break;
            case 1:
                gfbVar.K0 = false;
                gfbVar.L0 = TLObject.FLAG_31;
                gfbVar.invalidate();
                gfbVar.S0.setVisibility(0);
                gfbVar.T0.setVisibility(0);
                break;
            default:
                qfb qfbVar = gfbVar.S1;
                ffb ffbVar = qfbVar.Y0;
                if (ffbVar != null) {
                    ffbVar.P = false;
                    ffbVar.b();
                    ffb ffbVar2 = qfbVar.Y0;
                    ffbVar2.m(0L);
                    hwb hwbVar = ffbVar2.G;
                    if (hwbVar != null) {
                        hwbVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
