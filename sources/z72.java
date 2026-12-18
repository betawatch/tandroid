// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z72 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ z72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                l82 l82Var = chatAttachAlertPhotoLayout.h0;
                imageView.setImageResource((l82Var == null || !l82Var.isFrontface()) ? R.drawable.camera_revert2 : R.drawable.camera_revert1);
                ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f).setDuration(100L).start();
                break;
            case 1:
                chatAttachAlertPhotoLayout.B0 = null;
                break;
            case 2:
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.s0 = false;
                l82 l82Var2 = chatAttachAlertPhotoLayout.h0;
                if (l82Var2 != null) {
                    l82Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.q0) {
                    chatAttachAlertPhotoLayout.d.g3.s0();
                }
                l82 l82Var3 = chatAttachAlertPhotoLayout.h0;
                if (l82Var3 != null) {
                    l82Var3.setSystemUiVisibility(1028);
                }
                a82 a82Var = chatAttachAlertPhotoLayout.T;
                if (a82Var != null) {
                    a82Var.invalidate();
                    break;
                }
                break;
            default:
                fpd fpdVar = chatAttachAlertPhotoLayout.A0;
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.K1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.s0 = false;
                a82 a82Var2 = chatAttachAlertPhotoLayout.T;
                if (a82Var2 != null) {
                    a82Var2.invalidate();
                }
                l82 l82Var4 = chatAttachAlertPhotoLayout.h0;
                if (l82Var4 != null) {
                    l82Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                chatAttachAlertPhotoLayout.q0 = false;
                ld ldVar = chatAttachAlertPhotoLayout.y0;
                if (ldVar != null) {
                    ldVar.setVisibility(8);
                }
                if (fpdVar != null) {
                    fpdVar.setVisibility(8);
                    fpdVar.setTag(null);
                }
                a82 a82Var3 = chatAttachAlertPhotoLayout.N;
                if (a82Var3 != null) {
                    a82Var3.setVisibility(8);
                }
                l82 l82Var5 = chatAttachAlertPhotoLayout.h0;
                if (l82Var5 != null) {
                    l82Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.h0.setSystemUiVisibility(1024);
                    break;
                }
                break;
        }
    }
}
