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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class xe2 extends kh3 {
    public static final c93 V = new c93(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final qx1 F;
    public final pn9 G;
    public boolean N;
    public qo9 O;
    public ud2 P;
    public boolean Q;
    public final bqd R;
    public up1 T;
    public fo1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public xe2(qx1 qx1Var, pn9 pn9Var, bqd bqdVar) {
        this.R = bqdVar;
        this.F = qx1Var;
        this.G = pn9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    public static boolean V(qo9 qo9Var) {
        View view = qo9Var.a;
        if (!(view instanceof vf2)) {
            return false;
        }
        vf2 vf2Var = (vf2) view;
        return (vf2Var.getAdditionalPaddingHeight() <= 0 || vf2Var.getMessageObject() == null || vf2Var.getMessageObject().a4()) ? false : true;
    }

    @Override // kh3
    public final void B(ih3 ih3Var) {
        xe2 xe2Var;
        ih3 ih3Var2;
        qo9 qo9Var = ih3Var.a;
        View view = qo9Var == null ? null : qo9Var.a;
        qo9 qo9Var2 = ih3Var.b;
        View view2 = qo9Var2 != null ? qo9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(ih3Var.a);
            duration.translationX(ih3Var.e - ih3Var.c);
            duration.translationY(ih3Var.f - ih3Var.d);
            xe2Var = this;
            ih3Var2 = ih3Var;
            duration.alpha(0.0f).setListener(new ue2(xe2Var, ih3Var2, duration, view, (byte) 0)).start();
        } else {
            xe2Var = this;
            ih3Var2 = ih3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(ih3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new ue2(xe2Var, ih3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // kh3
    public final void C(qo9 qo9Var, jh3 jh3Var) {
        S(qo9Var, jh3Var, false);
    }

    @Override // kh3
    public final boolean J(ih3 ih3Var, qo9 qo9Var) {
        opd opdVar;
        if (z31.a) {
            lk4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(qo9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = qo9Var.a;
        if (this.K.contains(view) && (opdVar = (opd) this.U.run()) != null) {
            opdVar.a(view);
        }
        if (ih3Var.b == qo9Var) {
            ih3Var.b = null;
        } else {
            if (ih3Var.a != qo9Var) {
                return false;
            }
            ih3Var.a = null;
        }
        X(view);
        d(qo9Var);
        return true;
    }

    @Override // kh3
    public final long L() {
        return 0L;
    }

    @Override // kh3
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
    public final void S(final qo9 qo9Var, jh3 jh3Var, boolean z) {
        qo9 qo9Var2;
        cg2 cg2Var;
        int i;
        vf2 vf2Var;
        boolean z2;
        float f;
        boolean z3;
        final we2 we2Var;
        final vf2 vf2Var2;
        cg2 cg2Var2;
        final byte b;
        final cg2 cg2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = jh3Var.c;
        int i3 = jh3Var.e;
        View view = qo9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(qo9Var);
        final we2 we2Var2 = (we2) jh3Var;
        if (this.F != null) {
            if (view instanceof ys0) {
                ys0 ys0Var = (ys0) view;
                float translationY = ys0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new te2(this, ys0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof iee) {
                iee ieeVar = (iee) view;
                float translationY2 = ieeVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new te2(this, ieeVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            qo9Var2 = qo9Var;
            if (z) {
                c93 c93Var = this.o;
                if (c93Var != null) {
                    animatorSet.setInterpolator(c93Var);
                }
            } else {
                animatorSet.setInterpolator(c93.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new xs1(this, qo9Var2, i4, view));
            animatorSet.start();
            this.J.put(qo9Var2, animatorSet);
        }
        if (view instanceof vf2) {
            final vf2 vf2Var3 = (vf2) view;
            final cg2 transitionParams = vf2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(vf2Var3, vf2Var3.me, 0.0f));
            if (we2Var2.n) {
                vf2Var3.K3(we2Var2.o, we2Var2.p, we2Var2.q, we2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = vf2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : vf2Var3.getCurrentMessagesGroup().m.n;
                final float m2 = vf2Var3.getCurrentMessagesGroup() == null ? vf2Var3.m2() : vf2Var3.getCurrentMessagesGroup().c;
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
                        iArr[i5] = vf2Var3.getPhotoImage().a1[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: ne2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        we2 we2Var3 = we2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = we2Var3.o * f3;
                        cg2 cg2Var4 = transitionParams;
                        float f5 = (cg2Var4.n0 * floatValue) + f4;
                        float f6 = (cg2Var4.o0 * floatValue) + (we2Var3.p * f3);
                        float f7 = (cg2Var4.p0 * floatValue) + (we2Var3.q * f3);
                        float f8 = (cg2Var4.q0 * floatValue) + (we2Var3.r * f3);
                        boolean z5 = z4;
                        vf2 vf2Var4 = vf2Var3;
                        if (z5) {
                            float f9 = (m2 * floatValue) + (f2 * f3);
                            cg2Var4.v0 = f9;
                            if (vf2Var4.getCurrentMessagesGroup() != null) {
                                vf2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (cg2Var4.C0) {
                            ImageReceiver photoImage = vf2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = cg2Var4.B0;
                            photoImage.q0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        vf2Var4.K3(f5, f6, f7, f8);
                        qo9Var.a.invalidate();
                    }
                };
                cg2Var = transitionParams;
                vf2Var = vf2Var3;
                qo9Var2 = qo9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                cg2Var = transitionParams;
                i = 2;
                vf2Var = vf2Var3;
                qo9Var2 = qo9Var;
                z2 = false;
            }
            if (we2Var2.v == 0 && we2Var2.t == 0 && we2Var2.u == 0 && we2Var2.s == 0) {
                f = 0.0f;
                cg2Var.l0 = 0.0f;
                cg2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                pn9 pn9Var = this.G;
                pn9Var.setClipChildren(z2);
                pn9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = we2Var2.l;
                int i7 = we2Var2.s;
                if (z5) {
                    cg2Var.l0 = -i7;
                    cg2Var.m0 = -we2Var2.t;
                } else {
                    cg2Var.l0 = (-i7) - vf2Var.getAnimationOffsetX();
                    cg2Var.m0 = (-we2Var2.t) - vf2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new gm(we2Var2, cg2Var, vf2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            ch7 currentMessagesGroup = vf2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                we2Var2.j = z3;
            }
            if (we2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                cg2 cg2Var4 = cg2Var;
                final bh7 bh7Var = currentMessagesGroup.m;
                final pn9 pn9Var2 = (pn9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                cg2Var2 = cg2Var4;
                final float f4 = f;
                we2Var = we2Var2;
                vf2Var2 = vf2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: oe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        we2 we2Var3 = we2Var;
                        bh7 bh7Var2 = bh7.this;
                        bh7Var2.f = we2Var3.f * floatValue;
                        bh7Var2.h = we2Var3.g * floatValue;
                        bh7Var2.e = we2Var3.h * floatValue;
                        bh7Var2.g = we2Var3.i * floatValue;
                        if (z6) {
                            bh7Var2.n = jl4.z(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        pn9 pn9Var3 = pn9Var2;
                        if (pn9Var3 != null) {
                            pn9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new k01(bh7Var, (byte) 26));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                we2Var = we2Var2;
                vf2Var2 = vf2Var;
                cg2Var2 = cg2Var;
                b = 0;
            }
            if (we2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                cg2Var3 = cg2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        vf2 vf2Var4 = vf2Var2;
                        cg2 cg2Var5 = cg2Var3;
                        switch (b4) {
                            case 0:
                                cg2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                vf2Var4.invalidate();
                                break;
                            default:
                                cg2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                vf2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                cg2Var3 = cg2Var2;
            }
            if (we2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                cg2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        vf2 vf2Var4 = vf2Var2;
                        cg2 cg2Var5 = cg2Var3;
                        switch (b4) {
                            case 0:
                                cg2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                vf2Var4.invalidate();
                                break;
                            default:
                                cg2Var5.N1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                vf2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            qo9Var2 = qo9Var;
            if (view instanceof yn1) {
                yn1 yn1Var = (yn1) view;
                xn1 transitionParams2 = yn1Var.getTransitionParams();
                if (we2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new em(transitionParams2, yn1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new xs1(this, qo9Var2, i4, view));
        animatorSet.start();
        this.J.put(qo9Var2, animatorSet);
    }

    public final void T() {
        opd opdVar;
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
        if (this.K.isEmpty() || (opdVar = (opd) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = opdVar.c;
        if (opdVar.e) {
            return;
        }
        opdVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            npd npdVar = (npd) obj2;
            Runnable runnable = npdVar.d;
            if (runnable != null) {
                opd.b(runnable);
                npdVar.d = null;
            }
        }
        arrayList2.clear();
        mpd mpdVar = opdVar.a;
        if (mpdVar != null) {
            mpdVar.g();
        }
        Runnable runnable2 = opdVar.d;
        if (runnable2 != null) {
            opdVar.d = null;
            opd.b(runnable2);
        }
    }

    public final void U(ch7 ch7Var) {
        if (ch7Var == null) {
            return;
        }
        ArrayList arrayList = ch7Var.d;
        bh7 bh7Var = ch7Var.m;
        if (arrayList.size() == 0) {
            bh7Var.i = true;
            return;
        }
        if (bh7Var.b == 0 && bh7Var.d == 0 && bh7Var.a == 0 && bh7Var.c == 0) {
            pn9 pn9Var = this.G;
            int childCount = pn9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = pn9Var.getChildAt(i);
                if (childAt instanceof vf2) {
                    vf2 vf2Var = (vf2) childAt;
                    hh7 messageObject = vf2Var.getMessageObject();
                    if (vf2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        bh7Var.b = vf2Var.getBackgroundDrawableTop() + vf2Var.getPaddingTop() + vf2Var.getTop();
                        bh7Var.d = vf2Var.getBackgroundDrawableBottom() + vf2Var.getPaddingTop() + vf2Var.getTop();
                        bh7Var.a = vf2Var.getBackgroundDrawableLeft() + vf2Var.getLeft();
                        bh7Var.c = vf2Var.getBackgroundDrawableRight() + vf2Var.getLeft();
                        bh7Var.o = vf2Var.m2();
                        bh7Var.k = vf2Var.W2();
                        bh7Var.l = vf2Var.V2();
                        bh7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(ch7Var);
    }

    public abstract void W();

    public final void X(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof ys0;
        pn9 pn9Var = this.G;
        if (z) {
            int measuredHeight = (pn9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((ys0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof iee) {
            int measuredHeight2 = (pn9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((iee) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof vf2) {
            vf2 vf2Var = (vf2) view;
            vf2Var.getTransitionParams().e();
            vf2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof yn1)) {
                view.setTranslationX(0.0f);
                return;
            }
            xn1 transitionParams = ((yn1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void Y(up1 up1Var, fo1 fo1Var) {
        this.T = up1Var;
        this.U = fo1Var;
    }

    public final boolean Z(View view) {
        qo9 W;
        if (this.N || (W = this.G.W(view)) == null) {
            return false;
        }
        return this.q.contains(W) || this.y.contains(W);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005c A[LOOP:3: B:30:0x0056->B:32:0x005c, LOOP_END] */
    @Override // h4b, zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(qo9 qo9Var, bh9 bh9Var, bh9 bh9Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(qo9Var, bh9Var, bh9Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((qo9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (!V((qo9) arrayList.get(i3))) {
                    }
                }
                i = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    i += ((qo9) arrayList.get(i4)).a.getHeight();
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((qo9) arrayList.get(i5)).a.setTranslationY(i);
                }
            }
            i = 0;
            while (i5 < arrayList.size()) {
            }
        }
        return a;
    }

    public final boolean a0(View view) {
        qo9 W = this.G.W(view);
        if (W != null) {
            return this.p.contains(W) || this.A.contains(W);
        }
        return false;
    }

    @Override // kh3, zn9
    public final boolean c(qo9 qo9Var, List list) {
        return (qo9Var.a instanceof ys0) || super.c(qo9Var, list);
    }

    @Override // kh3, zn9
    public final void f(qo9 qo9Var) {
        opd opdVar;
        Animator animator = (Animator) this.J.remove(qo9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = qo9Var.a;
        if (this.K.contains(view) && (opdVar = (opd) this.U.run()) != null) {
            opdVar.a(view);
        }
        if (this.A.remove(qo9Var)) {
            view.setVisibility(0);
            d(qo9Var);
        }
        super.f(qo9Var);
        X(view);
    }

    @Override // kh3, zn9
    public void g() {
        if (z31.a) {
            lk4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ch7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        ud2 ud2Var = this.P;
        if (ud2Var != null) {
            ud2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            jh3 jh3Var = (jh3) arrayList2.get(size2);
            X(jh3Var.a.a);
            v(jh3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            qo9 qo9Var = (qo9) arrayList3.get(size3);
            X(qo9Var.a);
            d(qo9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            qo9 qo9Var2 = (qo9) arrayList4.get(size4);
            X(qo9Var2.a);
            u(qo9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((ih3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    jh3 jh3Var2 = (jh3) arrayList7.get(size7);
                    X(jh3Var2.a.a);
                    v(jh3Var2.a);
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
                    qo9 qo9Var3 = (qo9) arrayList9.get(size9);
                    X(qo9Var3.a);
                    u(qo9Var3);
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
                    I((ih3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                qo9 qo9Var4 = (qo9) arrayList12.remove(size12);
                qo9Var4.a.setVisibility(0);
                X(qo9Var4.a);
                d(qo9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // zn9
    public final long i() {
        return 250L;
    }

    @Override // zn9
    public final long j() {
        return 250L;
    }

    @Override // zn9
    public final bh9 l(no9 no9Var, qo9 qo9Var, int i, List list) {
        bh9 l = super.l(no9Var, qo9Var, i, list);
        View view = qo9Var.a;
        if (!(view instanceof vf2)) {
            return l;
        }
        ve2 ve2Var = new ve2((byte) 4);
        ve2Var.b = l.b;
        ve2Var.c = l.c;
        cg2 transitionParams = ((vf2) view).getTransitionParams();
        ve2Var.e = transitionParams.b;
        ve2Var.f = transitionParams.c;
        ve2Var.g = transitionParams.d;
        ve2Var.h = transitionParams.e;
        return ve2Var;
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
    @Override // kh3, zn9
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
        fo1 fo1Var;
        int i5;
        ArrayList arrayList6;
        ch7 currentMessagesGroup;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList7;
        hh7 messageObject;
        up1 up1Var;
        int i6;
        int i7;
        boolean z12;
        qx1 qx1Var;
        Runnable runnable;
        hj7 hj7Var;
        int i8;
        xe2 xe2Var = this;
        ArrayList arrayList8 = xe2Var.p;
        boolean isEmpty = arrayList8.isEmpty();
        ArrayList arrayList9 = xe2Var.r;
        boolean isEmpty2 = arrayList9.isEmpty();
        ArrayList arrayList10 = xe2Var.s;
        boolean isEmpty3 = arrayList10.isEmpty();
        ArrayList arrayList11 = xe2Var.q;
        boolean isEmpty4 = arrayList11.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z13 = xe2Var.N;
        pn9 pn9Var = xe2Var.G;
        if (z13) {
            z = false;
            for (0; i8 < arrayList11.size(); i8 + 1) {
                if (xe2Var.Q) {
                    i8 = ((qo9) arrayList11.get(i8)).c() != (pn9Var.getAdapter() == null ? 0 : pn9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((qo9) arrayList11.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
            for (int i9 = 0; i9 < arrayList11.size(); i9++) {
                if (!V((qo9) arrayList11.get(i9))) {
                }
            }
            xe2Var.W();
            ArrayList arrayList12 = xe2Var.y;
            float f = 1.0f;
            if (z) {
                boolean isEmpty5 = arrayList8.isEmpty();
                boolean isEmpty6 = arrayList9.isEmpty();
                boolean isEmpty7 = arrayList10.isEmpty();
                boolean isEmpty8 = arrayList11.isEmpty();
                if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                    boolean z14 = (xe2Var.U == null || (up1Var = xe2Var.T) == null || !((Boolean) up1Var.run()).booleanValue()) ? false : true;
                    ArrayList arrayList13 = xe2Var.K;
                    ArrayList arrayList14 = xe2Var.A;
                    ArrayList arrayList15 = arrayList13;
                    ArrayList arrayList16 = xe2Var.S;
                    if (z14) {
                        boolean z15 = true;
                        int i10 = 0;
                        LongSparseArray longSparseArray = null;
                        while (i10 < arrayList8.size()) {
                            qo9 qo9Var = (qo9) arrayList8.get(i10);
                            if (arrayList16.contains(qo9Var)) {
                                z9 = isEmpty6;
                                View view = qo9Var.a;
                                z10 = isEmpty7;
                                if ((view instanceof vf2) && ((vf2) view).getCurrentMessagesGroup() != null && (messageObject = ((vf2) qo9Var.a).getMessageObject()) != null && messageObject.g1() != 0) {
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
                                    arrayList16.remove(qo9Var);
                                    arrayList8.remove(i10);
                                    i10--;
                                    arrayList17.add(qo9Var);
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
                                    View view2 = ((qo9) arrayList19.get(0)).a;
                                    if (!(view2 instanceof vf2) || (currentMessagesGroup = ((vf2) view2).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                        if (z31.a) {
                                            lk4.b("animate remove group impl with thanos");
                                        }
                                        arrayList14.addAll(arrayList19);
                                        opd opdVar = (opd) xe2Var.U.run();
                                        for (int i12 = 0; i12 < arrayList19.size(); i12++) {
                                        }
                                        ArrayList arrayList20 = new ArrayList();
                                        i5 = i11;
                                        for (int i13 = 0; i13 < arrayList19.size(); i13++) {
                                            arrayList20.add(((qo9) arrayList19.get(i13)).a);
                                        }
                                        cr1 cr1Var = new cr1(xe2Var, arrayList20, arrayList19, (byte) 17);
                                        mpd mpdVar = opdVar.a;
                                        if (mpdVar != null) {
                                            mpdVar.d(arrayList20, cr1Var);
                                            Choreographer.getInstance().postFrameCallback(opdVar.b);
                                        } else {
                                            opdVar.c.add(new npd(arrayList20, cr1Var));
                                        }
                                        arrayList6 = arrayList15;
                                        arrayList6.add((View) arrayList20.get(0));
                                        pn9Var.I0();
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
                                hashMap = xe2Var.J;
                                if (i < size) {
                                    break;
                                }
                                Object obj = arrayList8.get(i);
                                int i14 = i + 1;
                                qo9 qo9Var2 = (qo9) obj;
                                boolean z17 = (arrayList16.remove(qo9Var2) && z14) ? b : false;
                                if (z31.a) {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                    lk4.b("animate remove impl ".concat(z17 ? " with thanos" : ""));
                                } else {
                                    arrayList3 = arrayList8;
                                    i3 = i14;
                                }
                                View view3 = qo9Var2.a;
                                arrayList14.add(qo9Var2);
                                if (!z17 || (fo1Var = xe2Var.U) == null) {
                                    z8 = z5;
                                    Property property = View.ALPHA;
                                    arrayList4 = arrayList2;
                                    float[] fArr = new float[2];
                                    fArr[0] = view3.getAlpha();
                                    fArr[b] = 0.0f;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, fArr);
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                    ofFloat.setDuration(xe2Var.d);
                                    ofFloat.addListener(new se2(xe2Var, view3, qo9Var2));
                                    hashMap.put(qo9Var2, ofFloat);
                                    ofFloat.start();
                                } else {
                                    opd opdVar2 = (opd) fo1Var.run();
                                    z8 = z5;
                                    cr1 cr1Var2 = new cr1(xe2Var, view3, qo9Var2, (byte) 18);
                                    mpd mpdVar2 = opdVar2.a;
                                    if (mpdVar2 != null) {
                                        mpdVar2.b(1.0f, view3, cr1Var2);
                                        Choreographer.getInstance().postFrameCallback(opdVar2.b);
                                    } else {
                                        opdVar2.c.add(new npd(view3, cr1Var2));
                                    }
                                    arrayList2.add(view3);
                                    arrayList4 = arrayList2;
                                    i4 = size;
                                    arrayList5 = arrayList14;
                                }
                                pn9Var.I0();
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
                                xe2Var.u.add(arrayList21);
                                arrayList9.clear();
                                q6 q6Var = new q6(xe2Var, arrayList21, z16, b);
                                if (!xe2Var.C || isEmpty5) {
                                    q6Var.run();
                                } else {
                                    View view4 = ((jh3) arrayList21.get(0)).a.a;
                                    WeakHashMap weakHashMap = dme.a;
                                    view4.postOnAnimationDelayed(q6Var, 0L);
                                }
                            }
                            if (!z3) {
                                ArrayList arrayList22 = new ArrayList();
                                arrayList22.addAll(arrayList10);
                                xe2Var.v.add(arrayList22);
                                arrayList10.clear();
                                dwf dwfVar = new dwf(xe2Var, arrayList22, false, (byte) 4);
                                if (!xe2Var.C || isEmpty5) {
                                    dwfVar.run();
                                } else {
                                    View view5 = ((ih3) arrayList22.get(0)).a.a;
                                    WeakHashMap weakHashMap2 = dme.a;
                                    view5.postOnAnimationDelayed(dwfVar, 0L);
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
                                    qo9 qo9Var3 = (qo9) arrayList23.get(i15);
                                    if (z31.a) {
                                        lk4.b("animate add impl");
                                    }
                                    View view6 = qo9Var3.a;
                                    ArrayList arrayList24 = arrayList;
                                    arrayList24.add(qo9Var3);
                                    if (qo9Var3 == xe2Var.O) {
                                        view6.setAlpha(1.0f);
                                    }
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    if (view6 instanceof vf2) {
                                        vf2 vf2Var = (vf2) view6;
                                        if (vf2Var.getAnimationOffsetX() != 0.0f) {
                                            animatorSet.playTogether(ObjectAnimator.ofFloat(vf2Var, vf2Var.me, vf2Var.getAnimationOffsetX(), 0.0f));
                                        }
                                        vf2Var.setPivotX(((vf2Var.getBackgroundDrawableRight() - vf2Var.getBackgroundDrawableLeft()) / 2.0f) + vf2Var.getBackgroundDrawableLeft());
                                        view6.animate().translationY(0.0f).setDuration(xe2Var.c).start();
                                    } else {
                                        view6.animate().translationX(0.0f).translationY(0.0f).setDuration(xe2Var.c).start();
                                    }
                                    boolean z18 = !V(qo9Var3);
                                    long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view6.getBottom() / pn9Var.getMeasuredHeight()))) * 100.0f);
                                    if (!(view6 instanceof vf2)) {
                                        i2 = size2;
                                    } else if (qo9Var3 == xe2Var.O) {
                                        ud2 ud2Var = xe2Var.P;
                                        if (ud2Var != null) {
                                            ud2Var.h.setAlpha(0.0f);
                                        }
                                        pn9Var.setClipChildren(false);
                                        final vf2 vf2Var2 = (vf2) view6;
                                        View view7 = (View) xe2Var.P.getParent();
                                        float x = view7.getX() + xe2Var.P.getX() + xe2Var.P.h.getX();
                                        float y = view7.getY() + xe2Var.P.getY() + xe2Var.P.h.getY();
                                        float x2 = vf2Var2.getX() + pn9Var.getX() + vf2Var2.getPhotoImage().O0;
                                        float y2 = vf2Var2.getY() + pn9Var.getY() + vf2Var2.getPhotoImage().P0;
                                        final float width = xe2Var.P.h.getWidth();
                                        final float height = xe2Var.P.h.getHeight();
                                        final float f2 = vf2Var2.getPhotoImage().Q0;
                                        final float f3 = vf2Var2.getPhotoImage().R0;
                                        final float f4 = x - x2;
                                        final float f5 = y - y2;
                                        final float f6 = vf2Var2.getPhotoImage().O0;
                                        final float f7 = vf2Var2.getPhotoImage().P0;
                                        vf2Var2.getTransitionParams().g0 = true;
                                        vf2Var2.getTransitionParams().M1 = true;
                                        vf2Var2.getPhotoImage().h0(f6 + f4, f6 + f5, width, height);
                                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qe2
                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                vf2 vf2Var3 = vf2.this;
                                                vf2Var3.getTransitionParams().N1 = floatValue;
                                                if (vf2Var3.getTransitionParams().N1 > 1.0f) {
                                                    vf2Var3.getTransitionParams().N1 = 1.0f;
                                                }
                                                float f8 = 1.0f - floatValue;
                                                vf2Var3.getPhotoImage().h0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                                vf2Var3.invalidate();
                                            }
                                        });
                                        i2 = size2;
                                        xe2Var = this;
                                        ofFloat2.addListener(new re2(xe2Var, vf2Var2, f6, f7, f2, f3));
                                        animatorSet.play(ofFloat2);
                                        max = max;
                                        z18 = false;
                                    } else {
                                        i2 = size2;
                                        ch7 currentMessagesGroup2 = ((vf2) view6).getCurrentMessagesGroup();
                                        if (currentMessagesGroup2 != null) {
                                            Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                            HashMap hashMap2 = xe2Var.M;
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
                                    if (qo9Var3 == xe2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new se2(xe2Var, qo9Var3, view6));
                                    hashMap.put(qo9Var3, animatorSet);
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
                        hashMap = xe2Var.J;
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
                        View view8 = ((qo9) arrayList11.get(i6)).a;
                        if (view8 instanceof vf2) {
                            vf2 vf2Var3 = (vf2) view8;
                            i6 = (vf2Var3.getCurrentPosition() != null && (vf2Var3.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                        }
                        i17 += ((qo9) arrayList11.get(i6)).a.getHeight();
                    }
                    int size3 = arrayList8.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj2 = arrayList8.get(i18);
                        i18++;
                        xe2Var.D((qo9) obj2);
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
                            jh3 jh3Var = (jh3) obj3;
                            xe2Var.S(jh3Var.a, jh3Var, false);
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
                            qo9 qo9Var4 = (qo9) arrayList26.get(i20);
                            View view9 = qo9Var4.a;
                            ViewPropertyAnimator animate = view9.animate();
                            arrayList12.add(qo9Var4);
                            view9.setTranslationY(i17);
                            View view10 = qo9Var4.a;
                            view10.setScaleX(f);
                            view10.setScaleY(f);
                            vf2 vf2Var4 = view10 instanceof vf2 ? (vf2) view10 : null;
                            if (vf2Var4 == null || !vf2Var4.getTransitionParams().y0) {
                                view10.setAlpha(f);
                            }
                            qx1 qx1Var2 = xe2Var.F;
                            if (qx1Var2 != null) {
                                ArrayList arrayList27 = qx1Var2.P4;
                                if (vf2Var4 != null && arrayList27.contains(vf2Var4.getMessageObject())) {
                                    arrayList27.remove(vf2Var4.getMessageObject());
                                    du1 du1Var = qx1Var2.e0;
                                    if (du1Var.j0 == null || !((hj7Var = du1Var.P0) == null || hj7Var.x0)) {
                                        i7 = size5;
                                    } else {
                                        i7 = size5;
                                        if (System.currentTimeMillis() - du1Var.Q0 > 300) {
                                            z12 = true;
                                            du1Var.Q0 = -1L;
                                            if (z12) {
                                                if (hh7.d5(vf2Var4.getMessageObject().k)) {
                                                    if (Math.abs(view9.getTranslationY()) < view9.getMeasuredHeight() * 3.0f) {
                                                        new dte(vf2Var4, qx1Var2.e0, xe2Var.G, qx1Var2.va, xe2Var.R).f.start();
                                                    }
                                                } else if (pwa.o() != 0 && Math.abs(view9.getTranslationY()) < pn9Var.getMeasuredHeight()) {
                                                    qx1Var = qx1Var2;
                                                    ValueAnimator valueAnimator = new qnd(vf2Var4, qx1Var2, xe2Var.G, qx1Var2.va, xe2Var.R).d;
                                                    if (valueAnimator != null) {
                                                        valueAnimator.start();
                                                    }
                                                    du1 du1Var2 = qx1Var.e0;
                                                    runnable = du1Var2.j0;
                                                    if (runnable != null) {
                                                        an.r(runnable);
                                                        du1Var2.k0 = true;
                                                        du1Var2.j0.run();
                                                        du1Var2.j0 = null;
                                                    }
                                                }
                                                qx1Var = qx1Var2;
                                                du1 du1Var22 = qx1Var.e0;
                                                runnable = du1Var22.j0;
                                                if (runnable != null) {
                                                }
                                            }
                                            animate.translationY(0.0f).setDuration(250L).setInterpolator(xe2Var.o).setListener(new x32(xe2Var, qo9Var4, view9, animate, (byte) 1)).start();
                                            i17 = i17;
                                            i20 = i21;
                                            f = 1.0f;
                                        }
                                    }
                                    z12 = false;
                                    du1Var.Q0 = -1L;
                                    if (z12) {
                                    }
                                    animate.translationY(0.0f).setDuration(250L).setInterpolator(xe2Var.o).setListener(new x32(xe2Var, qo9Var4, view9, animate, (byte) 1)).start();
                                    i17 = i17;
                                    i20 = i21;
                                    f = 1.0f;
                                }
                            }
                            i7 = size5;
                            animate.translationY(0.0f).setDuration(250L).setInterpolator(xe2Var.o).setListener(new x32(xe2Var, qo9Var4, view9, animate, (byte) 1)).start();
                            i17 = i17;
                            i20 = i21;
                            f = 1.0f;
                        }
                        arrayList26.clear();
                    }
                }
            }
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat3.addUpdateListener(new uu1(xe2Var, (byte) 9));
            ofFloat3.setDuration(xe2Var.d + 250);
            ofFloat3.start();
        }
        z = false;
        xe2Var.W();
        ArrayList arrayList122 = xe2Var.y;
        float f8 = 1.0f;
        if (z) {
        }
        ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat32.addUpdateListener(new uu1(xe2Var, (byte) 9));
        ofFloat32.setDuration(xe2Var.d + 250);
        ofFloat32.start();
    }

    @Override // kh3, h4b
    public final void p(qo9 qo9Var) {
        R(qo9Var);
        View view = qo9Var.a;
        view.setAlpha(0.0f);
        if (V(qo9Var)) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        } else if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof vf2) {
            ((vf2) view).getTransitionParams().i = true;
        }
        this.q.add(qo9Var);
    }

    @Override // kh3, h4b
    public final boolean q(qo9 qo9Var, qo9 qo9Var2, bh9 bh9Var, int i, int i2, int i3, int i4) {
        if (qo9Var == qo9Var2) {
            return r(qo9Var, bh9Var, i, i2, i3, i4);
        }
        View view = qo9Var.a;
        float animationOffsetX = view instanceof vf2 ? ((vf2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(qo9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof vf2) {
            ((vf2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = qo9Var2.a;
        R(qo9Var2);
        if (view2 instanceof vf2) {
            ((vf2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new ih3(qo9Var, qo9Var2, i, i2, i3, i4));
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
    @Override // kh3, h4b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(qo9 qo9Var, bh9 bh9Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        vf2 vf2Var;
        yn1 yn1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        ch7 ch7Var;
        int i7;
        boolean a4;
        View view2 = qo9Var.a;
        if (view2 instanceof vf2) {
            vf2 vf2Var2 = (vf2) view2;
            translationX = i + ((int) vf2Var2.getAnimationOffsetX());
            i5 = vf2Var2.getTransitionParams().v2 != vf2Var2.getTopMediaOffset() ? (vf2Var2.getTransitionParams().v2 - vf2Var2.getTopMediaOffset()) + i2 : i2;
            vf2Var = vf2Var2;
            yn1Var = null;
        } else if (view2 instanceof yn1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            yn1Var = (yn1) view2;
            vf2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            vf2Var = null;
            yn1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (vf2Var != null) {
            float f7 = vf2Var.getPhotoImage().O0;
            float f8 = vf2Var.getPhotoImage().P0;
            float f9 = vf2Var.getPhotoImage().Q0;
            float f10 = vf2Var.getPhotoImage().R0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = vf2Var.getPhotoImage().a1[i9];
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
        R(qo9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        yn1 yn1Var2 = yn1Var;
        we2 we2Var = new we2(qo9Var, i8, translationY, i3, i4);
        if (vf2Var != null) {
            cg2 transitionParams = vf2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            ch7 currentMessagesGroup = vf2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                vf2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = bh9Var instanceof ve2;
            pn9 pn9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = vf2Var.getPhotoImage();
                view = view2;
                ve2 ve2Var = (ve2) bh9Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || ve2Var.h == f || ve2Var.g == f) ? false : true;
                we2Var.n = z3;
                if (z3) {
                    pn9Var.setClipChildren(false);
                    pn9Var.invalidate();
                    transitionParams.g0 = true;
                    if (vf2Var.getMessageObject().s4()) {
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
                    float f13 = ve2Var.e;
                    if (f12 == f13 && transitionParams.o0 == ve2Var.f && transitionParams.q0 == ve2Var.h && transitionParams.p0 == ve2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        we2Var.n = false;
                    } else {
                        we2Var.o = f13;
                        we2Var.p = ve2Var.f;
                        we2Var.q = ve2Var.g;
                        we2Var.r = ve2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            bh7 bh7Var = currentMessagesGroup.m;
                            boolean z5 = bh7Var.o;
                            if (z4 != z5) {
                                bh7Var.n = z5 ? 1.0f : f;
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
                        vf2Var.K3(we2Var.o, we2Var.p, we2Var.q, we2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((a4 = vf2Var.getMessageObject().a4())) {
                        we2Var.v = vf2Var.getBackgroundDrawableBottom() - rect.bottom;
                        we2Var.u = vf2Var.getBackgroundDrawableTop() - rect.top;
                        if (vf2Var.g7 == transitionParams.F0) {
                            we2Var.s = vf2Var.getBackgroundDrawableLeft() - rect.left;
                            we2Var.t = vf2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (a4) {
                            we2Var.s = vf2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            we2Var.t = vf2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        we2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -we2Var.s;
                        transitionParams.i0 = -we2Var.t;
                        transitionParams.k0 = -we2Var.u;
                        transitionParams.j0 = -we2Var.v;
                        pn9Var.setClipChildren(false);
                        pn9Var.invalidate();
                    } else {
                        we2Var.v = vf2Var.getBackgroundDrawableBottom() - rect.bottom;
                        we2Var.u = vf2Var.getBackgroundDrawableTop() - rect.top;
                        if (vf2Var.g7 == transitionParams.F0) {
                        }
                        we2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -we2Var.s;
                        transitionParams.i0 = -we2Var.t;
                        transitionParams.k0 = -we2Var.u;
                        transitionParams.j0 = -we2Var.v;
                        pn9Var.setClipChildren(false);
                        pn9Var.invalidate();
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
                    pn9 pn9Var2 = (pn9) view.getParent();
                    bh7 bh7Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < pn9Var2.getChildCount()) {
                        View childAt = pn9Var2.getChildAt(i15);
                        if (childAt instanceof vf2) {
                            vf2 vf2Var3 = (vf2) childAt;
                            if (vf2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !vf2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = vf2Var3.getBackgroundDrawableLeft() + vf2Var3.getLeft();
                                ch7Var = currentMessagesGroup;
                                int backgroundDrawableRight = vf2Var3.getBackgroundDrawableRight() + vf2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = vf2Var3.getBackgroundDrawableTop() + vf2Var3.getPaddingTop() + vf2Var3.getTop();
                                int backgroundDrawableBottom = vf2Var3.getBackgroundDrawableBottom() + vf2Var3.getPaddingTop() + vf2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (vf2Var3.getTransitionParams().w0 || bh7Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = ch7Var;
                            }
                        }
                        ch7Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = ch7Var;
                    }
                    bh7Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        we2Var.j = false;
                        bh7Var2.j = false;
                    } else {
                        int i20 = (-i16) + bh7Var2.b;
                        we2Var.f = i20;
                        int i21 = (-i17) + bh7Var2.d;
                        we2Var.g = i21;
                        int i22 = (-i18) + bh7Var2.a;
                        we2Var.h = i22;
                        int i23 = (-i19) + bh7Var2.c;
                        we2Var.i = i23;
                        we2Var.j = true;
                        bh7Var2.j = true;
                        bh7Var2.f = i20;
                        bh7Var2.h = i21;
                        bh7Var2.e = i22;
                        bh7Var2.g = i23;
                        bh7Var2.n = bh7Var2.o ? 1.0f : f;
                        pn9Var2.setClipChildren(false);
                        pn9Var2.invalidate();
                    }
                    bh7Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(vf2Var.getMessageObject().i1());
            HashMap hashMap = this.H;
            ch7 ch7Var2 = (ch7) hashMap.get(valueOf);
            if (ch7Var2 != null) {
                bh7 bh7Var3 = ch7Var2.m;
                hashMap.remove(Integer.valueOf(vf2Var.getMessageObject().i1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = vf2Var.getBackgroundDrawableLeft() + vf2Var.getLeft();
                    int backgroundDrawableRight2 = vf2Var.getBackgroundDrawableRight() + vf2Var.getLeft();
                    int backgroundDrawableTop2 = vf2Var.getBackgroundDrawableTop() + vf2Var.getPaddingTop() + vf2Var.getTop();
                    int backgroundDrawableBottom2 = vf2Var.getBackgroundDrawableBottom() + vf2Var.getPaddingTop() + vf2Var.getTop();
                    we2Var.w = true;
                    transitionParams.x0 = true;
                    we2Var.s = backgroundDrawableLeft2 - bh7Var3.a;
                    we2Var.t = backgroundDrawableRight2 - bh7Var3.c;
                    we2Var.u = backgroundDrawableTop2 - bh7Var3.b;
                    we2Var.v = backgroundDrawableBottom2 - bh7Var3.d;
                    we2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - vf2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-we2Var.t) - vf2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-we2Var.u) - vf2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-we2Var.v) - vf2Var.getTranslationY());
                    transitionParams.D0 = true;
                    pn9Var.setClipChildren(false);
                    pn9Var.invalidate();
                } else {
                    bh7Var3.i = true;
                }
            }
            zg7 zg7Var = vf2Var.O;
            if (transitionParams.z0 != (vf2Var.I6 || vf2Var.M || (zg7Var != null && (zg7Var.l & 8) == 0 && vf2Var.N.i))) {
                z = true;
                we2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            we2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.N1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !we2Var.n && !we2Var.w && !we2Var.j && !we2Var.k && !we2Var.l && !a) {
                v(qo9Var);
                return false;
            }
        } else if (yn1Var2 != null) {
            xn1 transitionParams2 = yn1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean z7 = transitionParams2.a && transitionParams2.d.d0.a();
            we2Var.m = z7;
            if (z7) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !z7) {
                v(qo9Var);
                return false;
            }
        } else if (view2 instanceof ys0) {
            ((ys0) view2).setAnimating(true);
        } else if (view2 instanceof iee) {
            ((iee) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(qo9Var);
            return false;
        }
        this.r.add(we2Var);
        F();
        return true;
    }

    @Override // kh3, h4b
    public final void s(qo9 qo9Var, bh9 bh9Var) {
        if (z31.a) {
            lk4.b("animate remove");
        }
        super.s(qo9Var, bh9Var);
        View view = qo9Var.a;
        if (bh9Var != null) {
            int i = bh9Var.c;
            int top = view.getTop();
            int left = view.getLeft() - bh9Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof vf2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            vf2 vf2Var = (vf2) view;
            if (left != 0) {
                vf2Var.setAnimationOffsetX(-left);
            }
            if (bh9Var instanceof ve2) {
                ve2 ve2Var = (ve2) bh9Var;
                vf2Var.K3(ve2Var.e, ve2Var.f, ve2Var.g, ve2Var.h);
            }
        }
    }
}
