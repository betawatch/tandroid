// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class xc1 extends fv9 {
    public final /* synthetic */ zc1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc1(zc1 zc1Var, Context context) {
        super(context);
        this.G = zc1Var;
    }

    @Override // fv9
    public final void c() {
        pl.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        zc1 zc1Var = this.G;
        if (zc1Var.O1) {
            zc1Var.z(true, false);
        }
    }
}
