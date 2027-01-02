// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y42 implements kia {
    public File a;
    public boolean b;
    public final /* synthetic */ ave c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public y42(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, ave aveVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = aveVar;
        this.d = frameLayout;
    }

    public final void a() {
        k52 k52Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (chatAttachAlertPhotoLayout.H0 || (k52Var = chatAttachAlertPhotoLayout.h0) == null || k52Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == lia.b) {
            chatAttachAlertPhotoLayout.K0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
            shutterButton.a(lia.a);
        } else {
            if (!chatAttachAlertPhotoLayout.M0) {
                dja.u(null, 2131749201, new d41(chatAttachAlertPhotoLayout.h0, this.c), null);
                return;
            }
            e eVar = f12Var.n1;
            File r0 = pm.r0(null, (eVar instanceof ku1) && ((ku1) eVar).B());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.h0.getCameraSession().setFlipFront((f12Var.n1 instanceof ku1) || f12Var.c2 == 2);
            chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new w42(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
        }
    }
}
