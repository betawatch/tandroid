// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xkb b;

    public /* synthetic */ vkb(xkb xkbVar, byte b) {
        this.a = b;
        this.b = xkbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xkb xkbVar = this.b;
        switch (b) {
            case 0:
                xlb xlbVar = xkbVar.a;
                ud1 ud1Var = xlbVar.D0;
                if (ud1Var != null) {
                    ud1Var.h(false);
                }
                if (xlbVar.R1 && xlbVar.S1 && xlbVar.C0 != null) {
                    xlbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(xlbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                xkbVar.a.J(1, true);
                break;
            case 2:
                xkbVar.a.J(1, true);
                break;
            default:
                xkbVar.a.J(1, true);
                break;
        }
    }
}
