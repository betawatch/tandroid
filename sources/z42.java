// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z42 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ z42(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                k52 k52Var = chatAttachAlertPhotoLayout.h0;
                imageView.setImageResource((k52Var == null || !k52Var.isFrontface()) ? R.drawable.camera_revert2 : R.drawable.camera_revert1);
                ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f).setDuration(100L).start();
                break;
            case 1:
                chatAttachAlertPhotoLayout.B0 = null;
                break;
            case 2:
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.s0 = false;
                k52 k52Var2 = chatAttachAlertPhotoLayout.h0;
                if (k52Var2 != null) {
                    k52Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.q0) {
                    chatAttachAlertPhotoLayout.d.g3.d1();
                }
                k52 k52Var3 = chatAttachAlertPhotoLayout.h0;
                if (k52Var3 != null) {
                    k52Var3.setSystemUiVisibility(1028);
                }
                a52 a52Var = chatAttachAlertPhotoLayout.T;
                if (a52Var != null) {
                    a52Var.invalidate();
                    break;
                }
                break;
            default:
                qcg qcgVar = chatAttachAlertPhotoLayout.A0;
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.K1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.s0 = false;
                a52 a52Var2 = chatAttachAlertPhotoLayout.T;
                if (a52Var2 != null) {
                    a52Var2.invalidate();
                }
                k52 k52Var4 = chatAttachAlertPhotoLayout.h0;
                if (k52Var4 != null) {
                    k52Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                chatAttachAlertPhotoLayout.q0 = false;
                ke keVar = chatAttachAlertPhotoLayout.y0;
                if (keVar != null) {
                    keVar.setVisibility(8);
                }
                if (qcgVar != null) {
                    qcgVar.setVisibility(8);
                    qcgVar.setTag(null);
                }
                a52 a52Var3 = chatAttachAlertPhotoLayout.N;
                if (a52Var3 != null) {
                    a52Var3.setVisibility(8);
                }
                k52 k52Var5 = chatAttachAlertPhotoLayout.h0;
                if (k52Var5 != null) {
                    k52Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.h0.setSystemUiVisibility(1024);
                    break;
                }
                break;
        }
    }
}
