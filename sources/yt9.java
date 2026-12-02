// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yt9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final /* synthetic */ au9 a;

    public /* synthetic */ yt9(au9 au9Var) {
        this.a = au9Var;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        au9 au9Var = this.a;
        zt9 zt9Var = au9Var.a;
        if (au9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(zt9Var.getCameraSessionObject(), au9Var.b, false, new yt9(au9Var), new xt9(au9Var, (byte) 1), zt9Var, true);
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        au9 au9Var = this.a;
        au9Var.d = currentTimeMillis;
        ol.r(au9Var.h);
        if (au9Var.y) {
            return;
        }
        if (j <= 1000) {
            au9Var.a(false);
            return;
        }
        au9Var.a.destroy(true, null);
        np0 np0Var = au9Var.n;
        if (np0Var != null) {
            np0Var.a(au9Var.b, str, Long.valueOf(j));
        }
    }
}
