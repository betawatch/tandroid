// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class zc1 extends ir9 {
    public final /* synthetic */ bd1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc1(bd1 bd1Var, Context context) {
        super(context);
        this.G = bd1Var;
    }

    @Override // ir9
    public final void c() {
        hm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        bd1 bd1Var = this.G;
        if (bd1Var.O1) {
            bd1Var.z(true, false);
        }
    }
}
