// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z62 implements wsa {
    public File a;
    public boolean b;
    public final /* synthetic */ iwb c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public z62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, iwb iwbVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = iwbVar;
        this.d = frameLayout;
    }

    public final void a() {
        l72 l72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
        if (chatAttachAlertPhotoLayout.E0 || (l72Var = chatAttachAlertPhotoLayout.e0) == null || l72Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == xsa.b) {
            chatAttachAlertPhotoLayout.E0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.e0.getCameraSession(), false);
            shutterButton.a(xsa.a);
        } else {
            if (!chatAttachAlertPhotoLayout.J0) {
                kwb.x(null, 2131749297, new m41(chatAttachAlertPhotoLayout.e0, this.c), null);
                return;
            }
            e eVar = f32Var.k1;
            File r0 = bm.r0(null, (eVar instanceof kw1) && ((kw1) eVar).z());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.e0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.e0.getCameraSession().setFlipFront((f32Var.k1 instanceof kw1) || f32Var.Z1 == 2);
            chatAttachAlertPhotoLayout.E0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.e0.getCameraSessionObject(), new x62(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.e0.startTakePictureAnimation(true);
        }
    }
}
