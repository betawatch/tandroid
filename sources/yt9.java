// default package

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        pl.r(au9Var.h);
        if (au9Var.y) {
            return;
        }
        if (j <= 1000) {
            au9Var.a(false);
            return;
        }
        au9Var.a.destroy(true, null);
        op0 op0Var = au9Var.n;
        if (op0Var != null) {
            op0Var.a(au9Var.b, str, Long.valueOf(j));
        }
    }
}
