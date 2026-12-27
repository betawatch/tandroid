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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                AnimatorSet animatorSet = aVar.T;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    aVar.T = null;
                    break;
                }
                break;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                if (animator.equals(actionBarLayout.u0)) {
                    actionBarLayout.l0.clear();
                    actionBarLayout.f0.clear();
                    actionBarLayout.g0.clear();
                    actionBarLayout.n0.clear();
                    actionBarLayout.s0 = 0;
                    actionBarLayout.t0 = null;
                    actionBarLayout.o0 = null;
                    fqd.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    ix1 ix1Var = ((vw5) this.b).j;
                    if (ix1Var != null) {
                        ix1Var.run();
                        break;
                    }
                }
                break;
            case 13:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.j3 = null;
                    break;
                }
                break;
            case 22:
                i94 i94Var = (i94) obj;
                if (animator.equals(i94Var.Q0)) {
                    i94Var.Q0 = null;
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
                AnimatorSet animatorSet = aVar.T;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    aVar.T = null;
                    j4b j4bVar = aVar.n[0];
                    if (j4bVar != null) {
                        j4bVar.setVisibility(4);
                    }
                    if (aVar.r != null && !TextUtils.isEmpty(aVar.E0)) {
                        aVar.r.setVisibility(4);
                    }
                    s6 s6Var = aVar.I;
                    if (s6Var != null) {
                        s6Var.setVisibility(4);
                    }
                    if (aVar.U != null) {
                        while (true) {
                            View[] viewArr = aVar.U;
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
                actionBarLayout.v0.e();
                if (animator.equals(actionBarLayout.u0)) {
                    actionBarLayout.l0.clear();
                    actionBarLayout.f0.clear();
                    actionBarLayout.g0.clear();
                    actionBarLayout.n0.clear();
                    actionBarLayout.s0 = 0;
                    actionBarLayout.t0 = null;
                    actionBarLayout.o0 = null;
                    fqd.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    ix1 ix1Var = ((vw5) obj).j;
                    if (ix1Var != null) {
                        ix1Var.run();
                        break;
                    }
                }
                break;
            case 2:
                ((ActionBarLayout) obj2).n = false;
                ((e) obj).onPreviewOpenAnimationEnd();
                break;
            case 3:
                cf cfVar = (cf) obj2;
                if (cfVar.a == ((AnimatorSet) obj)) {
                    cfVar.a = null;
                    cfVar.c = true;
                    cfVar.g();
                    break;
                }
                break;
            case 4:
                ArrayList arrayList = ((gi0) obj2).b;
                arrayList.clear();
                arrayList.add((qn1) obj);
                break;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((gi0) obj2).c;
                arrayList2.clear();
                arrayList2.add((ln1) obj);
                break;
            case 6:
                ((lu0) obj2).run();
                break;
            case 7:
                ((e41) obj2).run();
                break;
            case 8:
                yn1 yn1Var = (yn1) obj;
                qx1 qx1Var = (qx1) obj2;
                qx1Var.ja = 0.0f;
                if (animator == qx1Var.kc) {
                    ViewGroup viewGroup = (ViewGroup) yn1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(yn1Var);
                    }
                    qx1Var.s3 = null;
                    qx1Var.kc = null;
                    break;
                }
                break;
            case 9:
                vf2 vf2Var = ((wv1) obj2).b;
                vf2Var.setAlpha(1.0f);
                vf2Var.getTransitionParams().y0 = false;
                po poVar = new po("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((l36) obj, (Property<l36, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(vf2Var, poVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new k01(this, (byte) 11));
                animatorSet2.start();
                break;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                chatActivityEnterView.Z0 = null;
                chatActivityEnterView.C4.e();
                ((az1) obj).run();
                break;
            case 11:
                ((cz1) obj).run();
                ((ChatActivityEnterView) obj2).C4.e();
                break;
            case 12:
                ((ChatActivityEnterView) obj2).t4 = null;
                ((az1) obj).run();
                break;
            case 13:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                ImageView imageView = chatActivityEnterView2.T0;
                if (animator.equals(chatActivityEnterView2.j3)) {
                    if (((String) obj) != null) {
                        imageView.setVisibility(0);
                        chatActivityEnterView2.getSendButtonInternal().setVisibility(8);
                    } else {
                        chatActivityEnterView2.getSendButtonInternal().setVisibility(0);
                        imageView.setVisibility(8);
                    }
                    chatActivityEnterView2.d1.setVisibility(8);
                    pz1 pz1Var = chatActivityEnterView2.W0;
                    if (pz1Var != null) {
                        pz1Var.setVisibility(8);
                    }
                    chatActivityEnterView2.setSlowModeButtonVisible(false);
                    chatActivityEnterView2.j3 = null;
                    chatActivityEnterView2.n3 = (byte) 0;
                    break;
                }
                break;
            case 14:
                ChatActivityEnterView chatActivityEnterView3 = ((d12) obj2).d;
                jpa jpaVar = chatActivityEnterView3.t0;
                if (jpaVar != null && jpaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView3.t0.setTag(null);
                    break;
                }
                break;
            case 15:
                g42 g42Var = (g42) obj;
                s42 s42Var = (s42) obj2;
                if (s42Var.X3 == animator) {
                    s42Var.X3 = null;
                    s42Var.i3.t = 0.0f;
                    g42Var.setTranslationY(0.0f);
                    g42Var.u();
                    break;
                }
                break;
            case 16:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) ((h3a) obj2).b;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (chatAttachAlertPhotoLayout.C0()) {
                    ((wm9) obj).setIsVisible(false);
                    break;
                }
                break;
            case 17:
                dh2 dh2Var = (dh2) obj2;
                dh2Var.P = 0.0f;
                dh2Var.O = 1.0f;
                ((ot1) obj).invalidate();
                dh2Var.X.invalidate();
                sq1 sq1Var = dh2Var.c0;
                if (sq1Var != null) {
                    sq1Var.run();
                    dh2Var.c0 = null;
                    break;
                }
                break;
            case 18:
                CropAreaView cropAreaView = (CropAreaView) obj2;
                cropAreaView.setActualRect((RectF) obj);
                cropAreaView.o0 = null;
                break;
            case 19:
                super.onAnimationEnd(animator);
                ((vm3) obj2).f0.n0 = null;
                an.F2((j4b) obj);
                break;
            case 20:
                zd3 zd3Var = (zd3) obj;
                if (zd3Var.getParent() != null) {
                    ((ViewGroup) zd3Var.getParent()).removeView(zd3Var);
                }
                ((yp3) obj2).a4 = null;
                break;
            case 21:
                h24 h24Var = ((d24) obj2).a;
                if (h24Var.n1.getVisibility() == 0) {
                    h24Var.n1.setAlpha(1.0f);
                    h24Var.n1.setVisibility(4);
                }
                ((t3f) obj).run();
                break;
            case 22:
                pn9 pn9Var = (pn9) obj;
                i94 i94Var = (i94) obj2;
                if (animator.equals(i94Var.Q0)) {
                    pn9Var.setTranslationY(0.0f);
                    if (pn9Var == i94Var.H0) {
                        pn9Var.setPadding(0, 0, 0, i94Var.s2);
                    } else if (pn9Var == i94Var.T) {
                        pn9Var.setPadding(an.M(5.0f), 0, an.M(5.0f), i94Var.s2);
                    } else if (pn9Var == i94Var.l0) {
                        pn9Var.setPadding(0, i94Var.f1, 0, i94Var.s2);
                    }
                    i94Var.Q0 = null;
                    break;
                }
                break;
            case 23:
                ((lu4) obj2).f((vo8) obj);
                break;
            case 24:
                kz4 kz4Var = (kz4) obj2;
                kz4Var.removeView((ap5) obj);
                kz4Var.e.clear();
                kz4Var.a = null;
                kz4Var.b = false;
                break;
            case 25:
                kz4 kz4Var2 = (kz4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    kz4Var2.removeView((View) arrayList3.get(i2));
                }
                kz4Var2.e.clear();
                kz4Var2.a = null;
                kz4Var2.b = false;
                break;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((b35) ((yo0) obj2).c).h.setVisibility(8);
                break;
            case 27:
                k35 k35Var = (k35) obj2;
                k35Var.l1 = null;
                k35Var.n1 = null;
                h35 h35Var = (h35) obj;
                if (h35Var != null) {
                    h35Var.run();
                    break;
                }
                break;
            case 28:
                v46 v46Var = (v46) obj2;
                v46Var.removeView((ap5) obj);
                v46Var.d = null;
                v46Var.a = null;
                v46Var.b = false;
                break;
            default:
                z56 z56Var = (z56) obj2;
                z56Var.removeView((ap5) obj);
                z56Var.c = null;
                z56Var.e.W1 = null;
                z56Var.a = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a) this.c).J.setVisibility(0);
                break;
            case 6:
                ((d41) obj).run();
                break;
            case 7:
                ((d41) obj).run();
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
