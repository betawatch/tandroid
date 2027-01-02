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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w5(Object obj, Object obj2, byte b) {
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
                    eve.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    fu1 fu1Var = ((gm5) this.b).j;
                    if (fu1Var != null) {
                        fu1Var.run();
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
                d24 d24Var = (d24) obj;
                if (animator.equals(d24Var.Q0)) {
                    d24Var.Q0 = null;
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
                    nka nkaVar = aVar.n[0];
                    if (nkaVar != null) {
                        nkaVar.setVisibility(4);
                    }
                    if (aVar.r != null && !TextUtils.isEmpty(aVar.E0)) {
                        aVar.r.setVisibility(4);
                    }
                    t6 t6Var = aVar.I;
                    if (t6Var != null) {
                        t6Var.setVisibility(4);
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
                    eve.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    fu1 fu1Var = ((gm5) obj).j;
                    if (fu1Var != null) {
                        fu1Var.run();
                        break;
                    }
                }
                break;
            case 2:
                ((ActionBarLayout) obj2).n = false;
                ((e) obj).onPreviewOpenAnimationEnd();
                break;
            case 3:
                af afVar = (af) obj2;
                if (afVar.a == ((AnimatorSet) obj)) {
                    afVar.a = null;
                    afVar.c = true;
                    afVar.g();
                    break;
                }
                break;
            case 4:
                ArrayList arrayList = ((gh0) obj2).b;
                arrayList.clear();
                arrayList.add((hl1) obj);
                break;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((gh0) obj2).c;
                arrayList2.clear();
                arrayList2.add((cl1) obj);
                break;
            case 6:
                ((zs0) obj2).run();
                break;
            case 7:
                ((n21) obj2).run();
                break;
            case 8:
                pl1 pl1Var = (pl1) obj;
                ku1 ku1Var = (ku1) obj2;
                ku1Var.ja = 0.0f;
                if (animator == ku1Var.kc) {
                    ViewGroup viewGroup = (ViewGroup) pl1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(pl1Var);
                    }
                    ku1Var.s3 = null;
                    ku1Var.kc = null;
                    break;
                }
                break;
            case 9:
                nb2 nb2Var = ((ct1) obj2).b;
                nb2Var.setAlpha(1.0f);
                nb2Var.getTransitionParams().y0 = false;
                eo eoVar = new eo("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((rs5) obj, (Property<rs5, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(nb2Var, eoVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new cz0(this, (byte) 10));
                animatorSet2.start();
                break;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                chatActivityEnterView.Z0 = null;
                chatActivityEnterView.C4.e();
                ((tv1) obj).run();
                break;
            case 11:
                ((vv1) obj).run();
                ((ChatActivityEnterView) obj2).C4.e();
                break;
            case 12:
                ((ChatActivityEnterView) obj2).t4 = null;
                ((tv1) obj).run();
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
                    jw1 jw1Var = chatActivityEnterView2.W0;
                    if (jw1Var != null) {
                        jw1Var.setVisibility(8);
                    }
                    chatActivityEnterView2.setSlowModeButtonVisible(false);
                    chatActivityEnterView2.j3 = null;
                    chatActivityEnterView2.n3 = (byte) 0;
                    break;
                }
                break;
            case 14:
                ChatActivityEnterView chatActivityEnterView3 = ((vx1) obj2).d;
                f7a f7aVar = chatActivityEnterView3.t0;
                if (f7aVar != null && f7aVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView3.t0.setTag(null);
                    break;
                }
                break;
            case 15:
                t02 t02Var = (t02) obj;
                f12 f12Var = (f12) obj2;
                if (f12Var.X3 == animator) {
                    f12Var.X3 = null;
                    f12Var.i3.t = 0.0f;
                    t02Var.setTranslationY(0.0f);
                    t02Var.u();
                    break;
                }
                break;
            case 16:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) ((pk6) obj2).b;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (chatAttachAlertPhotoLayout.C0()) {
                    ((h79) obj).setIsVisible(false);
                    break;
                }
                break;
            case 17:
                rc2 rc2Var = (rc2) obj2;
                rc2Var.P = 0.0f;
                rc2Var.O = 1.0f;
                ((View) obj).invalidate();
                rc2Var.X.invalidate();
                ko1 ko1Var = rc2Var.c0;
                if (ko1Var != null) {
                    ko1Var.run();
                    rc2Var.c0 = null;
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
                ((fh3) obj2).f0.n0 = null;
                pm.F2((nka) obj);
                break;
            case 20:
                l83 l83Var = (l83) obj;
                if (l83Var.getParent() != null) {
                    ((ViewGroup) l83Var.getParent()).removeView(l83Var);
                }
                ((dk3) obj2).a4 = null;
                break;
            case 21:
                ew3 ew3Var = ((bw3) obj2).a;
                if (ew3Var.n1.getVisibility() == 0) {
                    ew3Var.n1.setAlpha(1.0f);
                    ew3Var.n1.setVisibility(4);
                }
                ((b7g) obj).run();
                break;
            case 22:
                a89 a89Var = (a89) obj;
                d24 d24Var = (d24) obj2;
                if (animator.equals(d24Var.Q0)) {
                    a89Var.setTranslationY(0.0f);
                    if (a89Var == d24Var.H0) {
                        a89Var.setPadding(0, 0, 0, d24Var.s2);
                    } else if (a89Var == d24Var.T) {
                        a89Var.setPadding(pm.M(5.0f), 0, pm.M(5.0f), d24Var.s2);
                    } else if (a89Var == d24Var.l0) {
                        a89Var.setPadding(0, d24Var.f1, 0, d24Var.s2);
                    }
                    d24Var.Q0 = null;
                    break;
                }
                break;
            case 23:
                ((jm4) obj2).f((rb8) obj);
                break;
            case 24:
                er4 er4Var = (er4) obj2;
                er4Var.removeView((we5) obj);
                er4Var.e.clear();
                er4Var.a = null;
                er4Var.b = false;
                break;
            case 25:
                er4 er4Var2 = (er4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    er4Var2.removeView((View) arrayList3.get(i2));
                }
                er4Var2.e.clear();
                er4Var2.a = null;
                er4Var2.b = false;
                break;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((tu4) ((tn0) obj2).c).h.setVisibility(8);
                break;
            case 27:
                bv4 bv4Var = (bv4) obj2;
                bv4Var.l1 = null;
                bv4Var.n1 = null;
                yu4 yu4Var = (yu4) obj;
                if (yu4Var != null) {
                    yu4Var.run();
                    break;
                }
                break;
            case 28:
                yt5 yt5Var = (yt5) obj2;
                yt5Var.removeView((we5) obj);
                yt5Var.d = null;
                yt5Var.a = null;
                yt5Var.b = false;
                break;
            default:
                wu5 wu5Var = (wu5) obj2;
                wu5Var.removeView((we5) obj);
                wu5Var.c = null;
                wu5Var.e.W1 = null;
                wu5Var.a = false;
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
                ((m21) obj).run();
                break;
            case 7:
                ((m21) obj).run();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ w5(Runnable runnable, Runnable runnable2, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = runnable2;
    }
}
