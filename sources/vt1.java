// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.RectF;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class vt1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc2 b;
    public final /* synthetic */ xt1 c;

    public /* synthetic */ vt1(xt1 xt1Var, yc2 yc2Var, byte b) {
        this.a = b;
        this.c = xt1Var;
        this.b = yc2Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        yc2 yc2Var = this.b;
        xt1 xt1Var = this.c;
        switch (b) {
            case 0:
                MediaController.z().r0(false);
                yc2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = yc2Var.getPhotoImage();
                float f = photoImage.N0;
                ov1 ov1Var = xt1Var.R;
                RectF cameraRect = ov1Var.q3.getCameraRect();
                float width = f / cameraRect.width();
                yc2Var.getTransitionParams().y0 = true;
                yc2Var.setAlpha(0.0f);
                yc2Var.setTimeAlpha(0.0f);
                int[] iArr = {(int) ((photoImage.L0 - yc2Var.getAnimationOffsetX()) + r12), (int) (((photoImage.M0 + yc2Var.getPaddingTop()) - yc2Var.getTranslationY()) + r12)};
                yc2Var.getLocationOnScreen(iArr);
                float f2 = iArr[0];
                float f3 = iArr[1];
                zt5 cameraContainer = ov1Var.q3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - r12[0]);
                cameraContainer.setPivotY(cameraRect.top - r12[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<zt5, Float>) View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<zt5, Float>) View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, (Property<zt5, Float>) View.TRANSLATION_Y, iArr[1] - cameraRect.top);
                View buttonsLayout = ov1Var.q3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(ov1Var.q3.getPaint(), rn.b, 0), ObjectAnimator.ofFloat(ov1Var.q3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                animatorSet.setInterpolator(q53.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, (Property<zt5, Float>) View.TRANSLATION_X, iArr[0] - cameraRect.left);
                ofFloat4.setInterpolator(q53.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = ov1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5(this, cameraContainer, (byte) 8));
                animatorSet2.start();
                break;
            default:
                ov1 ov1Var2 = xt1Var.R;
                yc2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                v77 v77Var = yc2Var.getMessageObject().N1;
                if (v77Var != null) {
                    ov1Var2.F6.add(yc2Var);
                    ImageReceiver photoImage2 = yc2Var.getPhotoImage();
                    float f4 = v77Var.h ? 1.0f : v77Var.c / photoImage2.N0;
                    int[] iArr2 = new int[2];
                    yc2Var.getTransitionParams().y0 = true;
                    yc2Var.getLocationInWindow(iArr2);
                    iArr2[1] = (int) (iArr2[1] - yc2Var.getTranslationY());
                    if (ov1Var2.a0.a1()) {
                        iArr2[1] = gl.M(48.0f) + iArr2[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    pm pmVar = new pm("p1", (byte) 8);
                    wt1 wt1Var = new wt1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(v77Var, pmVar, f4, 1.0f), ObjectAnimator.ofFloat(v77Var, new wt1(this, (byte) 1), 0.0f, 1.0f));
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(v77Var, wt1Var, v77Var.a, iArr2[0] + (v77Var.h ? 0.0f : photoImage2.r())), animatorSet4);
                    animatorSet3.setInterpolator(q53.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new n81((Object) this, (byte) 10));
                    animatorSet3.start();
                    wt1 wt1Var2 = new wt1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(v77Var, wt1Var2, 0.0f, 1.0f));
                    animatorSet5.setDuration(100L);
                    animatorSet5.setStartDelay(150L);
                    animatorSet5.setInterpolator(new DecelerateInterpolator());
                    animatorSet5.start();
                    break;
                }
                break;
        }
        return true;
    }
}
