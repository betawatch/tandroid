// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class zib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bjb b;

    public /* synthetic */ zib(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bkb bkbVar = bjbVar.a;
                rd1 rd1Var = bkbVar.D0;
                if (rd1Var != null) {
                    rd1Var.g(false);
                }
                if (bkbVar.R1 && bkbVar.S1 && bkbVar.C0 != null) {
                    bkbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(bkbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                bjbVar.a.J(1, true);
                break;
            case 2:
                bjbVar.a.J(1, true);
                break;
            default:
                bjbVar.a.J(1, true);
                break;
        }
    }
}
