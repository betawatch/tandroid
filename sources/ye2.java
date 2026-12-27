// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ye2 extends lh3 {
    public static final d93 V = new d93(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final rx1 F;
    public final oo9 G;
    public boolean N;
    public pp9 O;
    public vd2 P;
    public boolean Q;
    public final krd R;
    public vp1 T;
    public go1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public ye2(rx1 rx1Var, oo9 oo9Var, krd krdVar) {
        this.R = krdVar;
        this.F = rx1Var;
        this.G = oo9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(pp9 pp9Var) {
        View view = pp9Var.a;
        if (!(view instanceof wf2)) {
            return false;
        }
        wf2 wf2Var = (wf2) view;
        return (wf2Var.getAdditionalPaddingHeight() <= 0 || wf2Var.getMessageObject() == null || wf2Var.getMessageObject().a4()) ? false : true;
    }

    @Override // lh3
    public final void B(jh3 jh3Var) {
        ye2 ye2Var;
        jh3 jh3Var2;
        pp9 pp9Var = jh3Var.a;
        View view = pp9Var == null ? null : pp9Var.a;
        pp9 pp9Var2 = jh3Var.b;
        View view2 = pp9Var2 != null ? pp9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(jh3Var.a);
            duration.translationX(jh3Var.e - jh3Var.c);
            duration.translationY(jh3Var.f - jh3Var.d);
            ye2Var = this;
            jh3Var2 = jh3Var;
            duration.alpha(0.0f).setListener(new ve2(ye2Var, jh3Var2, duration, view, (byte) 0)).start();
        } else {
            ye2Var = this;
            jh3Var2 = jh3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(jh3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new ve2(ye2Var, jh3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // lh3
    public final void C(pp9 pp9Var, kh3 kh3Var) {
        S(pp9Var, kh3Var, false);
    }

    @Override // lh3
    public final boolean J(jh3 jh3Var, pp9 pp9Var) {
        xqd xqdVar;
        if (a41.a) {
            mk4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(pp9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = pp9Var.a;
        if (this.K.contains(view) && (xqdVar = (xqd) this.U.run()) != null) {
            xqdVar.a(view);
        }
        if (jh3Var.b == pp9Var) {
            jh3Var.b = null;
        } else {
            if (jh3Var.a != pp9Var) {
                return false;
            }
            jh3Var.a = null;
        }
        X(view);
        d(pp9Var);
        return true;
    }

    @Override // lh3
    public final long L() {
        return 0L;
    }

    @Override // lh3
    public void N() {
        this.G.setClipChildren(true);
        while (true) {
            ArrayList arrayList = this.L;
            if (arrayList.isEmpty()) {
                T();
                return;
            }
            ((Runnable) arrayList.remove(0)).run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0257  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(final pp9 pp9Var, kh3 kh3Var, boolean z) {
        pp9 pp9Var2;
        dg2 dg2Var;
        int i;
        wf2 wf2Var;
        boolean z2;
        float f;
        boolean z3;
        final xe2 xe2Var;
        final wf2 wf2Var2;
        dg2 dg2Var2;
        final byte b;
        final dg2 dg2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = kh3Var.c;
        int i3 = kh3Var.e;
        View view = pp9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(pp9Var);
        final xe2 xe2Var2 = (xe2) kh3Var;
        if (this.F != null) {
            if (view instanceof ys0) {
                ys0 ys0Var = (ys0) view;
                float translationY = ys0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ue2(this, ys0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof ufe) {
                ufe ufeVar = (ufe) view;
                float translationY2 = ufeVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new ue2(this, ufeVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            pp9Var2 = pp9Var;
            if (z) {
                d93 d93Var = this.o;
                if (d93Var != null) {
                    animatorSet.setInterpolator(d93Var);
                }
            } else {
                animatorSet.setInterpolator(d93.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new ys1(this, pp9Var2, i4, view));
            animatorSet.start();
            this.J.put(pp9Var2, animatorSet);
        }
        if (view instanceof wf2) {
            final wf2 wf2Var3 = (wf2) view;
            final dg2 transitionParams = wf2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(wf2Var3, wf2Var3.me, 0.0f));
            if (xe2Var2.n) {
                wf2Var3.K3(xe2Var2.o, xe2Var2.p, xe2Var2.q, xe2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = wf2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : wf2Var3.getCurrentMessagesGroup().m.n;
                final float m2 = wf2Var3.getCurrentMessagesGroup() == null ? wf2Var3.m2() : wf2Var3.getCurrentMessagesGroup().c;
                if (f2 != m2) {
                    valueAnimator = ofFloat3;
                    z4 = true;
                } else {
                    valueAnimator = ofFloat3;
                    z4 = false;
                }
                if (transitionParams.C0) {
                    z2 = false;
                    iArr = new int[4];
                    int i5 = 0;
                    for (int i6 = 4; i5 < i6; i6 = 4) {
                        iArr[i5] = wf2Var3.getPhotoImage().a1[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: oe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        xe2 xe2Var3 = xe2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = xe2Var3.o * f3;
                        dg2 dg2Var4 = transitionParams;
                        float f5 = (dg2Var4.n0 * floatValue) + f4;
                        float f6 = (dg2Var4.o0 * floatValue) + (xe2Var3.p * f3);
                        float f7 = (dg2Var4.p0 * floatValue) + (xe2Var3.q * f3);
                        float f8 = (dg2Var4.q0 * floatValue) + (xe2Var3.r * f3);
                        boolean z5 = z4;
                        wf2 wf2Var4 = wf2Var3;
                        if (z5) {
                            float f9 = (m2 * floatValue) + (f2 * f3);
                            dg2Var4.v0 = f9;
                            if (wf2Var4.getCurrentMessagesGroup() != null) {
                                wf2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (dg2Var4.C0) {
                            ImageReceiver photoImage = wf2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = dg2Var4.B0;
                            photoImage.q0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        wf2Var4.K3(f5, f6, f7, f8);
                        pp9Var.a.invalidate();
                    }
                };
                dg2Var = transitionParams;
                wf2Var = wf2Var3;
                pp9Var2 = pp9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                dg2Var = transitionParams;
                i = 2;
                wf2Var = wf2Var3;
                pp9Var2 = pp9Var;
                z2 = false;
            }
            if (xe2Var2.v == 0 && xe2Var2.t == 0 && xe2Var2.u == 0 && xe2Var2.s == 0) {
                f = 0.0f;
                dg2Var.l0 = 0.0f;
                dg2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                oo9 oo9Var = this.G;
                oo9Var.setClipChildren(z2);
                oo9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = xe2Var2.l;
                int i7 = xe2Var2.s;
                if (z5) {
                    dg2Var.l0 = -i7;
                    dg2Var.m0 = -xe2Var2.t;
                } else {
                    dg2Var.l0 = (-i7) - wf2Var.getAnimationOffsetX();
                    dg2Var.m0 = (-xe2Var2.t) - wf2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new gm(xe2Var2, dg2Var, wf2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                xe2Var2.j = z3;
            }
            if (xe2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                dg2 dg2Var4 = dg2Var;
                final ph7 ph7Var = currentMessagesGroup.m;
                final oo9 oo9Var2 = (oo9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                dg2Var2 = dg2Var4;
                final float f4 = f;
                xe2Var = xe2Var2;
                wf2Var2 = wf2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        xe2 xe2Var3 = xe2Var;
                        ph7 ph7Var2 = ph7.this;
                        ph7Var2.f = xe2Var3.f * floatValue;
                        ph7Var2.h = xe2Var3.g * floatValue;
                        ph7Var2.e = xe2Var3.h * floatValue;
                        ph7Var2.g = xe2Var3.i * floatValue;
                        if (z6) {
                            ph7Var2.n = kl4.z(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        oo9 oo9Var3 = oo9Var2;
                        if (oo9Var3 != null) {
                            oo9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new k01(ph7Var, (byte) 26));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                xe2Var = xe2Var2;
                wf2Var2 = wf2Var;
                dg2Var2 = dg2Var;
                b = 0;
            }
            if (xe2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                dg2Var3 = dg2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        wf2 wf2Var4 = wf2Var2;
                        dg2 dg2Var5 = dg2Var3;
                        switch (b4) {
                            case 0:
                                dg2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                wf2Var4.invalidate();
                                break;
                            default:
                                dg2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                wf2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                dg2Var3 = dg2Var2;
            }
            if (xe2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                dg2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        wf2 wf2Var4 = wf2Var2;
                        dg2 dg2Var5 = dg2Var3;
                        switch (b4) {
                            case 0:
                                dg2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                wf2Var4.invalidate();
                                break;
                            default:
                                dg2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                wf2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            pp9Var2 = pp9Var;
            if (view instanceof zn1) {
                zn1 zn1Var = (zn1) view;
                yn1 transitionParams2 = zn1Var.getTransitionParams();
                if (xe2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new em(transitionParams2, zn1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new ys1(this, pp9Var2, i4, view));
        animatorSet.start();
        this.J.put(pp9Var2, animatorSet);
    }

    public final void T() {
        xqd xqdVar;
        HashMap hashMap = this.J;
        ArrayList arrayList = new ArrayList(hashMap.values());
        hashMap.clear();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Animator animator = (Animator) obj;
            if (animator != null) {
                animator.cancel();
            }
        }
        if (this.K.isEmpty() || (xqdVar = (xqd) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = xqdVar.c;
        if (xqdVar.e) {
            return;
        }
        xqdVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            wqd wqdVar = (wqd) obj2;
            Runnable runnable = wqdVar.d;
            if (runnable != null) {
                xqd.b(runnable);
                wqdVar.d = null;
            }
        }
        arrayList2.clear();
        vqd vqdVar = xqdVar.a;
        if (vqdVar != null) {
            vqdVar.g();
        }
        Runnable runnable2 = xqdVar.d;
        if (runnable2 != null) {
            xqdVar.d = null;
            xqd.b(runnable2);
        }
    }

    public final void U(qh7 qh7Var) {
        if (qh7Var == null) {
            return;
        }
        ArrayList arrayList = qh7Var.d;
        ph7 ph7Var = qh7Var.m;
        if (arrayList.size() == 0) {
            ph7Var.i = true;
            return;
        }
        if (ph7Var.b == 0 && ph7Var.d == 0 && ph7Var.a == 0 && ph7Var.c == 0) {
            oo9 oo9Var = this.G;
            int childCount = oo9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = oo9Var.getChildAt(i);
                if (childAt instanceof wf2) {
                    wf2 wf2Var = (wf2) childAt;
                    vh7 messageObject = wf2Var.getMessageObject();
                    if (wf2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        ph7Var.b = wf2Var.getBackgroundDrawableTop() + wf2Var.getPaddingTop() + wf2Var.getTop();
                        ph7Var.d = wf2Var.getBackgroundDrawableBottom() + wf2Var.getPaddingTop() + wf2Var.getTop();
                        ph7Var.a = wf2Var.getBackgroundDrawableLeft() + wf2Var.getLeft();
                        ph7Var.c = wf2Var.getBackgroundDrawableRight() + wf2Var.getLeft();
                        ph7Var.o = wf2Var.m2();
                        ph7Var.k = wf2Var.W2();
                        ph7Var.l = wf2Var.V2();
                        ph7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(qh7Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof ys0;
        oo9 oo9Var = this.G;
        if (z) {
            int measuredHeight = (oo9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((ys0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof ufe) {
            int measuredHeight2 = (oo9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((ufe) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof wf2) {
            wf2 wf2Var = (wf2) view;
            wf2Var.getTransitionParams().e();
            wf2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof zn1)) {
                view.setTranslationX(0.0f);
                return;
            }
            yn1 transitionParams = ((zn1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void Y(vp1 vp1Var, go1 go1Var) {
        this.T = vp1Var;
        this.U = go1Var;
    }

    public final boolean Z(View view) {
        pp9 W;
        if (this.N || (W = this.G.W(view)) == null) {
            return false;
        }
        return this.q.contains(W) || this.y.contains(W);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005c A[LOOP:3: B:30:0x0056->B:32:0x005c, LOOP_END] */
    @Override // g5b, yo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(pp9 pp9Var, ai9 ai9Var, ai9 ai9Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(pp9Var, ai9Var, ai9Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((pp9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (!V((pp9) arrayList.get(i3))) {
                    }
                }
                i = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    i += ((pp9) arrayList.get(i4)).a.getHeight();
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((pp9) arrayList.get(i5)).a.setTranslationY(i);
                }
            }
            i = 0;
            while (i5 < arrayList.size()) {
            }
        }
        return a;
    }

    public final boolean a0(View view) {
        pp9 W = this.G.W(view);
        if (W != null) {
            return this.p.contains(W) || this.A.contains(W);
        }
        return false;
    }

    @Override // lh3, yo9
    public final boolean c(pp9 pp9Var, List list) {
        return (pp9Var.a instanceof ys0) || super.c(pp9Var, list);
    }

    @Override // lh3, yo9
    public final void f(pp9 pp9Var) {
        xqd xqdVar;
        Animator animator = (Animator) this.J.remove(pp9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = pp9Var.a;
        if (this.K.contains(view) && (xqdVar = (xqd) this.U.run()) != null) {
            xqdVar.a(view);
        }
        if (this.A.remove(pp9Var)) {
            view.setVisibility(0);
            d(pp9Var);
        }
        super.f(pp9Var);
        X(view);
    }

    @Override // lh3, yo9
    public void g() {
        if (a41.a) {
            mk4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qh7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        vd2 vd2Var = this.P;
        if (vd2Var != null) {
            vd2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            kh3 kh3Var = (kh3) arrayList2.get(size2);
            X(kh3Var.a.a);
            v(kh3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            pp9 pp9Var = (pp9) arrayList3.get(size3);
            X(pp9Var.a);
            d(pp9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            pp9 pp9Var2 = (pp9) arrayList4.get(size4);
            X(pp9Var2.a);
            u(pp9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((jh3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    kh3 kh3Var2 = (kh3) arrayList7.get(size7);
                    X(kh3Var2.a.a);
                    v(kh3Var2.a);
                    arrayList7.remove(size7);
                    if (arrayList7.isEmpty()) {
                        arrayList6.remove(arrayList7);
                    }
                }
            }
            ArrayList arrayList8 = this.t;
            for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                ArrayList arrayList9 = (ArrayList) arrayList8.get(size8);
                for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                    pp9 pp9Var3 = (pp9) arrayList9.get(size9);
                    X(pp9Var3.a);
                    u(pp9Var3);
                    arrayList9.remove(size9);
                    if (arrayList9.isEmpty()) {
                        arrayList8.remove(arrayList9);
                    }
                }
            }
            ArrayList arrayList10 = this.v;
            for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                ArrayList arrayList11 = (ArrayList) arrayList10.get(size10);
                for (int size11 = arrayList11.size() - 1; size11 >= 0; size11--) {
                    I((jh3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                pp9 pp9Var4 = (pp9) arrayList12.remove(size12);
                pp9Var4.a.setVisibility(0);
                X(pp9Var4.a);
                d(pp9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // yo9
    public final long i() {
        return 250L;
    }

    @Override // yo9
    public final long j() {
        return 250L;
    }

    @Override // yo9
    public final ai9 l(mp9 mp9Var, pp9 pp9Var, int i, List list) {
        ai9 l = super.l(mp9Var, pp9Var, i, list);
        View view = pp9Var.a;
        if (!(view instanceof wf2)) {
            return l;
        }
        we2 we2Var = new we2((byte) 4);
        we2Var.b = l.b;
        we2Var.c = l.c;
        dg2 transitionParams = ((wf2) view).getTransitionParams();
        we2Var.e = transitionParams.b;
        we2Var.f = transitionParams.c;
        we2Var.g = transitionParams.d;
        we2Var.h = transitionParams.e;
        return we2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04a3 A[EDGE_INSN: B:232:0x04a3->B:233:0x04a3 BREAK  A[LOOP:10: B:201:0x03e4->B:225:0x0496], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0199  */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    @Override // lh3, yo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z6;
        byte b;
        int size;
        int i;
        HashMap hashMap;
        boolean z7;
        int i2;
        long j;
        ArrayList arrayList3;
        int i3;
        boolean z8;
        ArrayList arrayList4;
        int i4;
        ArrayList arrayList5;
        go1 go1Var;
        int i5;
        ArrayList arrayList6;
        qh7 currentMessagesGroup;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList7;
        vh7 messageObject;
        vp1 vp1Var;
        int i6;
        int i7;
        boolean z12;
        rx1 rx1Var;
        Runnable runnable;
        vj7 vj7Var;
        int i8;
        ye2 ye2Var = this;
        ArrayList arrayList8 = ye2Var.p;
        boolean isEmpty = arrayList8.isEmpty();
        ArrayList arrayList9 = ye2Var.r;
        boolean isEmpty2 = arrayList9.isEmpty();
        ArrayList arrayList10 = ye2Var.s;
        boolean isEmpty3 = arrayList10.isEmpty();
        ArrayList arrayList11 = ye2Var.q;
        boolean isEmpty4 = arrayList11.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z13 = ye2Var.N;
        oo9 oo9Var = ye2Var.G;
        if (z13) {
            z = false;
            for (0; i8 < arrayList11.size(); i8 + 1) {
                if (ye2Var.Q) {
                    i8 = ((pp9) arrayList11.get(i8)).c() != (oo9Var.getAdapter() == null ? 0 : oo9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((pp9) arrayList11.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
            for (int i9 = 0; i9 < arrayList11.size(); i9++) {
                if (!V((pp9) arrayList11.get(i9))) {
                }
            }
            ye2Var.W();
            ArrayList arrayList12 = ye2Var.y;
            float f = 1.0f;
            if (z) {
                boolean isEmpty5 = arrayList8.isEmpty();
                boolean isEmpty6 = arrayList9.isEmpty();
                boolean isEmpty7 = arrayList10.isEmpty();
                boolean isEmpty8 = arrayList11.isEmpty();
                if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                    boolean z14 = (ye2Var.U == null || (vp1Var = ye2Var.T) == null || !((Boolean) vp1Var.run()).booleanValue()) ? false : true;
                    ArrayList arrayList13 = ye2Var.K;
                    ArrayList arrayList14 = ye2Var.A;
                    ArrayList arrayList15 = arrayList13;
                    ArrayList arrayList16 = ye2Var.S;
                    if (z14) {
                        boolean z15 = true;
                        int i10 = 0;
                        LongSparseArray longSparseArray = null;
                        while (i10 < arrayList8.size()) {
                            pp9 pp9Var = (pp9) arrayList8.get(i10);
                            if (arrayList16.contains(pp9Var)) {
                                z9 = isEmpty6;
                                View view = pp9Var.a;
                                z10 = isEmpty7;
                                if ((view instanceof wf2) && ((wf2) view).getCurrentMessagesGroup() != null && (messageObject = ((wf2) pp9Var.a).getMessageObject()) != null && messageObject.g1() != 0) {
                                    if (longSparseArray == null) {
                                        longSparseArray = new LongSparseArray();
                                    }
                                    z11 = isEmpty8;
                                    arrayList7 = arrayList12;
                                    ArrayList arrayList17 = (ArrayList) longSparseArray.get(messageObject.g1());
                                    if (arrayList17 == null) {
                                        long g1 = messageObject.g1();
                                        ArrayList arrayList18 = new ArrayList();
                                        longSparseArray.put(g1, arrayList18);
                                        arrayList17 = arrayList18;
                                    }
                                    arrayList16.remove(pp9Var);
                                    arrayList8.remove(i10);
                                    i10--;
                                    arrayList17.add(pp9Var);
                                    i10++;
                                    isEmpty8 = z11;
                                    isEmpty6 = z9;
                                    isEmpty7 = z10;
                                    arrayList12 = arrayList7;
                                }
                            } else {
                                z9 = isEmpty6;
                                z10 = isEmpty7;
                            }
                            z11 = isEmpty8;
                            arrayList7 = arrayList12;
                            i10++;
                            isEmpty8 = z11;
                            isEmpty6 = z9;
                            isEmpty7 = z10;
                            arrayList12 = arrayList7;
                        }
                        z2 = isEmpty6;
                        z3 = isEmpty7;
                        z5 = isEmpty8;
                        arrayList = arrayList12;
                        z4 = z15;
                        if (longSparseArray != null) {
                            int i11 = 0;
                            z6 = false;
                            while (i11 < longSparseArray.size()) {
                                ArrayList arrayList19 = (ArrayList) longSparseArray.valueAt(i11);
                                if (arrayList19.size() > 0) {
                                    View view2 = ((pp9) arrayList19.get(0)).a;
                                    if (!(view2 instanceof wf2) || (currentMessagesGroup = ((wf2) view2).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                        if (a41.a) {
                                            mk4.b("animate remove group impl with thanos");
                                        }
                                        arrayList14.addAll(arrayList19);
                                        xqd xqdVar = (xqd) ye2Var.U.run();
                                        for (int i12 = 0; i12 < arrayList19.size(); i12++) {
                                        }
                                        ArrayList arrayList20 = new ArrayList();
                                        i5 = i11;
                                        for (int i13 = 0; i13 < arrayList19.size(); i13++) {
                                            arrayList20.add(((pp9) arrayList19.get(i13)).a);
                                        }
                                        dr1 dr1Var = new dr1(ye2Var, arrayList20, arrayList19, (byte) 17);
                                        vqd vqdVar = xqdVar.a;
                                        if (vqdVar != null) {
                                            vqdVar.d(arrayList20, dr1Var);
                                            Choreographer.getInstance().postFrameCallback(xqdVar.b);
                                        } else {
                                            xqdVar.c.add(new wqd(arrayList20, dr1Var));
                                        }
                                        arrayList6 = arrayList15;
                                        arrayList6.add((View) arrayList20.get(0));
                                        oo9Var.I0();
                                        z6 = true;
                                        arrayList15 = arrayList6;
                                        i11 = i5 + 1;
                                    } else {
                                        arrayList8.addAll(arrayList19);
                                    }
                                }
                                i5 = i11;
                                arrayList6 = arrayList15;
                                arrayList15 = arrayList6;
                                i11 = i5 + 1;
                            }
                            arrayList2 = arrayList15;
                            b = z15;
                            size = arrayList8.size();
                            boolean z16 = z6;
                            i = 0;
                            while (true) {
                                hashMap = ye2Var.J;
                                if (i < size) {
                                    break;
                                }
                                Object obj = arrayList8.get(i);
                                int i14 = i + 1;
                                pp9 pp9Var2 = (pp9) obj;
                                boolean z17 = (arrayList16.remove(pp9Var2) && z14) ? b : false;
                                if (a41.a) {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                    mk4.b("animate remove impl ".concat(z17 ? " with thanos" : ""));
                                } else {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                }
                                View view3 = pp9Var2.a;
                                arrayList14.add(pp9Var2);
                                if (!z17 || (go1Var = ye2Var.U) == null) {
                                    z8 = z5;
                                    Property property = View.ALPHA;
                                    arrayList4 = arrayList2;
                                    float[] fArr = new float[2];
                                    fArr[0] = view3.getAlpha();
                                    fArr[b] = 0.0f;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, fArr);
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                    ofFloat.setDuration(ye2Var.d);
                                    ofFloat.addListener(new te2(ye2Var, view3, pp9Var2));
                                    hashMap.put(pp9Var2, ofFloat);
                                    ofFloat.start();
                                } else {
                                    xqd xqdVar2 = (xqd) go1Var.run();
                                    z8 = z5;
                                    dr1 dr1Var2 = new dr1(ye2Var, view3, pp9Var2, (byte) 18);
                                    vqd vqdVar2 = xqdVar2.a;
                                    if (vqdVar2 != null) {
                                        vqdVar2.b(1.0f, view3, dr1Var2);
                                        Choreographer.getInstance().postFrameCallback(xqdVar2.b);
                                    } else {
                                        xqdVar2.c.add(new wqd(view3, dr1Var2));
                                    }
                                    arrayList2.add(view3);
                                    arrayList4 = arrayList2;
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                }
                                oo9Var.I0();
                                if (z17) {
                                    z16 = b;
                                }
                                arrayList14 = arrayList5;
                                i = i3;
                                arrayList8 = arrayList3;
                                z5 = z8;
                                arrayList2 = arrayList4;
                                size = i4;
                            }
                            z7 = z5;
                            arrayList8.clear();
                            if (!z2) {
                                ArrayList arrayList21 = new ArrayList();
                                arrayList21.addAll(arrayList9);
                                ye2Var.u.add(arrayList21);
                                arrayList9.clear();
                                q6 q6Var = new q6(ye2Var, arrayList21, z16, b);
                                if (!ye2Var.C || isEmpty5) {
                                    q6Var.run();
                                } else {
                                    View view4 = ((kh3) arrayList21.get(0)).a.a;
                                    WeakHashMap weakHashMap = sne.a;
                                    view4.postOnAnimationDelayed(q6Var, 0L);
                                }
                            }
                            if (!z3) {
                                ArrayList arrayList22 = new ArrayList();
                                arrayList22.addAll(arrayList10);
                                ye2Var.v.add(arrayList22);
                                arrayList10.clear();
                                sxf sxfVar = new sxf(ye2Var, arrayList22, false, (byte) 4);
                                if (!ye2Var.C || isEmpty5) {
                                    sxfVar.run();
                                } else {
                                    View view5 = ((jh3) arrayList22.get(0)).a.a;
                                    WeakHashMap weakHashMap2 = sne.a;
                                    view5.postOnAnimationDelayed(sxfVar, 0L);
                                }
                            }
                            if (!z7) {
                                ArrayList arrayList23 = new ArrayList();
                                arrayList23.addAll(arrayList11);
                                arrayList11.clear();
                                Collections.sort(arrayList23, new wa((byte) 23));
                                int i15 = 0;
                                for (int size2 = arrayList23.size(); i15 < size2; size2 = i2) {
                                    int i16 = i15 + 1;
                                    pp9 pp9Var3 = (pp9) arrayList23.get(i15);
                                    if (a41.a) {
                                        mk4.b("animate add impl");
                                    }
                                    View view6 = pp9Var3.a;
                                    ArrayList arrayList24 = arrayList;
                                    arrayList24.add(pp9Var3);
                                    if (pp9Var3 == ye2Var.O) {
                                        view6.setAlpha(1.0f);
                                    }
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    if (view6 instanceof wf2) {
                                        wf2 wf2Var = (wf2) view6;
                                        if (wf2Var.getAnimationOffsetX() != 0.0f) {
                                            animatorSet.playTogether(ObjectAnimator.ofFloat(wf2Var, wf2Var.me, wf2Var.getAnimationOffsetX(), 0.0f));
                                        }
                                        wf2Var.setPivotX(((wf2Var.getBackgroundDrawableRight() - wf2Var.getBackgroundDrawableLeft()) / 2.0f) + wf2Var.getBackgroundDrawableLeft());
                                        view6.animate().translationY(0.0f).setDuration(ye2Var.c).start();
                                    } else {
                                        view6.animate().translationX(0.0f).translationY(0.0f).setDuration(ye2Var.c).start();
                                    }
                                    boolean z18 = !V(pp9Var3);
                                    long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view6.getBottom() / oo9Var.getMeasuredHeight()))) * 100.0f);
                                    if (!(view6 instanceof wf2)) {
                                        i2 = size2;
                                    } else if (pp9Var3 == ye2Var.O) {
                                        vd2 vd2Var = ye2Var.P;
                                        if (vd2Var != null) {
                                            vd2Var.h.setAlpha(0.0f);
                                        }
                                        oo9Var.setClipChildren(false);
                                        final wf2 wf2Var2 = (wf2) view6;
                                        View view7 = (View) ye2Var.P.getParent();
                                        float x = view7.getX() + ye2Var.P.getX() + ye2Var.P.h.getX();
                                        float y = view7.getY() + ye2Var.P.getY() + ye2Var.P.h.getY();
                                        float x2 = wf2Var2.getX() + oo9Var.getX() + wf2Var2.getPhotoImage().O0;
                                        float y2 = wf2Var2.getY() + oo9Var.getY() + wf2Var2.getPhotoImage().P0;
                                        final float width = ye2Var.P.h.getWidth();
                                        final float height = ye2Var.P.h.getHeight();
                                        final float f2 = wf2Var2.getPhotoImage().Q0;
                                        final float f3 = wf2Var2.getPhotoImage().R0;
                                        final float f4 = x - x2;
                                        final float f5 = y - y2;
                                        final float f6 = wf2Var2.getPhotoImage().O0;
                                        final float f7 = wf2Var2.getPhotoImage().P0;
                                        wf2Var2.getTransitionParams().g0 = true;
                                        wf2Var2.getTransitionParams().M1 = true;
                                        wf2Var2.getPhotoImage().h0(f6 + f4, f6 + f5, width, height);
                                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: re2
                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                wf2 wf2Var3 = wf2.this;
                                                wf2Var3.getTransitionParams().N1 = floatValue;
                                                if (wf2Var3.getTransitionParams().N1 > 1.0f) {
                                                    wf2Var3.getTransitionParams().N1 = 1.0f;
                                                }
                                                float f8 = 1.0f - floatValue;
                                                wf2Var3.getPhotoImage().h0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                                wf2Var3.invalidate();
                                            }
                                        });
                                        i2 = size2;
                                        ye2Var = this;
                                        ofFloat2.addListener(new se2(ye2Var, wf2Var2, f6, f7, f2, f3));
                                        animatorSet.play(ofFloat2);
                                        max = max;
                                        z18 = false;
                                    } else {
                                        i2 = size2;
                                        qh7 currentMessagesGroup2 = ((wf2) view6).getCurrentMessagesGroup();
                                        if (currentMessagesGroup2 != null) {
                                            Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                            HashMap hashMap2 = ye2Var.M;
                                            Long l = (Long) hashMap2.get(valueOf);
                                            if (l == null) {
                                                hashMap2.put(Long.valueOf(currentMessagesGroup2.a), Long.valueOf(max));
                                            } else {
                                                j = l.longValue();
                                                if (currentMessagesGroup2 != null && currentMessagesGroup2.m.j) {
                                                    animatorSet.setStartDelay(140L);
                                                }
                                                max = j;
                                            }
                                        }
                                        j = max;
                                        if (currentMessagesGroup2 != null) {
                                            animatorSet.setStartDelay(140L);
                                        }
                                        max = j;
                                    }
                                    view6.setAlpha(0.0f);
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 1.0f));
                                    if (z18) {
                                        view6.setScaleX(0.9f);
                                        view6.setScaleY(0.9f);
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.SCALE_Y, view6.getScaleY(), 1.0f));
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.SCALE_X, view6.getScaleX(), 1.0f));
                                    } else {
                                        view6.setScaleX(1.0f);
                                        view6.setScaleY(1.0f);
                                    }
                                    if (pp9Var3 == ye2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new te2(ye2Var, pp9Var3, view6));
                                    hashMap.put(pp9Var3, animatorSet);
                                    animatorSet.start();
                                    i15 = i16;
                                    arrayList = arrayList24;
                                }
                                arrayList23.clear();
                            }
                        }
                    } else {
                        z2 = isEmpty6;
                        z3 = isEmpty7;
                        z4 = true;
                        z5 = isEmpty8;
                        arrayList = arrayList12;
                    }
                    arrayList2 = arrayList15;
                    z6 = false;
                    b = z4;
                    size = arrayList8.size();
                    boolean z162 = z6;
                    i = 0;
                    while (true) {
                        hashMap = ye2Var.J;
                        if (i < size) {
                        }
                        arrayList14 = arrayList5;
                        i = i3;
                        arrayList8 = arrayList3;
                        z5 = z8;
                        arrayList2 = arrayList4;
                        size = i4;
                    }
                    z7 = z5;
                    arrayList8.clear();
                    if (!z2) {
                    }
                    if (!z3) {
                    }
                    if (!z7) {
                    }
                }
            } else {
                boolean isEmpty9 = arrayList8.isEmpty();
                boolean isEmpty10 = arrayList9.isEmpty();
                boolean isEmpty11 = arrayList10.isEmpty();
                boolean isEmpty12 = arrayList11.isEmpty();
                if (!isEmpty9 || !isEmpty10 || !isEmpty12 || !isEmpty11) {
                    int i17 = 0;
                    for (0; i6 < arrayList11.size(); i6 + 1) {
                        View view8 = ((pp9) arrayList11.get(i6)).a;
                        if (view8 instanceof wf2) {
                            wf2 wf2Var3 = (wf2) view8;
                            i6 = (wf2Var3.getCurrentPosition() != null && (wf2Var3.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                        }
                        i17 += ((pp9) arrayList11.get(i6)).a.getHeight();
                    }
                    int size3 = arrayList8.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj2 = arrayList8.get(i18);
                        i18++;
                        ye2Var.D((pp9) obj2);
                    }
                    arrayList8.clear();
                    if (!isEmpty10) {
                        ArrayList arrayList25 = new ArrayList();
                        arrayList25.addAll(arrayList9);
                        arrayList9.clear();
                        int size4 = arrayList25.size();
                        int i19 = 0;
                        while (i19 < size4) {
                            Object obj3 = arrayList25.get(i19);
                            i19++;
                            kh3 kh3Var = (kh3) obj3;
                            ye2Var.S(kh3Var.a, kh3Var, false);
                        }
                        arrayList25.clear();
                    }
                    if (!isEmpty12) {
                        ArrayList arrayList26 = new ArrayList();
                        arrayList26.addAll(arrayList11);
                        arrayList11.clear();
                        int i20 = 0;
                        for (int size5 = arrayList26.size(); i20 < size5; size5 = i7) {
                            int i21 = i20 + 1;
                            pp9 pp9Var4 = (pp9) arrayList26.get(i20);
                            View view9 = pp9Var4.a;
                            ViewPropertyAnimator animate = view9.animate();
                            arrayList12.add(pp9Var4);
                            view9.setTranslationY(i17);
                            View view10 = pp9Var4.a;
                            view10.setScaleX(f);
                            view10.setScaleY(f);
                            wf2 wf2Var4 = view10 instanceof wf2 ? (wf2) view10 : null;
                            if (wf2Var4 == null || !wf2Var4.getTransitionParams().y0) {
                                view10.setAlpha(f);
                            }
                            rx1 rx1Var2 = ye2Var.F;
                            if (rx1Var2 != null) {
                                ArrayList arrayList27 = rx1Var2.P4;
                                if (wf2Var4 != null && arrayList27.contains(wf2Var4.getMessageObject())) {
                                    arrayList27.remove(wf2Var4.getMessageObject());
                                    eu1 eu1Var = rx1Var2.e0;
                                    if (eu1Var.j0 == null || !((vj7Var = eu1Var.P0) == null || vj7Var.x0)) {
                                        i7 = size5;
                                    } else {
                                        i7 = size5;
                                        if (System.currentTimeMillis() - eu1Var.Q0 > 300) {
                                            z12 = true;
                                            eu1Var.Q0 = -1L;
                                            if (z12) {
                                                if (vh7.d5(wf2Var4.getMessageObject().k)) {
                                                    if (Math.abs(view9.getTranslationY()) < view9.getMeasuredHeight() * 3.0f) {
                                                        new rue(wf2Var4, rx1Var2.e0, ye2Var.G, rx1Var2.va, ye2Var.R).f.start();
                                                    }
                                                } else if (pxa.o() != 0 && Math.abs(view9.getTranslationY()) < oo9Var.getMeasuredHeight()) {
                                                    rx1Var = rx1Var2;
                                                    ValueAnimator valueAnimator = new zod(wf2Var4, rx1Var2, ye2Var.G, rx1Var2.va, ye2Var.R).d;
                                                    if (valueAnimator != null) {
                                                        valueAnimator.start();
                                                    }
                                                    eu1 eu1Var2 = rx1Var.e0;
                                                    runnable = eu1Var2.j0;
                                                    if (runnable != null) {
                                                        an.r(runnable);
                                                        eu1Var2.k0 = true;
                                                        eu1Var2.j0.run();
                                                        eu1Var2.j0 = null;
                                                    }
                                                }
                                                rx1Var = rx1Var2;
                                                eu1 eu1Var22 = rx1Var.e0;
                                                runnable = eu1Var22.j0;
                                                if (runnable != null) {
                                                }
                                            }
                                            animate.translationY(0.0f).setDuration(250L).setInterpolator(ye2Var.o).setListener(new y32(ye2Var, pp9Var4, view9, animate, (byte) 1)).start();
                                            i17 = i17;
                                            i20 = i21;
                                            f = 1.0f;
                                        }
                                    }
                                    z12 = false;
                                    eu1Var.Q0 = -1L;
                                    if (z12) {
                                    }
                                    animate.translationY(0.0f).setDuration(250L).setInterpolator(ye2Var.o).setListener(new y32(ye2Var, pp9Var4, view9, animate, (byte) 1)).start();
                                    i17 = i17;
                                    i20 = i21;
                                    f = 1.0f;
                                }
                            }
                            i7 = size5;
                            animate.translationY(0.0f).setDuration(250L).setInterpolator(ye2Var.o).setListener(new y32(ye2Var, pp9Var4, view9, animate, (byte) 1)).start();
                            i17 = i17;
                            i20 = i21;
                            f = 1.0f;
                        }
                        arrayList26.clear();
                    }
                }
            }
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat3.addUpdateListener(new vu1(ye2Var, (byte) 9));
            ofFloat3.setDuration(ye2Var.d + 250);
            ofFloat3.start();
        }
        z = false;
        ye2Var.W();
        ArrayList arrayList122 = ye2Var.y;
        float f8 = 1.0f;
        if (z) {
        }
        ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat32.addUpdateListener(new vu1(ye2Var, (byte) 9));
        ofFloat32.setDuration(ye2Var.d + 250);
        ofFloat32.start();
    }

    @Override // lh3, g5b
    public final void p(pp9 pp9Var) {
        R(pp9Var);
        View view = pp9Var.a;
        view.setAlpha(0.0f);
        if (V(pp9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof wf2) {
            ((wf2) view).getTransitionParams().i = true;
        }
        this.q.add(pp9Var);
    }

    @Override // lh3, g5b
    public final boolean q(pp9 pp9Var, pp9 pp9Var2, ai9 ai9Var, int i, int i2, int i3, int i4) {
        if (pp9Var == pp9Var2) {
            return r(pp9Var, ai9Var, i, i2, i3, i4);
        }
        View view = pp9Var.a;
        float animationOffsetX = view instanceof wf2 ? ((wf2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(pp9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof wf2) {
            ((wf2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = pp9Var2.a;
        R(pp9Var2);
        if (view2 instanceof wf2) {
            ((wf2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new jh3(pp9Var, pp9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x01e0, code lost:
    
        if (r6.top != r9.getBackgroundDrawableTop()) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e8, code lost:
    
        if (r6.bottom == r9.getBackgroundDrawableBottom()) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0216  */
    @Override // lh3, g5b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(pp9 pp9Var, ai9 ai9Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        wf2 wf2Var;
        zn1 zn1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        qh7 qh7Var;
        int i7;
        boolean a4;
        View view2 = pp9Var.a;
        if (view2 instanceof wf2) {
            wf2 wf2Var2 = (wf2) view2;
            translationX = i + ((int) wf2Var2.getAnimationOffsetX());
            i5 = wf2Var2.getTransitionParams().v2 != wf2Var2.getTopMediaOffset() ? (wf2Var2.getTransitionParams().v2 - wf2Var2.getTopMediaOffset()) + i2 : i2;
            wf2Var = wf2Var2;
            zn1Var = null;
        } else if (view2 instanceof zn1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            zn1Var = (zn1) view2;
            wf2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            wf2Var = null;
            zn1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (wf2Var != null) {
            float f7 = wf2Var.getPhotoImage().O0;
            float f8 = wf2Var.getPhotoImage().P0;
            float f9 = wf2Var.getPhotoImage().Q0;
            float f10 = wf2Var.getPhotoImage().R0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = wf2Var.getPhotoImage().a1[i9];
                i9++;
            }
            f3 = f7;
            f4 = f8;
            f2 = f10;
            f5 = f9;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        R(pp9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        zn1 zn1Var2 = zn1Var;
        xe2 xe2Var = new xe2(pp9Var, i8, translationY, i3, i4);
        if (wf2Var != null) {
            dg2 transitionParams = wf2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                wf2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = ai9Var instanceof we2;
            oo9 oo9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = wf2Var.getPhotoImage();
                view = view2;
                we2 we2Var = (we2) ai9Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || we2Var.h == f || we2Var.g == f) ? false : true;
                xe2Var.n = z3;
                if (z3) {
                    oo9Var.setClipChildren(false);
                    oo9Var.invalidate();
                    transitionParams.g0 = true;
                    if (wf2Var.getMessageObject().s4()) {
                        transitionParams.n0 = f3;
                        transitionParams.o0 = f4;
                        transitionParams.p0 = f5;
                        transitionParams.q0 = f11;
                        transitionParams.B0 = iArr;
                    } else {
                        transitionParams.n0 = photoImage.O0;
                        transitionParams.o0 = photoImage.P0;
                        transitionParams.p0 = photoImage.Q0;
                        transitionParams.q0 = photoImage.R0;
                        transitionParams.B0 = photoImage.a1;
                    }
                    transitionParams.C0 = false;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= 4) {
                            break;
                        }
                        if (iArr2[i13] != transitionParams.B0[i13]) {
                            transitionParams.C0 = true;
                            break;
                        }
                        i13++;
                    }
                    float f12 = transitionParams.n0;
                    float f13 = we2Var.e;
                    if (f12 == f13 && transitionParams.o0 == we2Var.f && transitionParams.q0 == we2Var.h && transitionParams.p0 == we2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        xe2Var.n = false;
                    } else {
                        xe2Var.o = f13;
                        xe2Var.p = we2Var.f;
                        xe2Var.q = we2Var.g;
                        xe2Var.r = we2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            ph7 ph7Var = currentMessagesGroup.m;
                            boolean z5 = ph7Var.o;
                            if (z4 != z5) {
                                ph7Var.n = z5 ? 1.0f : f;
                            }
                        }
                        if (transitionParams.C0) {
                            if (transitionParams.B0 == photoImage.a1) {
                                transitionParams.B0 = new int[4];
                                for (int i14 = 0; i14 < 4; i14++) {
                                    transitionParams.B0[i14] = photoImage.a1[i14];
                                }
                            }
                            photoImage.r0(iArr2);
                        }
                        wf2Var.K3(xe2Var.o, xe2Var.p, xe2Var.q, xe2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((a4 = wf2Var.getMessageObject().a4())) {
                        xe2Var.v = wf2Var.getBackgroundDrawableBottom() - rect.bottom;
                        xe2Var.u = wf2Var.getBackgroundDrawableTop() - rect.top;
                        if (wf2Var.g7 == transitionParams.F0) {
                            xe2Var.s = wf2Var.getBackgroundDrawableLeft() - rect.left;
                            xe2Var.t = wf2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (a4) {
                            xe2Var.s = wf2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            xe2Var.t = wf2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        xe2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -xe2Var.s;
                        transitionParams.i0 = -xe2Var.t;
                        transitionParams.k0 = -xe2Var.u;
                        transitionParams.j0 = -xe2Var.v;
                        oo9Var.setClipChildren(false);
                        oo9Var.invalidate();
                    } else {
                        xe2Var.v = wf2Var.getBackgroundDrawableBottom() - rect.bottom;
                        xe2Var.u = wf2Var.getBackgroundDrawableTop() - rect.top;
                        if (wf2Var.g7 == transitionParams.F0) {
                        }
                        xe2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -xe2Var.s;
                        transitionParams.i0 = -xe2Var.t;
                        transitionParams.k0 = -xe2Var.u;
                        transitionParams.j0 = -xe2Var.v;
                        oo9Var.setClipChildren(false);
                        oo9Var.invalidate();
                    }
                }
            } else {
                view = view2;
                i6 = i11;
            }
            if (currentMessagesGroup != null) {
                ArrayList arrayList = this.I;
                if (arrayList.contains(currentMessagesGroup)) {
                    arrayList.remove(currentMessagesGroup);
                    oo9 oo9Var2 = (oo9) view.getParent();
                    ph7 ph7Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < oo9Var2.getChildCount()) {
                        View childAt = oo9Var2.getChildAt(i15);
                        if (childAt instanceof wf2) {
                            wf2 wf2Var3 = (wf2) childAt;
                            if (wf2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !wf2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = wf2Var3.getBackgroundDrawableLeft() + wf2Var3.getLeft();
                                qh7Var = currentMessagesGroup;
                                int backgroundDrawableRight = wf2Var3.getBackgroundDrawableRight() + wf2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = wf2Var3.getBackgroundDrawableTop() + wf2Var3.getPaddingTop() + wf2Var3.getTop();
                                int backgroundDrawableBottom = wf2Var3.getBackgroundDrawableBottom() + wf2Var3.getPaddingTop() + wf2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (wf2Var3.getTransitionParams().w0 || ph7Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = qh7Var;
                            }
                        }
                        qh7Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = qh7Var;
                    }
                    ph7Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        xe2Var.j = false;
                        ph7Var2.j = false;
                    } else {
                        int i20 = (-i16) + ph7Var2.b;
                        xe2Var.f = i20;
                        int i21 = (-i17) + ph7Var2.d;
                        xe2Var.g = i21;
                        int i22 = (-i18) + ph7Var2.a;
                        xe2Var.h = i22;
                        int i23 = (-i19) + ph7Var2.c;
                        xe2Var.i = i23;
                        xe2Var.j = true;
                        ph7Var2.j = true;
                        ph7Var2.f = i20;
                        ph7Var2.h = i21;
                        ph7Var2.e = i22;
                        ph7Var2.g = i23;
                        ph7Var2.n = ph7Var2.o ? 1.0f : f;
                        oo9Var2.setClipChildren(false);
                        oo9Var2.invalidate();
                    }
                    ph7Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(wf2Var.getMessageObject().i1());
            HashMap hashMap = this.H;
            qh7 qh7Var2 = (qh7) hashMap.get(valueOf);
            if (qh7Var2 != null) {
                ph7 ph7Var3 = qh7Var2.m;
                hashMap.remove(Integer.valueOf(wf2Var.getMessageObject().i1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = wf2Var.getBackgroundDrawableLeft() + wf2Var.getLeft();
                    int backgroundDrawableRight2 = wf2Var.getBackgroundDrawableRight() + wf2Var.getLeft();
                    int backgroundDrawableTop2 = wf2Var.getBackgroundDrawableTop() + wf2Var.getPaddingTop() + wf2Var.getTop();
                    int backgroundDrawableBottom2 = wf2Var.getBackgroundDrawableBottom() + wf2Var.getPaddingTop() + wf2Var.getTop();
                    xe2Var.w = true;
                    transitionParams.x0 = true;
                    xe2Var.s = backgroundDrawableLeft2 - ph7Var3.a;
                    xe2Var.t = backgroundDrawableRight2 - ph7Var3.c;
                    xe2Var.u = backgroundDrawableTop2 - ph7Var3.b;
                    xe2Var.v = backgroundDrawableBottom2 - ph7Var3.d;
                    xe2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - wf2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-xe2Var.t) - wf2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-xe2Var.u) - wf2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-xe2Var.v) - wf2Var.getTranslationY());
                    transitionParams.D0 = true;
                    oo9Var.setClipChildren(false);
                    oo9Var.invalidate();
                } else {
                    ph7Var3.i = true;
                }
            }
            nh7 nh7Var = wf2Var.O;
            if (transitionParams.z0 != (wf2Var.I6 || wf2Var.M || (nh7Var != null && (nh7Var.l & 8) == 0 && wf2Var.N.i))) {
                z = true;
                xe2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            xe2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.N1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !xe2Var.n && !xe2Var.w && !xe2Var.j && !xe2Var.k && !xe2Var.l && !a) {
                v(pp9Var);
                return false;
            }
        } else if (zn1Var2 != null) {
            yn1 transitionParams2 = zn1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean z7 = transitionParams2.a && transitionParams2.d.d0.a();
            xe2Var.m = z7;
            if (z7) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !z7) {
                v(pp9Var);
                return false;
            }
        } else if (view2 instanceof ys0) {
            ((ys0) view2).setAnimating(true);
        } else if (view2 instanceof ufe) {
            ((ufe) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(pp9Var);
            return false;
        }
        this.r.add(xe2Var);
        F();
        return true;
    }

    @Override // lh3, g5b
    public final void s(pp9 pp9Var, ai9 ai9Var) {
        if (a41.a) {
            mk4.b("animate remove");
        }
        super.s(pp9Var, ai9Var);
        View view = pp9Var.a;
        if (ai9Var != null) {
            int i = ai9Var.c;
            int top = view.getTop();
            int left = view.getLeft() - ai9Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof wf2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            wf2 wf2Var = (wf2) view;
            if (left != 0) {
                wf2Var.setAnimationOffsetX(-left);
            }
            if (ai9Var instanceof we2) {
                we2 we2Var = (we2) ai9Var;
                wf2Var.K3(we2Var.e, we2Var.f, we2Var.g, we2Var.h);
            }
        }
    }
}
