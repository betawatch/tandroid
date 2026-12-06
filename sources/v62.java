// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v62 implements asa {
    public File a;
    public boolean b;
    public final /* synthetic */ nvb c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public v62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, nvb nvbVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = nvbVar;
        this.d = frameLayout;
    }

    public final void a() {
        h72 h72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
        if (chatAttachAlertPhotoLayout.E0 || (h72Var = chatAttachAlertPhotoLayout.e0) == null || h72Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == bsa.b) {
            chatAttachAlertPhotoLayout.E0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.e0.getCameraSession(), false);
            shutterButton.a(bsa.a);
        } else {
            if (!chatAttachAlertPhotoLayout.J0) {
                pvb.x(null, 2131749306, new h41(chatAttachAlertPhotoLayout.e0, this.c), null);
                return;
            }
            e eVar = b32Var.k1;
            File r0 = ul.r0(null, (eVar instanceof gw1) && ((gw1) eVar).z());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.e0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.e0.getCameraSession().setFlipFront((b32Var.k1 instanceof gw1) || b32Var.Z1 == 2);
            chatAttachAlertPhotoLayout.E0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.e0.getCameraSessionObject(), new t62(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.e0.startTakePictureAnimation(true);
        }
    }
}
