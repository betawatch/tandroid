// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w62 implements eua {
    public File a;
    public boolean b;
    public final /* synthetic */ cyb c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public w62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, cyb cybVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = cybVar;
        this.d = frameLayout;
    }

    public final void a() {
        i72 i72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
        if (chatAttachAlertPhotoLayout.E0 || (i72Var = chatAttachAlertPhotoLayout.e0) == null || i72Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == fua.b) {
            chatAttachAlertPhotoLayout.L0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.e0.getCameraSession(), false);
            shutterButton.a(fua.a);
        } else {
            if (!chatAttachAlertPhotoLayout.J0) {
                n4c.x(null, 2131749280, new m41(chatAttachAlertPhotoLayout.e0, this.c), null);
                return;
            }
            e eVar = b32Var.k1;
            File r0 = bm.r0(null, (eVar instanceof gw1) && ((gw1) eVar).z());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.e0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.e0.getCameraSession().setFlipFront((b32Var.k1 instanceof gw1) || b32Var.Z1 == 2);
            chatAttachAlertPhotoLayout.E0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.e0.getCameraSessionObject(), new u62(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.e0.startTakePictureAnimation(true);
        }
    }
}
