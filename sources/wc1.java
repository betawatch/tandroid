// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ieb b;

    public /* synthetic */ wc1(ieb iebVar, byte b) {
        this.a = b;
        this.b = iebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ieb iebVar = this.b;
        switch (b) {
            case 0:
                iebVar.n();
                break;
            case 1:
                iebVar.K0 = false;
                iebVar.L0 = TLObject.FLAG_31;
                iebVar.invalidate();
                iebVar.S0.setVisibility(0);
                iebVar.T0.setVisibility(0);
                break;
            default:
                seb sebVar = iebVar.S1;
                heb hebVar = sebVar.Y0;
                if (hebVar != null) {
                    hebVar.P = false;
                    hebVar.b();
                    heb hebVar2 = sebVar.Y0;
                    hebVar2.m(0L);
                    mvb mvbVar = hebVar2.G;
                    if (mvbVar != null) {
                        mvbVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
