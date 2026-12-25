// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ze1 extends l5a {
    public final /* synthetic */ bf1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze1(bf1 bf1Var, Context context) {
        super(context);
        this.J = bf1Var;
    }

    @Override // l5a
    public final void c() {
        cn.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        bf1 bf1Var = this.J;
        if (bf1Var.R1) {
            bf1Var.z(true, false);
        }
    }
}
