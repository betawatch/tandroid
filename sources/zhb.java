// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zhb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bib b;

    public /* synthetic */ zhb(bib bibVar, byte b) {
        this.a = b;
        this.b = bibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bib bibVar = this.b;
        switch (b) {
            case 0:
                bjb bjbVar = bibVar.a;
                hd1 hd1Var = bjbVar.D0;
                if (hd1Var != null) {
                    hd1Var.g(false);
                }
                if (bjbVar.R1 && bjbVar.S1 && bjbVar.C0 != null) {
                    bjbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(bjbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                bibVar.a.J(1, true);
                break;
            case 2:
                bibVar.a.J(1, true);
                break;
            default:
                bibVar.a.J(1, true);
                break;
        }
    }
}
