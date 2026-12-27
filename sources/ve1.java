// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ve1 extends d6a {
    public final /* synthetic */ xe1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve1(xe1 xe1Var, Context context) {
        super(context);
        this.J = xe1Var;
    }

    @Override // d6a
    public final void c() {
        an.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        xe1 xe1Var = this.J;
        if (xe1Var.R1) {
            xe1Var.z(true, false);
        }
    }
}
