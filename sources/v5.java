// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                AnimatorSet animatorSet = aVar.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    aVar.Q = null;
                    break;
                }
                break;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                if (animator.equals(actionBarLayout.r0)) {
                    actionBarLayout.i0.clear();
                    actionBarLayout.c0.clear();
                    actionBarLayout.d0.clear();
                    actionBarLayout.k0.clear();
                    actionBarLayout.p0 = 0;
                    actionBarLayout.q0 = null;
                    actionBarLayout.l0 = null;
                    eyb.em = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    yv1 yv1Var = ((fr5) this.b).j;
                    if (yv1Var != null) {
                        yv1Var.run();
                        break;
                    }
                }
                break;
            case 11:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (animator.equals(chatActivityEnterView.g3)) {
                    chatActivityEnterView.g3 = null;
                    break;
                }
                break;
            case 22:
                p54 p54Var = (p54) obj;
                if (animator.equals(p54Var.N0)) {
                    p54Var.N0 = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        boolean[] zArr;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj2;
                AnimatorSet animatorSet = aVar.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    aVar.Q = null;
                    wva wvaVar = aVar.n[0];
                    if (wvaVar != null) {
                        wvaVar.setVisibility(4);
                    }
                    if (aVar.r != null && !TextUtils.isEmpty(aVar.B0)) {
                        aVar.r.setVisibility(4);
                    }
                    s6 s6Var = aVar.F;
                    if (s6Var != null) {
                        s6Var.setVisibility(4);
                    }
                    if (aVar.R != null) {
                        while (true) {
                            View[] viewArr = aVar.R;
                            if (i >= viewArr.length) {
                                break;
                            } else {
                                View view = viewArr[i];
                                if (view != null && ((zArr = (boolean[]) obj) == null || i >= zArr.length || zArr[i])) {
                                    view.setVisibility(4);
                                }
                                i++;
                            }
                        }
                    }
                }
                break;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj2;
                actionBarLayout.s0.e();
                if (animator.equals(actionBarLayout.r0)) {
                    actionBarLayout.i0.clear();
                    actionBarLayout.c0.clear();
                    actionBarLayout.d0.clear();
                    actionBarLayout.k0.clear();
                    actionBarLayout.p0 = 0;
                    actionBarLayout.q0 = null;
                    actionBarLayout.l0 = null;
                    eyb.em = null;
                    actionBarLayout.j0 = null;
                    actionBarLayout.h0 = null;
                    actionBarLayout.r0 = null;
                    yv1 yv1Var = ((fr5) obj).j;
                    if (yv1Var != null) {
                        yv1Var.run();
                        break;
                    }
                }
                break;
            case 2:
                ((ActionBarLayout) obj2).n = false;
                ((e) obj).onPreviewOpenAnimationEnd();
                break;
            case 3:
                ce ceVar = (ce) obj2;
                if (ceVar.a == ((AnimatorSet) obj)) {
                    ceVar.a = null;
                    ceVar.c = true;
                    ceVar.g();
                    break;
                }
                break;
            case 4:
                ArrayList arrayList = ((xg0) obj2).b;
                arrayList.clear();
                arrayList.add((dm1) obj);
                break;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((xg0) obj2).c;
                arrayList2.clear();
                arrayList2.add((yl1) obj);
                break;
            case 6:
                ((ct0) obj2).run();
                break;
            case 7:
                ((t21) obj2).run();
                break;
            case 8:
                lm1 lm1Var = (lm1) obj;
                gw1 gw1Var = (gw1) obj2;
                gw1Var.ca = 0.0f;
                if (animator == gw1Var.dc) {
                    ViewGroup viewGroup = (ViewGroup) lm1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(lm1Var);
                    }
                    gw1Var.o3 = null;
                    gw1Var.dc = null;
                    break;
                }
                break;
            case 9:
                yd2 yd2Var = ((nu1) obj2).b;
                yd2Var.setAlpha(1.0f);
                yd2Var.getTransitionParams().y0 = false;
                pn pnVar = new pn("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((jx5) obj, (Property<jx5, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(yd2Var, pnVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new o91((Object) this, (byte) 9));
                animatorSet2.start();
                break;
            case 10:
                ((ChatActivityEnterView) obj2).q4 = null;
                ((vw1) obj).run();
                break;
            case 11:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                ImageView imageView = chatActivityEnterView.Q0;
                if (animator.equals(chatActivityEnterView.g3)) {
                    if (((String) obj) != null) {
                        imageView.setVisibility(0);
                        chatActivityEnterView.getSendButtonInternal().setVisibility(8);
                    } else {
                        chatActivityEnterView.getSendButtonInternal().setVisibility(0);
                        imageView.setVisibility(8);
                    }
                    chatActivityEnterView.a1.setVisibility(8);
                    dy1 dy1Var = chatActivityEnterView.T0;
                    if (dy1Var != null) {
                        dy1Var.setVisibility(8);
                    }
                    chatActivityEnterView.setSlowModeButtonVisible(false);
                    chatActivityEnterView.g3 = null;
                    chatActivityEnterView.k3 = (byte) 0;
                    break;
                }
                break;
            case 12:
                ChatActivityEnterView chatActivityEnterView2 = ((oz1) obj2).d;
                dha dhaVar = chatActivityEnterView2.q0;
                if (dhaVar != null && dhaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView2.q0.setTag(null);
                    break;
                }
                break;
            case 13:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                chatActivityEnterView3.W0 = null;
                chatActivityEnterView3.z4.e();
                ((nx1) obj).run();
                break;
            case 14:
                ((ox1) obj).run();
                ((ChatActivityEnterView) obj2).z4.e();
                break;
            case 15:
                p22 p22Var = (p22) obj;
                b32 b32Var = (b32) obj2;
                if (b32Var.U3 == animator) {
                    b32Var.U3 = null;
                    b32Var.f3.t = 0.0f;
                    p22Var.setTranslationY(0.0f);
                    p22Var.v();
                    break;
                }
                break;
            case 16:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) ((ckd) obj2).a;
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (chatAttachAlertPhotoLayout.D0()) {
                    ((lf9) obj).setIsVisible(false);
                    break;
                }
                break;
            case 17:
                hf2 hf2Var = (hf2) obj2;
                hf2Var.M = 0.0f;
                hf2Var.L = 1.0f;
                ((es1) obj).invalidate();
                hf2Var.U.invalidate();
                hp1 hp1Var = hf2Var.Z;
                if (hp1Var != null) {
                    hp1Var.run();
                    hf2Var.Z = null;
                    break;
                }
                break;
            case 18:
                CropAreaView cropAreaView = (CropAreaView) obj2;
                cropAreaView.setActualRect((RectF) obj);
                cropAreaView.l0 = null;
                break;
            case 19:
                super.onAnimationEnd(animator);
                ((kj3) obj2).c0.k0 = null;
                bm.E2((wva) obj);
                break;
            case 20:
                yb3 yb3Var = (yb3) obj;
                if (yb3Var.getParent() != null) {
                    ((ViewGroup) yb3Var.getParent()).removeView(yb3Var);
                }
                ((om3) obj2).X3 = null;
                break;
            case 21:
                ky3 ky3Var = ((hy3) obj2).a;
                if (ky3Var.k1.getVisibility() == 0) {
                    ky3Var.k1.setAlpha(1.0f);
                    ky3Var.k1.setVisibility(4);
                }
                ((f9d) obj).run();
                break;
            case 22:
                eg9 eg9Var = (eg9) obj;
                p54 p54Var = (p54) obj2;
                if (animator.equals(p54Var.N0)) {
                    eg9Var.setTranslationY(0.0f);
                    if (eg9Var == p54Var.E0) {
                        eg9Var.setPadding(0, 0, 0, p54Var.q2);
                    } else if (eg9Var == p54Var.Q) {
                        eg9Var.setPadding(bm.M(5.0f), 0, bm.M(5.0f), p54Var.q2);
                    } else if (eg9Var == p54Var.i0) {
                        eg9Var.setPadding(0, p54Var.c1, 0, p54Var.q2);
                    }
                    p54Var.N0 = null;
                    break;
                }
                break;
            case 23:
                ((up4) obj2).f((hl8) obj);
                break;
            case 24:
                su4 su4Var = (su4) obj2;
                su4Var.removeView((jj5) obj);
                su4Var.e.clear();
                su4Var.a = null;
                su4Var.b = false;
                break;
            case 25:
                su4 su4Var2 = (su4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    su4Var2.removeView((View) arrayList3.get(i2));
                }
                su4Var2.e.clear();
                su4Var2.a = null;
                su4Var2.b = false;
                break;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((by4) ((ln0) obj2).c).h.setVisibility(8);
                break;
            case 27:
                jy4 jy4Var = (jy4) obj2;
                jy4Var.i1 = null;
                jy4Var.k1 = null;
                gy4 gy4Var = (gy4) obj;
                if (gy4Var != null) {
                    gy4Var.run();
                    break;
                }
                break;
            case 28:
                sy5 sy5Var = (sy5) obj2;
                sy5Var.removeView((jj5) obj);
                sy5Var.d = null;
                sy5Var.a = null;
                sy5Var.b = false;
                break;
            default:
                wz5 wz5Var = (wz5) obj2;
                wz5Var.removeView((jj5) obj);
                wz5Var.c = null;
                wz5Var.e.T1 = null;
                wz5Var.a = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a) this.c).G.setVisibility(0);
                break;
            case 6:
                ((s21) obj).run();
                break;
            case 7:
                ((s21) obj).run();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ v5(Runnable runnable, Runnable runnable2, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = runnable2;
    }
}
