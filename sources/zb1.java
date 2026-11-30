// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class zb1 extends ar9 {
    public final /* synthetic */ bc1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb1(bc1 bc1Var, Context context) {
        super(context);
        this.G = bc1Var;
    }

    @Override // ar9
    public final void c() {
        gl.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        bc1 bc1Var = this.G;
        if (bc1Var.O1) {
            bc1Var.z(true, false);
        }
    }
}
