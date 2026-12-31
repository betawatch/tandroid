// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zp1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ wf0 c;
    public final /* synthetic */ vu1 d;
    public final /* synthetic */ kpa e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ mu1 h;
    public final /* synthetic */ wu1 n;

    public zp1(wu1 wu1Var, boolean z, boolean z2, wf0 wf0Var, vu1 vu1Var, kpa kpaVar, boolean z3, mu1 mu1Var) {
        this.n = wu1Var;
        this.a = z;
        this.b = z2;
        this.c = wf0Var;
        this.d = vu1Var;
        this.e = kpaVar;
        this.f = z3;
        this.h = mu1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        wu1 wu1Var = this.n;
        wu1Var.a3[1] = null;
        wu1Var.U2[1].setTranslationY(0.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.n.a3;
        if (animator.equals(animatorSetArr[1])) {
            wf0 wf0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && wf0Var == null) {
                animatorSetArr[1] = null;
                return;
            }
            animatorSetArr[1] = new AnimatorSet();
            animatorSetArr[1].setInterpolator(t43.h);
            animatorSetArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<vu1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, (Property<kpa, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, (Property<mu1, Float>) View.TRANSLATION_Y, 0.0f));
            }
            if (wf0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(wf0Var, (Property<wf0, Float>) View.TRANSLATION_Y, 0.0f));
            }
            animatorSetArr[1].addListener(new hz0(this, (byte) 8));
            animatorSetArr[1].playTogether(arrayList);
            animatorSetArr[1].start();
        }
    }
}
