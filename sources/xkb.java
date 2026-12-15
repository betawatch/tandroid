// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zkb b;

    public /* synthetic */ xkb(zkb zkbVar, byte b) {
        this.a = b;
        this.b = zkbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zkb zkbVar = this.b;
        switch (b) {
            case 0:
                zlb zlbVar = zkbVar.a;
                ud1 ud1Var = zlbVar.D0;
                if (ud1Var != null) {
                    ud1Var.h(false);
                }
                if (zlbVar.R1 && zlbVar.S1 && zlbVar.C0 != null) {
                    zlbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(zlbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                zkbVar.a.J(1, true);
                break;
            case 2:
                zkbVar.a.J(1, true);
                break;
            default:
                zkbVar.a.J(1, true);
                break;
        }
    }
}
