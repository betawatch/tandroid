// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rib b;

    public /* synthetic */ vc1(rib ribVar, byte b) {
        this.a = b;
        this.b = ribVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rib ribVar = this.b;
        switch (b) {
            case 0:
                ribVar.n();
                break;
            case 1:
                ribVar.K0 = false;
                ribVar.L0 = TLObject.FLAG_31;
                ribVar.invalidate();
                ribVar.S0.setVisibility(0);
                ribVar.T0.setVisibility(0);
                break;
            default:
                bjb bjbVar = ribVar.S1;
                qib qibVar = bjbVar.Y0;
                if (qibVar != null) {
                    qibVar.P = false;
                    qibVar.b();
                    qib qibVar2 = bjbVar.Y0;
                    qibVar2.m(0L);
                    xzb xzbVar = qibVar2.G;
                    if (xzbVar != null) {
                        xzbVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
