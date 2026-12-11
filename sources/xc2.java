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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class xc2 extends he3 {
    public static final r63 V = new r63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final hw1 F;
    public final ye9 G;
    public boolean N;
    public zf9 O;
    public vb2 P;
    public boolean Q;
    public final ewb R;
    public jo1 T;
    public um1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public xc2(hw1 hw1Var, ye9 ye9Var, ewb ewbVar) {
        this.R = ewbVar;
        this.F = hw1Var;
        this.G = ye9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override // he3
    public final void B(fe3 fe3Var) {
        xc2 xc2Var;
        fe3 fe3Var2;
        zf9 zf9Var = fe3Var.a;
        View view = zf9Var == null ? null : zf9Var.a;
        zf9 zf9Var2 = fe3Var.b;
        View view2 = zf9Var2 != null ? zf9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(fe3Var.a);
            duration.translationX(fe3Var.e - fe3Var.c);
            duration.translationY(fe3Var.f - fe3Var.d);
            xc2Var = this;
            fe3Var2 = fe3Var;
            duration.alpha(0.0f).setListener(new uc2(xc2Var, fe3Var2, duration, view, (byte) 0)).start();
        } else {
            xc2Var = this;
            fe3Var2 = fe3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(fe3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new uc2(xc2Var, fe3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // he3
    public final void C(zf9 zf9Var, ge3 ge3Var) {
        S(zf9Var, ge3Var, false);
    }

    @Override // he3
    public final boolean J(fe3 fe3Var, zf9 zf9Var) {
        rvb rvbVar;
        if (o21.a) {
            lf4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(zf9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = zf9Var.a;
        if (this.K.contains(view) && (rvbVar = (rvb) this.U.run()) != null) {
            rvbVar.a(view);
        }
        if (fe3Var.b == zf9Var) {
            fe3Var.b = null;
        } else {
            if (fe3Var.a != zf9Var) {
                return false;
            }
            fe3Var.a = null;
        }
        W(view);
        d(zf9Var);
        return true;
    }

    @Override // he3
    public final long L() {
        return 0L;
    }

    @Override // he3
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
    public final void S(final zf9 zf9Var, ge3 ge3Var, boolean z) {
        zf9 zf9Var2;
        ae2 ae2Var;
        int i;
        td2 td2Var;
        boolean z2;
        float f;
        boolean z3;
        final wc2 wc2Var;
        final td2 td2Var2;
        ae2 ae2Var2;
        final byte b;
        final ae2 ae2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = ge3Var.c;
        int i3 = ge3Var.e;
        View view = zf9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(zf9Var);
        final wc2 wc2Var2 = (wc2) ge3Var;
        if (this.F != null) {
            if (view instanceof nr0) {
                nr0 nr0Var = (nr0) view;
                float translationY = nr0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new tc2(this, nr0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof mjc) {
                mjc mjcVar = (mjc) view;
                float translationY2 = mjcVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new tc2(this, mjcVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            zf9Var2 = zf9Var;
            if (z) {
                r63 r63Var = this.o;
                if (r63Var != null) {
                    animatorSet.setInterpolator(r63Var);
                }
            } else {
                animatorSet.setInterpolator(r63.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new or1(this, zf9Var2, i4, view));
            animatorSet.start();
            this.J.put(zf9Var2, animatorSet);
        }
        if (view instanceof td2) {
            final td2 td2Var3 = (td2) view;
            final ae2 transitionParams = td2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(td2Var3, td2Var3.Kd, 0.0f));
            if (wc2Var2.n) {
                td2Var3.y3(wc2Var2.o, wc2Var2.p, wc2Var2.q, wc2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = td2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : td2Var3.getCurrentMessagesGroup().m.n;
                final float h2 = td2Var3.getCurrentMessagesGroup() == null ? td2Var3.h2() : td2Var3.getCurrentMessagesGroup().c;
                if (f2 != h2) {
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
                        iArr[i5] = td2Var3.getPhotoImage().X0[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: nc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        wc2 wc2Var3 = wc2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = wc2Var3.o * f3;
                        ae2 ae2Var4 = transitionParams;
                        float f5 = (ae2Var4.n0 * floatValue) + f4;
                        float f6 = (ae2Var4.o0 * floatValue) + (wc2Var3.p * f3);
                        float f7 = (ae2Var4.p0 * floatValue) + (wc2Var3.q * f3);
                        float f8 = (ae2Var4.q0 * floatValue) + (wc2Var3.r * f3);
                        boolean z5 = z4;
                        td2 td2Var4 = td2Var3;
                        if (z5) {
                            float f9 = (h2 * floatValue) + (f2 * f3);
                            ae2Var4.v0 = f9;
                            if (td2Var4.getCurrentMessagesGroup() != null) {
                                td2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (ae2Var4.C0) {
                            ImageReceiver photoImage = td2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = ae2Var4.B0;
                            photoImage.r0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        td2Var4.y3(f5, f6, f7, f8);
                        zf9Var.a.invalidate();
                    }
                };
                ae2Var = transitionParams;
                td2Var = td2Var3;
                zf9Var2 = zf9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                ae2Var = transitionParams;
                i = 2;
                td2Var = td2Var3;
                zf9Var2 = zf9Var;
                z2 = false;
            }
            if (wc2Var2.v == 0 && wc2Var2.t == 0 && wc2Var2.u == 0 && wc2Var2.s == 0) {
                f = 0.0f;
                ae2Var.l0 = 0.0f;
                ae2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                ye9 ye9Var = this.G;
                ye9Var.setClipChildren(z2);
                ye9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = wc2Var2.l;
                int i7 = wc2Var2.s;
                if (z5) {
                    ae2Var.l0 = -i7;
                    ae2Var.m0 = -wc2Var2.t;
                } else {
                    ae2Var.l0 = (-i7) - td2Var.getAnimationOffsetX();
                    ae2Var.m0 = (-wc2Var2.t) - td2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new gl(wc2Var2, ae2Var, td2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            x97 currentMessagesGroup = td2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                wc2Var2.j = z3;
            }
            if (wc2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                ae2 ae2Var4 = ae2Var;
                final w97 w97Var = currentMessagesGroup.m;
                final ye9 ye9Var2 = (ye9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                ae2Var2 = ae2Var4;
                final float f4 = f;
                wc2Var = wc2Var2;
                td2Var2 = td2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: oc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        wc2 wc2Var3 = wc2Var;
                        w97 w97Var2 = w97.this;
                        w97Var2.f = wc2Var3.f * floatValue;
                        w97Var2.h = wc2Var3.g * floatValue;
                        w97Var2.e = wc2Var3.h * floatValue;
                        w97Var2.g = wc2Var3.i * floatValue;
                        if (z6) {
                            w97Var2.n = ah4.A(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        ye9 ye9Var3 = ye9Var2;
                        if (ye9Var3 != null) {
                            ye9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new l91((Object) w97Var, (byte) 23));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                wc2Var = wc2Var2;
                td2Var2 = td2Var;
                ae2Var2 = ae2Var;
                b = 0;
            }
            if (wc2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                ae2Var3 = ae2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        td2 td2Var4 = td2Var2;
                        ae2 ae2Var5 = ae2Var3;
                        switch (b4) {
                            case 0:
                                ae2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                td2Var4.invalidate();
                                break;
                            default:
                                ae2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                td2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                ae2Var3 = ae2Var2;
            }
            if (wc2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                ae2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        td2 td2Var4 = td2Var2;
                        ae2 ae2Var5 = ae2Var3;
                        switch (b4) {
                            case 0:
                                ae2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                td2Var4.invalidate();
                                break;
                            default:
                                ae2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                td2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            zf9Var2 = zf9Var;
            if (view instanceof mm1) {
                mm1 mm1Var = (mm1) view;
                lm1 transitionParams2 = mm1Var.getTransitionParams();
                if (wc2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new el(transitionParams2, mm1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new or1(this, zf9Var2, i4, view));
        animatorSet.start();
        this.J.put(zf9Var2, animatorSet);
    }

    public final void T() {
        rvb rvbVar;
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
        if (this.K.isEmpty() || (rvbVar = (rvb) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = rvbVar.c;
        if (rvbVar.e) {
            return;
        }
        rvbVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            qvb qvbVar = (qvb) obj2;
            Runnable runnable = qvbVar.d;
            if (runnable != null) {
                rvb.b(runnable);
                qvbVar.d = null;
            }
        }
        arrayList2.clear();
        pvb pvbVar = rvbVar.a;
        if (pvbVar != null) {
            pvbVar.g();
        }
        Runnable runnable2 = rvbVar.d;
        if (runnable2 != null) {
            rvbVar.d = null;
            rvb.b(runnable2);
        }
    }

    public final void U(x97 x97Var) {
        if (x97Var == null) {
            return;
        }
        ArrayList arrayList = x97Var.d;
        w97 w97Var = x97Var.m;
        if (arrayList.size() == 0) {
            w97Var.i = true;
            return;
        }
        if (w97Var.b == 0 && w97Var.d == 0 && w97Var.a == 0 && w97Var.c == 0) {
            ye9 ye9Var = this.G;
            int childCount = ye9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = ye9Var.getChildAt(i);
                if (childAt instanceof td2) {
                    td2 td2Var = (td2) childAt;
                    ca7 messageObject = td2Var.getMessageObject();
                    if (td2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        w97Var.b = td2Var.getBackgroundDrawableTop() + td2Var.getPaddingTop() + td2Var.getTop();
                        w97Var.d = td2Var.getBackgroundDrawableBottom() + td2Var.getPaddingTop() + td2Var.getTop();
                        w97Var.a = td2Var.getBackgroundDrawableLeft() + td2Var.getLeft();
                        w97Var.c = td2Var.getBackgroundDrawableRight() + td2Var.getLeft();
                        w97Var.o = td2Var.h2();
                        w97Var.k = td2Var.N2();
                        w97Var.l = td2Var.M2();
                        w97Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(x97Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof nr0;
        ye9 ye9Var = this.G;
        if (z) {
            int measuredHeight = (ye9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((nr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof mjc) {
            int measuredHeight2 = (ye9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((mjc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof td2) {
            td2 td2Var = (td2) view;
            td2Var.getTransitionParams().e();
            td2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof mm1)) {
                view.setTranslationX(0.0f);
                return;
            }
            lm1 transitionParams = ((mm1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void X(jo1 jo1Var, um1 um1Var) {
        this.T = jo1Var;
        this.U = um1Var;
    }

    public final boolean Y(View view) {
        zf9 U;
        if (this.N || (U = this.G.U(view)) == null) {
            return false;
        }
        return this.q.contains(U) || this.y.contains(U);
    }

    public final boolean Z(View view) {
        zf9 U = this.G.U(view);
        if (U != null) {
            return this.p.contains(U) || this.A.contains(U);
        }
        return false;
    }

    @Override // iua, if9
    public final boolean a(zf9 zf9Var, k89 k89Var, k89 k89Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(zf9Var, k89Var, k89Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((zf9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((zf9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((zf9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override // he3, if9
    public final void f(zf9 zf9Var) {
        rvb rvbVar;
        Animator animator = (Animator) this.J.remove(zf9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = zf9Var.a;
        if (this.K.contains(view) && (rvbVar = (rvb) this.U.run()) != null) {
            rvbVar.a(view);
        }
        if (this.A.remove(zf9Var)) {
            view.setVisibility(0);
            d(zf9Var);
        }
        super.f(zf9Var);
        W(view);
    }

    @Override // he3, if9
    public void g() {
        if (o21.a) {
            lf4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((x97) obj).m.p = false;
        }
        arrayList.clear();
        T();
        vb2 vb2Var = this.P;
        if (vb2Var != null) {
            vb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ge3 ge3Var = (ge3) arrayList2.get(size2);
            W(ge3Var.a.a);
            v(ge3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            zf9 zf9Var = (zf9) arrayList3.get(size3);
            W(zf9Var.a);
            d(zf9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            zf9 zf9Var2 = (zf9) arrayList4.get(size4);
            W(zf9Var2.a);
            u(zf9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((fe3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    ge3 ge3Var2 = (ge3) arrayList7.get(size7);
                    W(ge3Var2.a.a);
                    v(ge3Var2.a);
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
                    zf9 zf9Var3 = (zf9) arrayList9.get(size9);
                    W(zf9Var3.a);
                    u(zf9Var3);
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
                    I((fe3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                zf9 zf9Var4 = (zf9) arrayList12.remove(size12);
                zf9Var4.a.setVisibility(0);
                W(zf9Var4.a);
                d(zf9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // if9
    public final long i() {
        return 250L;
    }

    @Override // if9
    public final long j() {
        return 250L;
    }

    @Override // if9
    public final k89 l(wf9 wf9Var, zf9 zf9Var, int i, List list) {
        k89 l = super.l(wf9Var, zf9Var, i, list);
        View view = zf9Var.a;
        if (!(view instanceof td2)) {
            return l;
        }
        vc2 vc2Var = new vc2((byte) 4);
        vc2Var.b = l.b;
        vc2Var.c = l.c;
        ae2 transitionParams = ((td2) view).getTransitionParams();
        vc2Var.e = transitionParams.b;
        vc2Var.f = transitionParams.c;
        vc2Var.g = transitionParams.d;
        vc2Var.h = transitionParams.e;
        return vc2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x047c A[EDGE_INSN: B:223:0x047c->B:224:0x047c BREAK  A[LOOP:9: B:192:0x03be->B:216:0x046f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01fc  */
    @Override // he3, if9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        boolean z4;
        boolean z5;
        int size;
        int i;
        HashMap hashMap;
        int i2;
        boolean z6;
        ArrayList arrayList2;
        int i3;
        int i4;
        boolean z7;
        ArrayList arrayList3;
        ArrayList arrayList4;
        um1 um1Var;
        int i5;
        x97 currentMessagesGroup;
        boolean z8;
        boolean z9;
        ArrayList arrayList5;
        boolean z10;
        ca7 messageObject;
        jo1 jo1Var;
        int i6;
        int i7;
        boolean z11;
        hw1 hw1Var;
        Runnable runnable;
        dc7 dc7Var;
        int i8;
        xc2 xc2Var = this;
        ArrayList arrayList6 = xc2Var.p;
        boolean isEmpty = arrayList6.isEmpty();
        ArrayList arrayList7 = xc2Var.r;
        boolean isEmpty2 = arrayList7.isEmpty();
        ArrayList arrayList8 = xc2Var.s;
        boolean isEmpty3 = arrayList8.isEmpty();
        ArrayList arrayList9 = xc2Var.q;
        boolean isEmpty4 = arrayList9.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z12 = xc2Var.N;
        ye9 ye9Var = xc2Var.G;
        byte b = 1;
        if (z12) {
            z = false;
            for (0; i8 < arrayList9.size(); i8 + 1) {
                if (xc2Var.Q) {
                    i8 = ((zf9) arrayList9.get(i8)).c() != (ye9Var.getAdapter() == null ? 0 : ye9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((zf9) arrayList9.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        xc2Var.V();
        ArrayList arrayList10 = xc2Var.y;
        float f = 1.0f;
        if (z) {
            boolean isEmpty5 = arrayList6.isEmpty();
            boolean isEmpty6 = arrayList7.isEmpty();
            boolean isEmpty7 = arrayList8.isEmpty();
            boolean isEmpty8 = arrayList9.isEmpty();
            if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                int i9 = 0;
                for (0; i6 < arrayList9.size(); i6 + 1) {
                    View view = ((zf9) arrayList9.get(i6)).a;
                    if (view instanceof td2) {
                        td2 td2Var = (td2) view;
                        i6 = (td2Var.getCurrentPosition() != null && (td2Var.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                    }
                    i9 += ((zf9) arrayList9.get(i6)).a.getHeight();
                }
                int size2 = arrayList6.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList6.get(i10);
                    i10++;
                    xc2Var.D((zf9) obj);
                }
                arrayList6.clear();
                if (!isEmpty6) {
                    ArrayList arrayList11 = new ArrayList();
                    arrayList11.addAll(arrayList7);
                    arrayList7.clear();
                    int size3 = arrayList11.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj2 = arrayList11.get(i11);
                        i11++;
                        ge3 ge3Var = (ge3) obj2;
                        xc2Var.S(ge3Var.a, ge3Var, false);
                    }
                    arrayList11.clear();
                }
                if (!isEmpty8) {
                    ArrayList arrayList12 = new ArrayList();
                    arrayList12.addAll(arrayList9);
                    arrayList9.clear();
                    int i12 = 0;
                    for (int size4 = arrayList12.size(); i12 < size4; size4 = i7) {
                        int i13 = i12 + 1;
                        zf9 zf9Var = (zf9) arrayList12.get(i12);
                        View view2 = zf9Var.a;
                        ViewPropertyAnimator animate = view2.animate();
                        arrayList10.add(zf9Var);
                        view2.setTranslationY(i9);
                        View view3 = zf9Var.a;
                        view3.setScaleX(f);
                        view3.setScaleY(f);
                        td2 td2Var2 = view3 instanceof td2 ? (td2) view3 : null;
                        if (td2Var2 == null || !td2Var2.getTransitionParams().y0) {
                            view3.setAlpha(f);
                        }
                        hw1 hw1Var2 = xc2Var.F;
                        if (hw1Var2 != null) {
                            ArrayList arrayList13 = hw1Var2.K4;
                            if (td2Var2 != null && arrayList13.contains(td2Var2.getMessageObject())) {
                                arrayList13.remove(td2Var2.getMessageObject());
                                ws1 ws1Var = hw1Var2.a0;
                                if (ws1Var.g0 == null || !((dc7Var = ws1Var.M0) == null || dc7Var.u0)) {
                                    i7 = size4;
                                } else {
                                    i7 = size4;
                                    if (System.currentTimeMillis() - ws1Var.N0 > 300) {
                                        z11 = true;
                                        ws1Var.N0 = -1L;
                                        if (z11) {
                                            if (ca7.R4(td2Var2.getMessageObject().k)) {
                                                if (Math.abs(view2.getTranslationY()) < view2.getMeasuredHeight() * 3.0f) {
                                                    new jwc(td2Var2, hw1Var2.a0, xc2Var.G, hw1Var2.pa, xc2Var.R).f.start();
                                                }
                                            } else if (uma.o() != 0 && Math.abs(view2.getTranslationY()) < ye9Var.getMeasuredHeight()) {
                                                hw1Var = hw1Var2;
                                                ValueAnimator valueAnimator = new ttb(td2Var2, hw1Var2, xc2Var.G, hw1Var2.pa, xc2Var.R).d;
                                                if (valueAnimator != null) {
                                                    valueAnimator.start();
                                                }
                                                ws1 ws1Var2 = hw1Var.a0;
                                                runnable = ws1Var2.g0;
                                                if (runnable != null) {
                                                    am.r(runnable);
                                                    ws1Var2.h0 = true;
                                                    ws1Var2.g0.run();
                                                    ws1Var2.g0 = null;
                                                }
                                            }
                                            hw1Var = hw1Var2;
                                            ws1 ws1Var22 = hw1Var.a0;
                                            runnable = ws1Var22.g0;
                                            if (runnable != null) {
                                            }
                                        }
                                        animate.translationY(0.0f).setDuration(250L).setInterpolator(xc2Var.o).setListener(new g22(xc2Var, zf9Var, view2, animate, (byte) 1)).start();
                                        i9 = i9;
                                        i12 = i13;
                                        f = 1.0f;
                                    }
                                }
                                z11 = false;
                                ws1Var.N0 = -1L;
                                if (z11) {
                                }
                                animate.translationY(0.0f).setDuration(250L).setInterpolator(xc2Var.o).setListener(new g22(xc2Var, zf9Var, view2, animate, (byte) 1)).start();
                                i9 = i9;
                                i12 = i13;
                                f = 1.0f;
                            }
                        }
                        i7 = size4;
                        animate.translationY(0.0f).setDuration(250L).setInterpolator(xc2Var.o).setListener(new g22(xc2Var, zf9Var, view2, animate, (byte) 1)).start();
                        i9 = i9;
                        i12 = i13;
                        f = 1.0f;
                    }
                    arrayList12.clear();
                }
            }
        } else {
            boolean isEmpty9 = arrayList6.isEmpty();
            boolean isEmpty10 = arrayList7.isEmpty();
            boolean isEmpty11 = arrayList8.isEmpty();
            boolean isEmpty12 = arrayList9.isEmpty();
            if (!isEmpty9 || !isEmpty10 || !isEmpty12 || !isEmpty11) {
                boolean z13 = (xc2Var.U == null || (jo1Var = xc2Var.T) == null || !((Boolean) jo1Var.run()).booleanValue()) ? false : true;
                ArrayList arrayList14 = xc2Var.K;
                ArrayList arrayList15 = xc2Var.A;
                ArrayList arrayList16 = xc2Var.S;
                if (z13) {
                    LongSparseArray longSparseArray = null;
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        zf9 zf9Var2 = (zf9) arrayList6.get(i14);
                        if (arrayList16.contains(zf9Var2)) {
                            z8 = isEmpty10;
                            View view4 = zf9Var2.a;
                            z9 = isEmpty11;
                            if ((view4 instanceof td2) && ((td2) view4).getCurrentMessagesGroup() != null && (messageObject = ((td2) zf9Var2.a).getMessageObject()) != null && messageObject.d1() != 0) {
                                if (longSparseArray == null) {
                                    longSparseArray = new LongSparseArray();
                                }
                                arrayList5 = arrayList10;
                                z10 = z13;
                                ArrayList arrayList17 = (ArrayList) longSparseArray.get(messageObject.d1());
                                if (arrayList17 == null) {
                                    long d1 = messageObject.d1();
                                    ArrayList arrayList18 = new ArrayList();
                                    longSparseArray.put(d1, arrayList18);
                                    arrayList17 = arrayList18;
                                }
                                arrayList16.remove(zf9Var2);
                                arrayList6.remove(i14);
                                i14--;
                                arrayList17.add(zf9Var2);
                                i14++;
                                z13 = z10;
                                isEmpty10 = z8;
                                isEmpty11 = z9;
                                arrayList10 = arrayList5;
                            }
                        } else {
                            z8 = isEmpty10;
                            z9 = isEmpty11;
                        }
                        arrayList5 = arrayList10;
                        z10 = z13;
                        i14++;
                        z13 = z10;
                        isEmpty10 = z8;
                        isEmpty11 = z9;
                        arrayList10 = arrayList5;
                    }
                    z2 = isEmpty10;
                    z3 = isEmpty11;
                    arrayList = arrayList10;
                    z4 = z13;
                    if (longSparseArray != null) {
                        int i15 = 0;
                        z5 = false;
                        while (i15 < longSparseArray.size()) {
                            ArrayList arrayList19 = (ArrayList) longSparseArray.valueAt(i15);
                            if (arrayList19.size() > 0) {
                                View view5 = ((zf9) arrayList19.get(0)).a;
                                if (!(view5 instanceof td2) || (currentMessagesGroup = ((td2) view5).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                    if (o21.a) {
                                        lf4.b("animate remove group impl with thanos");
                                    }
                                    arrayList15.addAll(arrayList19);
                                    rvb rvbVar = (rvb) xc2Var.U.run();
                                    for (int i16 = 0; i16 < arrayList19.size(); i16++) {
                                    }
                                    ArrayList arrayList20 = new ArrayList();
                                    i5 = i15;
                                    for (int i17 = 0; i17 < arrayList19.size(); i17++) {
                                        arrayList20.add(((zf9) arrayList19.get(i17)).a);
                                    }
                                    wo1 wo1Var = new wo1((Object) xc2Var, (Object) arrayList20, (Object) arrayList19, (byte) 18);
                                    pvb pvbVar = rvbVar.a;
                                    if (pvbVar != null) {
                                        pvbVar.d(arrayList20, wo1Var);
                                        Choreographer.getInstance().postFrameCallback(rvbVar.b);
                                    } else {
                                        rvbVar.c.add(new qvb(arrayList20, wo1Var));
                                    }
                                    arrayList14.add((View) arrayList20.get(0));
                                    ye9Var.G0();
                                    z5 = true;
                                    i15 = i5 + 1;
                                } else {
                                    arrayList6.addAll(arrayList19);
                                }
                            }
                            i5 = i15;
                            i15 = i5 + 1;
                        }
                        size = arrayList6.size();
                        boolean z14 = z5;
                        i = 0;
                        while (true) {
                            hashMap = xc2Var.J;
                            if (i < size) {
                                break;
                            }
                            Object obj3 = arrayList6.get(i);
                            int i18 = i + 1;
                            zf9 zf9Var3 = (zf9) obj3;
                            boolean z15 = arrayList16.remove(zf9Var3) && z4;
                            if (o21.a) {
                                arrayList2 = arrayList6;
                                i3 = size;
                                lf4.b("animate remove impl ".concat(z15 ? " with thanos" : ""));
                            } else {
                                arrayList2 = arrayList6;
                                i3 = size;
                            }
                            View view6 = zf9Var3.a;
                            arrayList15.add(zf9Var3);
                            if (!z15 || (um1Var = xc2Var.U) == null) {
                                i4 = i18;
                                z7 = z4;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 0.0f);
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                ofFloat.setDuration(xc2Var.d);
                                ofFloat.addListener(new sc2(xc2Var, view6, zf9Var3));
                                hashMap.put(zf9Var3, ofFloat);
                                ofFloat.start();
                            } else {
                                rvb rvbVar2 = (rvb) um1Var.run();
                                i4 = i18;
                                wo1 wo1Var2 = new wo1((Object) xc2Var, (Object) view6, (Object) zf9Var3, (byte) 19);
                                pvb pvbVar2 = rvbVar2.a;
                                if (pvbVar2 != null) {
                                    pvbVar2.b(1.0f, view6, wo1Var2);
                                    Choreographer.getInstance().postFrameCallback(rvbVar2.b);
                                } else {
                                    rvbVar2.c.add(new qvb(view6, wo1Var2));
                                }
                                arrayList14.add(view6);
                                z7 = z4;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                            }
                            ye9Var.G0();
                            if (z15) {
                                z14 = true;
                            }
                            arrayList15 = arrayList3;
                            size = i3;
                            arrayList6 = arrayList2;
                            i = i4;
                            arrayList16 = arrayList4;
                            z4 = z7;
                        }
                        arrayList6.clear();
                        if (!z2) {
                            ArrayList arrayList21 = new ArrayList();
                            arrayList21.addAll(arrayList7);
                            xc2Var.u.add(arrayList21);
                            arrayList7.clear();
                            q6 q6Var = new q6(xc2Var, arrayList21, z14, b);
                            if (!xc2Var.C || isEmpty9) {
                                q6Var.run();
                            } else {
                                View view7 = ((ge3) arrayList21.get(0)).a.a;
                                WeakHashMap weakHashMap = qpc.a;
                                view7.postOnAnimationDelayed(q6Var, 0L);
                            }
                        }
                        if (!z3) {
                            ArrayList arrayList22 = new ArrayList();
                            arrayList22.addAll(arrayList8);
                            xc2Var.v.add(arrayList22);
                            arrayList8.clear();
                            jzd jzdVar = new jzd((Object) xc2Var, (Object) arrayList22, false, (byte) 4);
                            if (!xc2Var.C || isEmpty9) {
                                jzdVar.run();
                            } else {
                                View view8 = ((fe3) arrayList22.get(0)).a.a;
                                WeakHashMap weakHashMap2 = qpc.a;
                                view8.postOnAnimationDelayed(jzdVar, 0L);
                            }
                        }
                        if (!isEmpty12) {
                            ArrayList arrayList23 = new ArrayList();
                            arrayList23.addAll(arrayList9);
                            arrayList9.clear();
                            Collections.sort(arrayList23, new va((byte) 23));
                            int i19 = 0;
                            for (int size5 = arrayList23.size(); i19 < size5; size5 = i2) {
                                int i20 = i19 + 1;
                                zf9 zf9Var4 = (zf9) arrayList23.get(i19);
                                if (o21.a) {
                                    lf4.b("animate add impl");
                                }
                                View view9 = zf9Var4.a;
                                ArrayList arrayList24 = arrayList;
                                arrayList24.add(zf9Var4);
                                if (zf9Var4 == xc2Var.O) {
                                    view9.setAlpha(1.0f);
                                }
                                AnimatorSet animatorSet = new AnimatorSet();
                                if (view9 instanceof td2) {
                                    td2 td2Var3 = (td2) view9;
                                    if (td2Var3.getAnimationOffsetX() != 0.0f) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(td2Var3, td2Var3.Kd, td2Var3.getAnimationOffsetX(), 0.0f));
                                    }
                                    td2Var3.setPivotX(((td2Var3.getBackgroundDrawableRight() - td2Var3.getBackgroundDrawableLeft()) / 2.0f) + td2Var3.getBackgroundDrawableLeft());
                                    view9.animate().translationY(0.0f).setDuration(xc2Var.c).start();
                                } else {
                                    view9.animate().translationX(0.0f).translationY(0.0f).setDuration(xc2Var.c).start();
                                }
                                long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view9.getBottom() / ye9Var.getMeasuredHeight()))) * 100.0f);
                                if (!(view9 instanceof td2)) {
                                    i2 = size5;
                                } else if (zf9Var4 == xc2Var.O) {
                                    vb2 vb2Var = xc2Var.P;
                                    if (vb2Var != null) {
                                        vb2Var.h.setAlpha(0.0f);
                                    }
                                    ye9Var.setClipChildren(false);
                                    final td2 td2Var4 = (td2) view9;
                                    View view10 = (View) xc2Var.P.getParent();
                                    float x = view10.getX() + xc2Var.P.getX() + xc2Var.P.h.getX();
                                    float y = view10.getY() + xc2Var.P.getY() + xc2Var.P.h.getY();
                                    float x2 = td2Var4.getX() + ye9Var.getX() + td2Var4.getPhotoImage().L0;
                                    float y2 = td2Var4.getY() + ye9Var.getY() + td2Var4.getPhotoImage().M0;
                                    final float width = xc2Var.P.h.getWidth();
                                    final float height = xc2Var.P.h.getHeight();
                                    final float f2 = td2Var4.getPhotoImage().N0;
                                    final float f3 = td2Var4.getPhotoImage().O0;
                                    final float f4 = x - x2;
                                    final float f5 = y - y2;
                                    final float f6 = td2Var4.getPhotoImage().L0;
                                    final float f7 = td2Var4.getPhotoImage().M0;
                                    td2Var4.getTransitionParams().g0 = true;
                                    td2Var4.getTransitionParams().K1 = true;
                                    td2Var4.getPhotoImage().i0(f6 + f4, f6 + f5, width, height);
                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qc2
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            td2 td2Var5 = td2.this;
                                            td2Var5.getTransitionParams().L1 = floatValue;
                                            if (td2Var5.getTransitionParams().L1 > 1.0f) {
                                                td2Var5.getTransitionParams().L1 = 1.0f;
                                            }
                                            float f8 = 1.0f - floatValue;
                                            td2Var5.getPhotoImage().i0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                            td2Var5.invalidate();
                                        }
                                    });
                                    i2 = size5;
                                    xc2Var = this;
                                    ofFloat2.addListener(new rc2(xc2Var, td2Var4, f6, f7, f2, f3));
                                    animatorSet.play(ofFloat2);
                                    max = max;
                                    z6 = false;
                                    view9.setAlpha(0.0f);
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(view9, (Property<View, Float>) View.ALPHA, view9.getAlpha(), 1.0f));
                                    if (z6) {
                                        view9.setScaleX(1.0f);
                                        view9.setScaleY(1.0f);
                                    } else {
                                        view9.setScaleX(0.9f);
                                        view9.setScaleY(0.9f);
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view9, (Property<View, Float>) View.SCALE_Y, view9.getScaleY(), 1.0f));
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view9, (Property<View, Float>) View.SCALE_X, view9.getScaleX(), 1.0f));
                                    }
                                    if (zf9Var4 != xc2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new sc2(xc2Var, zf9Var4, view9));
                                    hashMap.put(zf9Var4, animatorSet);
                                    animatorSet.start();
                                    i19 = i20;
                                    arrayList = arrayList24;
                                } else {
                                    i2 = size5;
                                    x97 currentMessagesGroup2 = ((td2) view9).getCurrentMessagesGroup();
                                    if (currentMessagesGroup2 != null) {
                                        Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                        HashMap hashMap2 = xc2Var.M;
                                        Long l = (Long) hashMap2.get(valueOf);
                                        if (l == null) {
                                            hashMap2.put(Long.valueOf(currentMessagesGroup2.a), Long.valueOf(max));
                                        } else {
                                            max = l.longValue();
                                            if (currentMessagesGroup2 != null && currentMessagesGroup2.m.j) {
                                                animatorSet.setStartDelay(140L);
                                            }
                                        }
                                    }
                                    max = max;
                                    if (currentMessagesGroup2 != null) {
                                        animatorSet.setStartDelay(140L);
                                    }
                                }
                                z6 = true;
                                view9.setAlpha(0.0f);
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view9, (Property<View, Float>) View.ALPHA, view9.getAlpha(), 1.0f));
                                if (z6) {
                                }
                                if (zf9Var4 != xc2Var.O) {
                                }
                                animatorSet.addListener(new sc2(xc2Var, zf9Var4, view9));
                                hashMap.put(zf9Var4, animatorSet);
                                animatorSet.start();
                                i19 = i20;
                                arrayList = arrayList24;
                            }
                            arrayList23.clear();
                        }
                    }
                } else {
                    z2 = isEmpty10;
                    z3 = isEmpty11;
                    arrayList = arrayList10;
                    z4 = z13;
                }
                z5 = false;
                size = arrayList6.size();
                boolean z142 = z5;
                i = 0;
                while (true) {
                    hashMap = xc2Var.J;
                    if (i < size) {
                    }
                    arrayList15 = arrayList3;
                    size = i3;
                    arrayList6 = arrayList2;
                    i = i4;
                    arrayList16 = arrayList4;
                    z4 = z7;
                }
                arrayList6.clear();
                if (!z2) {
                }
                if (!z3) {
                }
                if (!isEmpty12) {
                }
            }
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat3.addUpdateListener(new h02(xc2Var, (byte) 7));
        ofFloat3.setDuration(xc2Var.d + 250);
        ofFloat3.start();
    }

    @Override // he3, iua
    public final void p(zf9 zf9Var) {
        R(zf9Var);
        View view = zf9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof td2) {
            ((td2) view).getTransitionParams().i = true;
        }
        this.q.add(zf9Var);
    }

    @Override // he3, iua
    public final boolean q(zf9 zf9Var, zf9 zf9Var2, k89 k89Var, int i, int i2, int i3, int i4) {
        if (zf9Var == zf9Var2) {
            return r(zf9Var, k89Var, i, i2, i3, i4);
        }
        View view = zf9Var.a;
        float animationOffsetX = view instanceof td2 ? ((td2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(zf9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof td2) {
            ((td2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = zf9Var2.a;
        R(zf9Var2);
        if (view2 instanceof td2) {
            ((td2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new fe3(zf9Var, zf9Var2, i, i2, i3, i4));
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
    @Override // he3, iua
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(zf9 zf9Var, k89 k89Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        td2 td2Var;
        mm1 mm1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        x97 x97Var;
        int i7;
        boolean P3;
        View view2 = zf9Var.a;
        if (view2 instanceof td2) {
            td2 td2Var2 = (td2) view2;
            translationX = i + ((int) td2Var2.getAnimationOffsetX());
            i5 = td2Var2.getTransitionParams().t2 != td2Var2.getTopMediaOffset() ? (td2Var2.getTransitionParams().t2 - td2Var2.getTopMediaOffset()) + i2 : i2;
            td2Var = td2Var2;
            mm1Var = null;
        } else if (view2 instanceof mm1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            mm1Var = (mm1) view2;
            td2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            td2Var = null;
            mm1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (td2Var != null) {
            float f7 = td2Var.getPhotoImage().L0;
            float f8 = td2Var.getPhotoImage().M0;
            float f9 = td2Var.getPhotoImage().N0;
            float f10 = td2Var.getPhotoImage().O0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = td2Var.getPhotoImage().X0[i9];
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
        R(zf9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        mm1 mm1Var2 = mm1Var;
        wc2 wc2Var = new wc2(zf9Var, i8, translationY, i3, i4);
        if (td2Var != null) {
            ae2 transitionParams = td2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            x97 currentMessagesGroup = td2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                td2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = k89Var instanceof vc2;
            ye9 ye9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = td2Var.getPhotoImage();
                view = view2;
                vc2 vc2Var = (vc2) k89Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || vc2Var.h == f || vc2Var.g == f) ? false : true;
                wc2Var.n = z3;
                if (z3) {
                    ye9Var.setClipChildren(false);
                    ye9Var.invalidate();
                    transitionParams.g0 = true;
                    if (td2Var.getMessageObject().h4()) {
                        transitionParams.n0 = f3;
                        transitionParams.o0 = f4;
                        transitionParams.p0 = f5;
                        transitionParams.q0 = f11;
                        transitionParams.B0 = iArr;
                    } else {
                        transitionParams.n0 = photoImage.L0;
                        transitionParams.o0 = photoImage.M0;
                        transitionParams.p0 = photoImage.N0;
                        transitionParams.q0 = photoImage.O0;
                        transitionParams.B0 = photoImage.X0;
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
                    float f13 = vc2Var.e;
                    if (f12 == f13 && transitionParams.o0 == vc2Var.f && transitionParams.q0 == vc2Var.h && transitionParams.p0 == vc2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        wc2Var.n = false;
                    } else {
                        wc2Var.o = f13;
                        wc2Var.p = vc2Var.f;
                        wc2Var.q = vc2Var.g;
                        wc2Var.r = vc2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            w97 w97Var = currentMessagesGroup.m;
                            boolean z5 = w97Var.o;
                            if (z4 != z5) {
                                w97Var.n = z5 ? 1.0f : f;
                            }
                        }
                        if (transitionParams.C0) {
                            if (transitionParams.B0 == photoImage.X0) {
                                transitionParams.B0 = new int[4];
                                for (int i14 = 0; i14 < 4; i14++) {
                                    transitionParams.B0[i14] = photoImage.X0[i14];
                                }
                            }
                            photoImage.s0(iArr2);
                        }
                        td2Var.y3(wc2Var.o, wc2Var.p, wc2Var.q, wc2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((P3 = td2Var.getMessageObject().P3())) {
                        wc2Var.v = td2Var.getBackgroundDrawableBottom() - rect.bottom;
                        wc2Var.u = td2Var.getBackgroundDrawableTop() - rect.top;
                        if (td2Var.a7 == transitionParams.F0) {
                            wc2Var.s = td2Var.getBackgroundDrawableLeft() - rect.left;
                            wc2Var.t = td2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (P3) {
                            wc2Var.s = td2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            wc2Var.t = td2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        wc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -wc2Var.s;
                        transitionParams.i0 = -wc2Var.t;
                        transitionParams.k0 = -wc2Var.u;
                        transitionParams.j0 = -wc2Var.v;
                        ye9Var.setClipChildren(false);
                        ye9Var.invalidate();
                    } else {
                        wc2Var.v = td2Var.getBackgroundDrawableBottom() - rect.bottom;
                        wc2Var.u = td2Var.getBackgroundDrawableTop() - rect.top;
                        if (td2Var.a7 == transitionParams.F0) {
                        }
                        wc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -wc2Var.s;
                        transitionParams.i0 = -wc2Var.t;
                        transitionParams.k0 = -wc2Var.u;
                        transitionParams.j0 = -wc2Var.v;
                        ye9Var.setClipChildren(false);
                        ye9Var.invalidate();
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
                    ye9 ye9Var2 = (ye9) view.getParent();
                    w97 w97Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < ye9Var2.getChildCount()) {
                        View childAt = ye9Var2.getChildAt(i15);
                        if (childAt instanceof td2) {
                            td2 td2Var3 = (td2) childAt;
                            if (td2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !td2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = td2Var3.getBackgroundDrawableLeft() + td2Var3.getLeft();
                                x97Var = currentMessagesGroup;
                                int backgroundDrawableRight = td2Var3.getBackgroundDrawableRight() + td2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = td2Var3.getBackgroundDrawableTop() + td2Var3.getPaddingTop() + td2Var3.getTop();
                                int backgroundDrawableBottom = td2Var3.getBackgroundDrawableBottom() + td2Var3.getPaddingTop() + td2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (td2Var3.getTransitionParams().w0 || w97Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = x97Var;
                            }
                        }
                        x97Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = x97Var;
                    }
                    w97Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        wc2Var.j = false;
                        w97Var2.j = false;
                    } else {
                        int i20 = (-i16) + w97Var2.b;
                        wc2Var.f = i20;
                        int i21 = (-i17) + w97Var2.d;
                        wc2Var.g = i21;
                        int i22 = (-i18) + w97Var2.a;
                        wc2Var.h = i22;
                        int i23 = (-i19) + w97Var2.c;
                        wc2Var.i = i23;
                        wc2Var.j = true;
                        w97Var2.j = true;
                        w97Var2.f = i20;
                        w97Var2.h = i21;
                        w97Var2.e = i22;
                        w97Var2.g = i23;
                        w97Var2.n = w97Var2.o ? 1.0f : f;
                        ye9Var2.setClipChildren(false);
                        ye9Var2.invalidate();
                    }
                    w97Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(td2Var.getMessageObject().f1());
            HashMap hashMap = this.H;
            x97 x97Var2 = (x97) hashMap.get(valueOf);
            if (x97Var2 != null) {
                w97 w97Var3 = x97Var2.m;
                hashMap.remove(Integer.valueOf(td2Var.getMessageObject().f1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = td2Var.getBackgroundDrawableLeft() + td2Var.getLeft();
                    int backgroundDrawableRight2 = td2Var.getBackgroundDrawableRight() + td2Var.getLeft();
                    int backgroundDrawableTop2 = td2Var.getBackgroundDrawableTop() + td2Var.getPaddingTop() + td2Var.getTop();
                    int backgroundDrawableBottom2 = td2Var.getBackgroundDrawableBottom() + td2Var.getPaddingTop() + td2Var.getTop();
                    wc2Var.w = true;
                    transitionParams.x0 = true;
                    wc2Var.s = backgroundDrawableLeft2 - w97Var3.a;
                    wc2Var.t = backgroundDrawableRight2 - w97Var3.c;
                    wc2Var.u = backgroundDrawableTop2 - w97Var3.b;
                    wc2Var.v = backgroundDrawableBottom2 - w97Var3.d;
                    wc2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - td2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-wc2Var.t) - td2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-wc2Var.u) - td2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-wc2Var.v) - td2Var.getTranslationY());
                    transitionParams.D0 = true;
                    ye9Var.setClipChildren(false);
                    ye9Var.invalidate();
                } else {
                    w97Var3.i = true;
                }
            }
            u97 u97Var = td2Var.L;
            if (transitionParams.z0 != (td2Var.E6 || td2Var.J || (u97Var != null && (u97Var.l & 8) == 0 && td2Var.K.i))) {
                z = true;
                wc2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            wc2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.L1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !wc2Var.n && !wc2Var.w && !wc2Var.j && !wc2Var.k && !wc2Var.l && !a) {
                v(zf9Var);
                return false;
            }
        } else if (mm1Var2 != null) {
            lm1 transitionParams2 = mm1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean a2 = !transitionParams2.a ? false : transitionParams2.d.E0.a();
            wc2Var.m = a2;
            if (a2) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !a2) {
                v(zf9Var);
                return false;
            }
        } else if (view2 instanceof nr0) {
            ((nr0) view2).setAnimating(true);
        } else if (view2 instanceof mjc) {
            ((mjc) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(zf9Var);
            return false;
        }
        this.r.add(wc2Var);
        F();
        return true;
    }

    @Override // he3, iua
    public final void s(zf9 zf9Var, k89 k89Var) {
        if (o21.a) {
            lf4.b("animate remove");
        }
        super.s(zf9Var, k89Var);
        View view = zf9Var.a;
        if (k89Var != null) {
            int i = k89Var.c;
            int top = view.getTop();
            int left = view.getLeft() - k89Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof td2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            td2 td2Var = (td2) view;
            if (left != 0) {
                td2Var.setAnimationOffsetX(-left);
            }
            if (k89Var instanceof vc2) {
                vc2 vc2Var = (vc2) k89Var;
                td2Var.y3(vc2Var.e, vc2Var.f, vc2Var.g, vc2Var.h);
            }
        }
    }
}
