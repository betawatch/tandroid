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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class zc2 extends je3 {
    public static final t63 V = new t63(0.19919472913616398d, 0.010644531250000006d, 0.27920937042459737d, 0.91025390625d);
    public final kw1 F;
    public final hf9 G;
    public boolean N;
    public ig9 O;
    public xb2 P;
    public boolean Q;
    public final iwb R;
    public mo1 T;
    public xm1 U;
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final HashMap J = new HashMap();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashMap M = new HashMap();
    public final ArrayList S = new ArrayList();

    public zc2(kw1 kw1Var, hf9 hf9Var, iwb iwbVar) {
        this.R = iwbVar;
        this.F = kw1Var;
        this.G = hf9Var;
        this.o = V;
        this.n = true;
        this.m = false;
    }

    @Override // je3
    public final void B(he3 he3Var) {
        zc2 zc2Var;
        he3 he3Var2;
        ig9 ig9Var = he3Var.a;
        View view = ig9Var == null ? null : ig9Var.a;
        ig9 ig9Var2 = he3Var.b;
        View view2 = ig9Var2 != null ? ig9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(250L);
            arrayList.add(he3Var.a);
            duration.translationX(he3Var.e - he3Var.c);
            duration.translationY(he3Var.f - he3Var.d);
            zc2Var = this;
            he3Var2 = he3Var;
            duration.alpha(0.0f).setListener(new wc2(zc2Var, he3Var2, duration, view, (byte) 0)).start();
        } else {
            zc2Var = this;
            he3Var2 = he3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(he3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new wc2(zc2Var, he3Var2, animate, view2, (byte) 1)).start();
        }
    }

    @Override // je3
    public final void C(ig9 ig9Var, ie3 ie3Var) {
        S(ig9Var, ie3Var, false);
    }

    @Override // je3
    public final boolean J(he3 he3Var, ig9 ig9Var) {
        vvb vvbVar;
        if (o21.a) {
            mf4.b("end change if necessary");
        }
        Animator animator = (Animator) this.J.remove(ig9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ig9Var.a;
        if (this.K.contains(view) && (vvbVar = (vvb) this.U.run()) != null) {
            vvbVar.a(view);
        }
        if (he3Var.b == ig9Var) {
            he3Var.b = null;
        } else {
            if (he3Var.a != ig9Var) {
                return false;
            }
            he3Var.a = null;
        }
        W(view);
        d(ig9Var);
        return true;
    }

    @Override // je3
    public final long L() {
        return 0L;
    }

    @Override // je3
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
    public final void S(final ig9 ig9Var, ie3 ie3Var, boolean z) {
        ig9 ig9Var2;
        ce2 ce2Var;
        int i;
        vd2 vd2Var;
        boolean z2;
        float f;
        boolean z3;
        final yc2 yc2Var;
        final vd2 vd2Var2;
        ce2 ce2Var2;
        final byte b;
        final ce2 ce2Var3;
        ValueAnimator valueAnimator;
        final boolean z4;
        int[] iArr;
        int i2 = ie3Var.c;
        int i3 = ie3Var.e;
        View view = ig9Var.a;
        int i4 = i3 - i2;
        AnimatorSet animatorSet = new AnimatorSet();
        byte b2 = 0;
        final byte b3 = 1;
        if (i4 != 0) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        this.z.add(ig9Var);
        final yc2 yc2Var2 = (yc2) ie3Var;
        if (this.F != null) {
            if (view instanceof mr0) {
                mr0 mr0Var = (mr0) view;
                float translationY = mr0Var.getTranslationY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new vc2(this, mr0Var, translationY, b2));
                animatorSet.playTogether(ofFloat);
            } else if (view instanceof wjc) {
                wjc wjcVar = (wjc) view;
                float translationY2 = wjcVar.getTranslationY();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new vc2(this, wjcVar, translationY2, b3));
                animatorSet.playTogether(ofFloat2);
            }
            ig9Var2 = ig9Var;
            if (z) {
                t63 t63Var = this.o;
                if (t63Var != null) {
                    animatorSet.setInterpolator(t63Var);
                }
            } else {
                animatorSet.setInterpolator(t63.g);
            }
            animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
            animatorSet.addListener(new qr1(this, ig9Var2, i4, view));
            animatorSet.start();
            this.J.put(ig9Var2, animatorSet);
        }
        if (view instanceof vd2) {
            final vd2 vd2Var3 = (vd2) view;
            final ce2 transitionParams = vd2Var3.getTransitionParams();
            animatorSet.playTogether(ObjectAnimator.ofFloat(vd2Var3, vd2Var3.zd, 0.0f));
            if (yc2Var2.n) {
                vd2Var3.u3(yc2Var2.o, yc2Var2.p, yc2Var2.q, yc2Var2.r);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                final float f2 = vd2Var3.getCurrentMessagesGroup() == null ? transitionParams.v0 : vd2Var3.getCurrentMessagesGroup().m.n;
                final float e2 = vd2Var3.getCurrentMessagesGroup() == null ? vd2Var3.e2() : vd2Var3.getCurrentMessagesGroup().c;
                if (f2 != e2) {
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
                        iArr[i5] = vd2Var3.getPhotoImage().X0[i5];
                        i5++;
                    }
                } else {
                    z2 = false;
                    iArr = null;
                }
                final int[] iArr2 = iArr;
                ValueAnimator valueAnimator2 = valueAnimator;
                i = 2;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: pc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        yc2 yc2Var3 = yc2.this;
                        float f3 = 1.0f - floatValue;
                        float f4 = yc2Var3.o * f3;
                        ce2 ce2Var4 = transitionParams;
                        float f5 = (ce2Var4.n0 * floatValue) + f4;
                        float f6 = (ce2Var4.o0 * floatValue) + (yc2Var3.p * f3);
                        float f7 = (ce2Var4.p0 * floatValue) + (yc2Var3.q * f3);
                        float f8 = (ce2Var4.q0 * floatValue) + (yc2Var3.r * f3);
                        boolean z5 = z4;
                        vd2 vd2Var4 = vd2Var3;
                        if (z5) {
                            float f9 = (e2 * floatValue) + (f2 * f3);
                            ce2Var4.v0 = f9;
                            if (vd2Var4.getCurrentMessagesGroup() != null) {
                                vd2Var4.getCurrentMessagesGroup().m.n = f9;
                            }
                        }
                        if (ce2Var4.C0) {
                            ImageReceiver photoImage = vd2Var4.getPhotoImage();
                            int[] iArr3 = iArr2;
                            int[] iArr4 = ce2Var4.B0;
                            photoImage.r0((int) ((iArr4[0] * floatValue) + (iArr3[0] * f3)), (int) ((iArr4[1] * floatValue) + (iArr3[1] * f3)), (int) ((iArr4[2] * floatValue) + (iArr3[2] * f3)), (int) ((iArr4[3] * floatValue) + (iArr3[3] * f3)));
                        }
                        vd2Var4.u3(f5, f6, f7, f8);
                        ig9Var.a.invalidate();
                    }
                };
                ce2Var = transitionParams;
                vd2Var = vd2Var3;
                ig9Var2 = ig9Var;
                valueAnimator2.addUpdateListener(animatorUpdateListener);
                Animator[] animatorArr = new Animator[1];
                animatorArr[z2 ? 1 : 0] = valueAnimator2;
                animatorSet.playTogether(animatorArr);
            } else {
                ce2Var = transitionParams;
                i = 2;
                vd2Var = vd2Var3;
                ig9Var2 = ig9Var;
                z2 = false;
            }
            if (yc2Var2.v == 0 && yc2Var2.t == 0 && yc2Var2.u == 0 && yc2Var2.s == 0) {
                f = 0.0f;
                ce2Var.l0 = 0.0f;
                ce2Var.m0 = 0.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                hf9 hf9Var = this.G;
                hf9Var.setClipChildren(z2);
                hf9Var.invalidate();
                float[] fArr = new float[i];
                // fill-array-data instruction
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
                boolean z5 = yc2Var2.l;
                int i7 = yc2Var2.s;
                if (z5) {
                    ce2Var.l0 = -i7;
                    ce2Var.m0 = -yc2Var2.t;
                } else {
                    ce2Var.l0 = (-i7) - vd2Var.getAnimationOffsetX();
                    ce2Var.m0 = (-yc2Var2.t) - vd2Var.getAnimationOffsetX();
                }
                ofFloat4.addUpdateListener(new hl(yc2Var2, ce2Var, vd2Var, b3));
                z3 = false;
                animatorSet.playTogether(ofFloat4);
            }
            ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup == null) {
                yc2Var2.j = z3;
            }
            if (yc2Var2.j) {
                float[] fArr2 = new float[i];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(fArr2);
                ce2 ce2Var4 = ce2Var;
                final ja7 ja7Var = currentMessagesGroup.m;
                final hf9 hf9Var2 = (hf9) view.getParent();
                final float f3 = currentMessagesGroup.m.n;
                if (currentMessagesGroup.c) {
                    f = 1.0f;
                }
                final boolean z6 = f3 != f;
                ce2Var2 = ce2Var4;
                final float f4 = f;
                yc2Var = yc2Var2;
                vd2Var2 = vd2Var;
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        yc2 yc2Var3 = yc2Var;
                        ja7 ja7Var2 = ja7.this;
                        ja7Var2.f = yc2Var3.f * floatValue;
                        ja7Var2.h = yc2Var3.g * floatValue;
                        ja7Var2.e = yc2Var3.h * floatValue;
                        ja7Var2.g = yc2Var3.i * floatValue;
                        if (z6) {
                            ja7Var2.n = bh4.A(1.0f, floatValue, f4, f3 * floatValue);
                        }
                        hf9 hf9Var3 = hf9Var2;
                        if (hf9Var3 != null) {
                            hf9Var3.invalidate();
                        }
                    }
                });
                ofFloat5.addListener(new l91((Object) ja7Var, (byte) 23));
                b = 0;
                animatorSet.playTogether(ofFloat5);
            } else {
                yc2Var = yc2Var2;
                vd2Var2 = vd2Var;
                ce2Var2 = ce2Var;
                b = 0;
            }
            if (yc2Var.k) {
                float[] fArr3 = new float[i];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 1.0f;
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(fArr3);
                ce2Var3 = ce2Var2;
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b;
                        vd2 vd2Var4 = vd2Var2;
                        ce2 ce2Var5 = ce2Var3;
                        switch (b4) {
                            case 0:
                                ce2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                vd2Var4.invalidate();
                                break;
                            default:
                                ce2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                vd2Var4.invalidate();
                                break;
                        }
                    }
                });
                Animator[] animatorArr2 = new Animator[1];
                animatorArr2[b] = ofFloat6;
                animatorSet.playTogether(animatorArr2);
            } else {
                ce2Var3 = ce2Var2;
            }
            if (yc2Var.m) {
                float[] fArr4 = new float[i];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr4);
                ce2Var3.h = true;
                ofFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        byte b4 = b3;
                        vd2 vd2Var4 = vd2Var2;
                        ce2 ce2Var5 = ce2Var3;
                        switch (b4) {
                            case 0:
                                ce2Var5.A0 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                vd2Var4.invalidate();
                                break;
                            default:
                                ce2Var5.L1 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                vd2Var4.invalidate();
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat7);
            }
        } else {
            ig9Var2 = ig9Var;
            if (view instanceof pm1) {
                pm1 pm1Var = (pm1) view;
                om1 transitionParams2 = pm1Var.getTransitionParams();
                if (yc2Var2.m) {
                    ValueAnimator ofFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    transitionParams2.b = true;
                    ofFloat8.addUpdateListener(new fl(transitionParams2, pm1Var, (byte) 10));
                    animatorSet.playTogether(ofFloat8);
                }
            }
        }
        if (z) {
        }
        animatorSet.setDuration((long) (250.0f * (z ? 1.9f : 1.0f)));
        animatorSet.addListener(new qr1(this, ig9Var2, i4, view));
        animatorSet.start();
        this.J.put(ig9Var2, animatorSet);
    }

    public final void T() {
        vvb vvbVar;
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
        if (this.K.isEmpty() || (vvbVar = (vvb) this.U.run()) == null) {
            return;
        }
        ArrayList arrayList2 = vvbVar.c;
        if (vvbVar.e) {
            return;
        }
        vvbVar.e = true;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            uvb uvbVar = (uvb) obj2;
            Runnable runnable = uvbVar.d;
            if (runnable != null) {
                vvb.b(runnable);
                uvbVar.d = null;
            }
        }
        arrayList2.clear();
        tvb tvbVar = vvbVar.a;
        if (tvbVar != null) {
            tvbVar.g();
        }
        Runnable runnable2 = vvbVar.d;
        if (runnable2 != null) {
            vvbVar.d = null;
            vvb.b(runnable2);
        }
    }

    public final void U(ka7 ka7Var) {
        if (ka7Var == null) {
            return;
        }
        ArrayList arrayList = ka7Var.d;
        ja7 ja7Var = ka7Var.m;
        if (arrayList.size() == 0) {
            ja7Var.i = true;
            return;
        }
        if (ja7Var.b == 0 && ja7Var.d == 0 && ja7Var.a == 0 && ja7Var.c == 0) {
            hf9 hf9Var = this.G;
            int childCount = hf9Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = hf9Var.getChildAt(i);
                if (childAt instanceof vd2) {
                    vd2 vd2Var = (vd2) childAt;
                    pa7 messageObject = vd2Var.getMessageObject();
                    if (vd2Var.getTransitionParams().w0 && arrayList.contains(messageObject)) {
                        ja7Var.b = vd2Var.getBackgroundDrawableTop() + vd2Var.getPaddingTop() + vd2Var.getTop();
                        ja7Var.d = vd2Var.getBackgroundDrawableBottom() + vd2Var.getPaddingTop() + vd2Var.getTop();
                        ja7Var.a = vd2Var.getBackgroundDrawableLeft() + vd2Var.getLeft();
                        ja7Var.c = vd2Var.getBackgroundDrawableRight() + vd2Var.getLeft();
                        ja7Var.o = vd2Var.e2();
                        ja7Var.k = vd2Var.J2();
                        ja7Var.l = vd2Var.I2();
                        ja7Var.p = true;
                        break;
                    }
                }
                i++;
            }
        }
        this.I.add(ka7Var);
    }

    public abstract void V();

    public final void W(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
        boolean z = view instanceof mr0;
        hf9 hf9Var = this.G;
        if (z) {
            int measuredHeight = (hf9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((mr0) view).setAnimating(false);
            if (view.getTop() > measuredHeight) {
                view.setTranslationY(measuredHeight - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof wjc) {
            int measuredHeight2 = (hf9Var.getMeasuredHeight() / 2) - (view.getMeasuredHeight() / 2);
            ((wjc) view).setAnimating(false);
            if (view.getTop() > measuredHeight2) {
                view.setTranslationY(measuredHeight2 - view.getTop());
                return;
            } else {
                view.setTranslationY(0.0f);
                return;
            }
        }
        if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            vd2Var.getTransitionParams().e();
            vd2Var.setAnimationOffsetX(0.0f);
        } else {
            if (!(view instanceof pm1)) {
                view.setTranslationX(0.0f);
                return;
            }
            om1 transitionParams = ((pm1) view).getTransitionParams();
            transitionParams.b = false;
            transitionParams.c = 1.0f;
        }
    }

    public final void X(mo1 mo1Var, xm1 xm1Var) {
        this.T = mo1Var;
        this.U = xm1Var;
    }

    public final boolean Y(View view) {
        ig9 U;
        if (this.N || (U = this.G.U(view)) == null) {
            return false;
        }
        return this.q.contains(U) || this.y.contains(U);
    }

    public final boolean Z(View view) {
        ig9 U = this.G.U(view);
        if (U != null) {
            return this.p.contains(U) || this.A.contains(U);
        }
        return false;
    }

    @Override // oua, rf9
    public final boolean a(ig9 ig9Var, t89 t89Var, t89 t89Var2) {
        ArrayList arrayList;
        int i;
        boolean a = super.a(ig9Var, t89Var, t89Var2);
        if (a && this.N) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                arrayList = this.q;
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (((ig9) arrayList.get(i2)).c() == 0) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i += ((ig9) arrayList.get(i3)).a.getHeight();
                }
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((ig9) arrayList.get(i4)).a.setTranslationY(i);
            }
        }
        return a;
    }

    @Override // je3, rf9
    public final void f(ig9 ig9Var) {
        vvb vvbVar;
        Animator animator = (Animator) this.J.remove(ig9Var);
        if (animator != null) {
            animator.cancel();
        }
        View view = ig9Var.a;
        if (this.K.contains(view) && (vvbVar = (vvb) this.U.run()) != null) {
            vvbVar.a(view);
        }
        if (this.A.remove(ig9Var)) {
            view.setVisibility(0);
            d(ig9Var);
        }
        super.f(ig9Var);
        W(view);
    }

    @Override // je3, rf9
    public void g() {
        if (o21.a) {
            mf4.b("end animations");
        }
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ka7) obj).m.p = false;
        }
        arrayList.clear();
        T();
        xb2 xb2Var = this.P;
        if (xb2Var != null) {
            xb2Var.h.setAlpha(1.0f);
        }
        this.O = null;
        this.P = null;
        ArrayList arrayList2 = this.r;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ie3 ie3Var = (ie3) arrayList2.get(size2);
            W(ie3Var.a.a);
            v(ie3Var.a);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            ig9 ig9Var = (ig9) arrayList3.get(size3);
            W(ig9Var.a);
            d(ig9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.q;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            ig9 ig9Var2 = (ig9) arrayList4.get(size4);
            W(ig9Var2.a);
            u(ig9Var2);
            arrayList4.remove(size4);
        }
        ArrayList arrayList5 = this.s;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            I((he3) arrayList5.get(size5));
        }
        arrayList5.clear();
        if (k()) {
            ArrayList arrayList6 = this.u;
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size6);
                for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                    ie3 ie3Var2 = (ie3) arrayList7.get(size7);
                    W(ie3Var2.a.a);
                    v(ie3Var2.a);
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
                    ig9 ig9Var3 = (ig9) arrayList9.get(size9);
                    W(ig9Var3.a);
                    u(ig9Var3);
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
                    I((he3) arrayList11.get(size11));
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            ArrayList arrayList12 = this.A;
            for (int size12 = arrayList12.size() - 1; size12 >= 0; size12--) {
                ig9 ig9Var4 = (ig9) arrayList12.remove(size12);
                ig9Var4.a.setVisibility(0);
                W(ig9Var4.a);
                d(ig9Var4);
            }
            E(arrayList12);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // rf9
    public final long i() {
        return 250L;
    }

    @Override // rf9
    public final long j() {
        return 250L;
    }

    @Override // rf9
    public final t89 l(fg9 fg9Var, ig9 ig9Var, int i, List list) {
        t89 l = super.l(fg9Var, ig9Var, i, list);
        View view = ig9Var.a;
        if (!(view instanceof vd2)) {
            return l;
        }
        xc2 xc2Var = new xc2((byte) 4);
        xc2Var.b = l.b;
        xc2Var.c = l.c;
        ce2 transitionParams = ((vd2) view).getTransitionParams();
        xc2Var.e = transitionParams.b;
        xc2Var.f = transitionParams.c;
        xc2Var.g = transitionParams.d;
        xc2Var.h = transitionParams.e;
        return xc2Var;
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
    @Override // je3, rf9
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
        xm1 xm1Var;
        int i5;
        ka7 currentMessagesGroup;
        boolean z8;
        boolean z9;
        ArrayList arrayList5;
        boolean z10;
        pa7 messageObject;
        mo1 mo1Var;
        int i6;
        int i7;
        boolean z11;
        kw1 kw1Var;
        Runnable runnable;
        pc7 pc7Var;
        int i8;
        zc2 zc2Var = this;
        ArrayList arrayList6 = zc2Var.p;
        boolean isEmpty = arrayList6.isEmpty();
        ArrayList arrayList7 = zc2Var.r;
        boolean isEmpty2 = arrayList7.isEmpty();
        ArrayList arrayList8 = zc2Var.s;
        boolean isEmpty3 = arrayList8.isEmpty();
        ArrayList arrayList9 = zc2Var.q;
        boolean isEmpty4 = arrayList9.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        boolean z12 = zc2Var.N;
        hf9 hf9Var = zc2Var.G;
        byte b = 1;
        if (z12) {
            z = false;
            for (0; i8 < arrayList9.size(); i8 + 1) {
                if (zc2Var.Q) {
                    i8 = ((ig9) arrayList9.get(i8)).c() != (hf9Var.getAdapter() == null ? 0 : hf9Var.getAdapter().b()) - 1 ? i8 + 1 : 0;
                    z = true;
                } else {
                    if (((ig9) arrayList9.get(i8)).c() != 0) {
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        zc2Var.V();
        ArrayList arrayList10 = zc2Var.y;
        float f = 1.0f;
        if (z) {
            boolean isEmpty5 = arrayList6.isEmpty();
            boolean isEmpty6 = arrayList7.isEmpty();
            boolean isEmpty7 = arrayList8.isEmpty();
            boolean isEmpty8 = arrayList9.isEmpty();
            if (!isEmpty5 || !isEmpty6 || !isEmpty8 || !isEmpty7) {
                int i9 = 0;
                for (0; i6 < arrayList9.size(); i6 + 1) {
                    View view = ((ig9) arrayList9.get(i6)).a;
                    if (view instanceof vd2) {
                        vd2 vd2Var = (vd2) view;
                        i6 = (vd2Var.getCurrentPosition() != null && (vd2Var.getCurrentPosition().l & 1) == 0) ? i6 + 1 : 0;
                    }
                    i9 += ((ig9) arrayList9.get(i6)).a.getHeight();
                }
                int size2 = arrayList6.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = arrayList6.get(i10);
                    i10++;
                    zc2Var.D((ig9) obj);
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
                        ie3 ie3Var = (ie3) obj2;
                        zc2Var.S(ie3Var.a, ie3Var, false);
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
                        ig9 ig9Var = (ig9) arrayList12.get(i12);
                        View view2 = ig9Var.a;
                        ViewPropertyAnimator animate = view2.animate();
                        arrayList10.add(ig9Var);
                        view2.setTranslationY(i9);
                        View view3 = ig9Var.a;
                        view3.setScaleX(f);
                        view3.setScaleY(f);
                        vd2 vd2Var2 = view3 instanceof vd2 ? (vd2) view3 : null;
                        if (vd2Var2 == null || !vd2Var2.getTransitionParams().y0) {
                            view3.setAlpha(f);
                        }
                        kw1 kw1Var2 = zc2Var.F;
                        if (kw1Var2 != null) {
                            ArrayList arrayList13 = kw1Var2.K4;
                            if (vd2Var2 != null && arrayList13.contains(vd2Var2.getMessageObject())) {
                                arrayList13.remove(vd2Var2.getMessageObject());
                                ys1 ys1Var = kw1Var2.a0;
                                if (ys1Var.g0 == null || !((pc7Var = ys1Var.M0) == null || pc7Var.u0)) {
                                    i7 = size4;
                                } else {
                                    i7 = size4;
                                    if (System.currentTimeMillis() - ys1Var.N0 > 300) {
                                        z11 = true;
                                        ys1Var.N0 = -1L;
                                        if (z11) {
                                            if (pa7.R4(vd2Var2.getMessageObject().k)) {
                                                if (Math.abs(view2.getTranslationY()) < view2.getMeasuredHeight() * 3.0f) {
                                                    new swc(vd2Var2, kw1Var2.a0, zc2Var.G, kw1Var2.la, zc2Var.R).f.start();
                                                }
                                            } else if (bna.o() != 0 && Math.abs(view2.getTranslationY()) < hf9Var.getMeasuredHeight()) {
                                                kw1Var = kw1Var2;
                                                ValueAnimator valueAnimator = new ytb(vd2Var2, kw1Var2, zc2Var.G, kw1Var2.la, zc2Var.R).d;
                                                if (valueAnimator != null) {
                                                    valueAnimator.start();
                                                }
                                                ys1 ys1Var2 = kw1Var.a0;
                                                runnable = ys1Var2.g0;
                                                if (runnable != null) {
                                                    bm.r(runnable);
                                                    ys1Var2.h0 = true;
                                                    ys1Var2.g0.run();
                                                    ys1Var2.g0 = null;
                                                }
                                            }
                                            kw1Var = kw1Var2;
                                            ys1 ys1Var22 = kw1Var.a0;
                                            runnable = ys1Var22.g0;
                                            if (runnable != null) {
                                            }
                                        }
                                        animate.translationY(0.0f).setDuration(250L).setInterpolator(zc2Var.o).setListener(new k22(zc2Var, ig9Var, view2, animate, (byte) 1)).start();
                                        i9 = i9;
                                        i12 = i13;
                                        f = 1.0f;
                                    }
                                }
                                z11 = false;
                                ys1Var.N0 = -1L;
                                if (z11) {
                                }
                                animate.translationY(0.0f).setDuration(250L).setInterpolator(zc2Var.o).setListener(new k22(zc2Var, ig9Var, view2, animate, (byte) 1)).start();
                                i9 = i9;
                                i12 = i13;
                                f = 1.0f;
                            }
                        }
                        i7 = size4;
                        animate.translationY(0.0f).setDuration(250L).setInterpolator(zc2Var.o).setListener(new k22(zc2Var, ig9Var, view2, animate, (byte) 1)).start();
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
                boolean z13 = (zc2Var.U == null || (mo1Var = zc2Var.T) == null || !((Boolean) mo1Var.run()).booleanValue()) ? false : true;
                ArrayList arrayList14 = zc2Var.K;
                ArrayList arrayList15 = zc2Var.A;
                ArrayList arrayList16 = zc2Var.S;
                if (z13) {
                    LongSparseArray longSparseArray = null;
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        ig9 ig9Var2 = (ig9) arrayList6.get(i14);
                        if (arrayList16.contains(ig9Var2)) {
                            z8 = isEmpty10;
                            View view4 = ig9Var2.a;
                            z9 = isEmpty11;
                            if ((view4 instanceof vd2) && ((vd2) view4).getCurrentMessagesGroup() != null && (messageObject = ((vd2) ig9Var2.a).getMessageObject()) != null && messageObject.d1() != 0) {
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
                                arrayList16.remove(ig9Var2);
                                arrayList6.remove(i14);
                                i14--;
                                arrayList17.add(ig9Var2);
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
                                View view5 = ((ig9) arrayList19.get(0)).a;
                                if (!(view5 instanceof vd2) || (currentMessagesGroup = ((vd2) view5).getCurrentMessagesGroup()) == null || currentMessagesGroup.d.size() <= arrayList19.size()) {
                                    if (o21.a) {
                                        mf4.b("animate remove group impl with thanos");
                                    }
                                    arrayList15.addAll(arrayList19);
                                    vvb vvbVar = (vvb) zc2Var.U.run();
                                    for (int i16 = 0; i16 < arrayList19.size(); i16++) {
                                    }
                                    ArrayList arrayList20 = new ArrayList();
                                    i5 = i15;
                                    for (int i17 = 0; i17 < arrayList19.size(); i17++) {
                                        arrayList20.add(((ig9) arrayList19.get(i17)).a);
                                    }
                                    yo1 yo1Var = new yo1(zc2Var, arrayList20, arrayList19, (byte) 19);
                                    tvb tvbVar = vvbVar.a;
                                    if (tvbVar != null) {
                                        tvbVar.d(arrayList20, yo1Var);
                                        Choreographer.getInstance().postFrameCallback(vvbVar.b);
                                    } else {
                                        vvbVar.c.add(new uvb(arrayList20, yo1Var));
                                    }
                                    arrayList14.add((View) arrayList20.get(0));
                                    hf9Var.G0();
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
                            hashMap = zc2Var.J;
                            if (i < size) {
                                break;
                            }
                            Object obj3 = arrayList6.get(i);
                            int i18 = i + 1;
                            ig9 ig9Var3 = (ig9) obj3;
                            boolean z15 = arrayList16.remove(ig9Var3) && z4;
                            if (o21.a) {
                                arrayList2 = arrayList6;
                                i3 = size;
                                mf4.b("animate remove impl ".concat(z15 ? " with thanos" : ""));
                            } else {
                                arrayList2 = arrayList6;
                                i3 = size;
                            }
                            View view6 = ig9Var3.a;
                            arrayList15.add(ig9Var3);
                            if (!z15 || (xm1Var = zc2Var.U) == null) {
                                i4 = i18;
                                z7 = z4;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.ALPHA, view6.getAlpha(), 0.0f);
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                ofFloat.setDuration(zc2Var.d);
                                ofFloat.addListener(new uc2(zc2Var, view6, ig9Var3));
                                hashMap.put(ig9Var3, ofFloat);
                                ofFloat.start();
                            } else {
                                vvb vvbVar2 = (vvb) xm1Var.run();
                                i4 = i18;
                                yo1 yo1Var2 = new yo1(zc2Var, view6, ig9Var3, (byte) 20);
                                tvb tvbVar2 = vvbVar2.a;
                                if (tvbVar2 != null) {
                                    tvbVar2.b(1.0f, view6, yo1Var2);
                                    Choreographer.getInstance().postFrameCallback(vvbVar2.b);
                                } else {
                                    vvbVar2.c.add(new uvb(view6, yo1Var2));
                                }
                                arrayList14.add(view6);
                                z7 = z4;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                            }
                            hf9Var.G0();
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
                            zc2Var.u.add(arrayList21);
                            arrayList7.clear();
                            q6 q6Var = new q6(zc2Var, arrayList21, z14, b);
                            if (!zc2Var.C || isEmpty9) {
                                q6Var.run();
                            } else {
                                View view7 = ((ie3) arrayList21.get(0)).a.a;
                                WeakHashMap weakHashMap = aqc.a;
                                view7.postOnAnimationDelayed(q6Var, 0L);
                            }
                        }
                        if (!z3) {
                            ArrayList arrayList22 = new ArrayList();
                            arrayList22.addAll(arrayList8);
                            zc2Var.v.add(arrayList22);
                            arrayList8.clear();
                            qzd qzdVar = new qzd((Object) zc2Var, (Object) arrayList22, false, (byte) 4);
                            if (!zc2Var.C || isEmpty9) {
                                qzdVar.run();
                            } else {
                                View view8 = ((he3) arrayList22.get(0)).a.a;
                                WeakHashMap weakHashMap2 = aqc.a;
                                view8.postOnAnimationDelayed(qzdVar, 0L);
                            }
                        }
                        if (!isEmpty12) {
                            ArrayList arrayList23 = new ArrayList();
                            arrayList23.addAll(arrayList9);
                            arrayList9.clear();
                            Collections.sort(arrayList23, new wa((byte) 23));
                            int i19 = 0;
                            for (int size5 = arrayList23.size(); i19 < size5; size5 = i2) {
                                int i20 = i19 + 1;
                                ig9 ig9Var4 = (ig9) arrayList23.get(i19);
                                if (o21.a) {
                                    mf4.b("animate add impl");
                                }
                                View view9 = ig9Var4.a;
                                ArrayList arrayList24 = arrayList;
                                arrayList24.add(ig9Var4);
                                if (ig9Var4 == zc2Var.O) {
                                    view9.setAlpha(1.0f);
                                }
                                AnimatorSet animatorSet = new AnimatorSet();
                                if (view9 instanceof vd2) {
                                    vd2 vd2Var3 = (vd2) view9;
                                    if (vd2Var3.getAnimationOffsetX() != 0.0f) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(vd2Var3, vd2Var3.zd, vd2Var3.getAnimationOffsetX(), 0.0f));
                                    }
                                    vd2Var3.setPivotX(((vd2Var3.getBackgroundDrawableRight() - vd2Var3.getBackgroundDrawableLeft()) / 2.0f) + vd2Var3.getBackgroundDrawableLeft());
                                    view9.animate().translationY(0.0f).setDuration(zc2Var.c).start();
                                } else {
                                    view9.animate().translationX(0.0f).translationY(0.0f).setDuration(zc2Var.c).start();
                                }
                                long max = (long) ((1.0f - Math.max(0.0f, Math.min(1.0f, view9.getBottom() / hf9Var.getMeasuredHeight()))) * 100.0f);
                                if (!(view9 instanceof vd2)) {
                                    i2 = size5;
                                } else if (ig9Var4 == zc2Var.O) {
                                    xb2 xb2Var = zc2Var.P;
                                    if (xb2Var != null) {
                                        xb2Var.h.setAlpha(0.0f);
                                    }
                                    hf9Var.setClipChildren(false);
                                    final vd2 vd2Var4 = (vd2) view9;
                                    View view10 = (View) zc2Var.P.getParent();
                                    float x = view10.getX() + zc2Var.P.getX() + zc2Var.P.h.getX();
                                    float y = view10.getY() + zc2Var.P.getY() + zc2Var.P.h.getY();
                                    float x2 = vd2Var4.getX() + hf9Var.getX() + vd2Var4.getPhotoImage().L0;
                                    float y2 = vd2Var4.getY() + hf9Var.getY() + vd2Var4.getPhotoImage().M0;
                                    final float width = zc2Var.P.h.getWidth();
                                    final float height = zc2Var.P.h.getHeight();
                                    final float f2 = vd2Var4.getPhotoImage().N0;
                                    final float f3 = vd2Var4.getPhotoImage().O0;
                                    final float f4 = x - x2;
                                    final float f5 = y - y2;
                                    final float f6 = vd2Var4.getPhotoImage().L0;
                                    final float f7 = vd2Var4.getPhotoImage().M0;
                                    vd2Var4.getTransitionParams().g0 = true;
                                    vd2Var4.getTransitionParams().K1 = true;
                                    vd2Var4.getPhotoImage().i0(f6 + f4, f6 + f5, width, height);
                                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sc2
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            vd2 vd2Var5 = vd2.this;
                                            vd2Var5.getTransitionParams().L1 = floatValue;
                                            if (vd2Var5.getTransitionParams().L1 > 1.0f) {
                                                vd2Var5.getTransitionParams().L1 = 1.0f;
                                            }
                                            float f8 = 1.0f - floatValue;
                                            vd2Var5.getPhotoImage().i0((f4 * f8) + f6, (f5 * f8) + f7, (f2 * floatValue) + (width * f8), (f3 * floatValue) + (height * f8));
                                            vd2Var5.invalidate();
                                        }
                                    });
                                    i2 = size5;
                                    zc2Var = this;
                                    ofFloat2.addListener(new tc2(zc2Var, vd2Var4, f6, f7, f2, f3));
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
                                    if (ig9Var4 != zc2Var.O) {
                                        animatorSet.setDuration(350L);
                                        animatorSet.setInterpolator(new OvershootInterpolator());
                                    } else {
                                        animatorSet.setStartDelay(max);
                                        animatorSet.setDuration(250L);
                                    }
                                    animatorSet.addListener(new uc2(zc2Var, ig9Var4, view9));
                                    hashMap.put(ig9Var4, animatorSet);
                                    animatorSet.start();
                                    i19 = i20;
                                    arrayList = arrayList24;
                                } else {
                                    i2 = size5;
                                    ka7 currentMessagesGroup2 = ((vd2) view9).getCurrentMessagesGroup();
                                    if (currentMessagesGroup2 != null) {
                                        Long valueOf = Long.valueOf(currentMessagesGroup2.a);
                                        HashMap hashMap2 = zc2Var.M;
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
                                if (ig9Var4 != zc2Var.O) {
                                }
                                animatorSet.addListener(new uc2(zc2Var, ig9Var4, view9));
                                hashMap.put(ig9Var4, animatorSet);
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
                    hashMap = zc2Var.J;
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
        ofFloat3.addUpdateListener(new eq1(zc2Var, (byte) 9));
        ofFloat3.setDuration(zc2Var.d + 250);
        ofFloat3.start();
    }

    @Override // je3, oua
    public final void p(ig9 ig9Var) {
        R(ig9Var);
        View view = ig9Var.a;
        view.setAlpha(0.0f);
        if (!this.N) {
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
        } else if (view instanceof vd2) {
            ((vd2) view).getTransitionParams().i = true;
        }
        this.q.add(ig9Var);
    }

    @Override // je3, oua
    public final boolean q(ig9 ig9Var, ig9 ig9Var2, t89 t89Var, int i, int i2, int i3, int i4) {
        if (ig9Var == ig9Var2) {
            return r(ig9Var, t89Var, i, i2, i3, i4);
        }
        View view = ig9Var.a;
        float animationOffsetX = view instanceof vd2 ? ((vd2) view).getAnimationOffsetX() : view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(ig9Var);
        int i5 = (int) ((i3 - i) - animationOffsetX);
        int i6 = (int) ((i4 - i2) - translationY);
        if (view instanceof vd2) {
            ((vd2) view).setAnimationOffsetX(animationOffsetX);
        } else {
            view.setTranslationX(animationOffsetX);
        }
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = ig9Var2.a;
        R(ig9Var2);
        if (view2 instanceof vd2) {
            ((vd2) view2).setAnimationOffsetX(-i5);
        } else {
            view2.setTranslationX(-i5);
        }
        view2.setTranslationY(-i6);
        view2.setAlpha(0.0f);
        this.s.add(new he3(ig9Var, ig9Var2, i, i2, i3, i4));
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
    @Override // je3, oua
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(ig9 ig9Var, t89 t89Var, int i, int i2, int i3, int i4) {
        int translationX;
        int i5;
        vd2 vd2Var;
        pm1 pm1Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        View view;
        int i6;
        float f6;
        boolean z;
        ka7 ka7Var;
        int i7;
        boolean P3;
        View view2 = ig9Var.a;
        if (view2 instanceof vd2) {
            vd2 vd2Var2 = (vd2) view2;
            translationX = i + ((int) vd2Var2.getAnimationOffsetX());
            i5 = vd2Var2.getTransitionParams().t2 != vd2Var2.getTopMediaOffset() ? (vd2Var2.getTransitionParams().t2 - vd2Var2.getTopMediaOffset()) + i2 : i2;
            vd2Var = vd2Var2;
            pm1Var = null;
        } else if (view2 instanceof pm1) {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            pm1Var = (pm1) view2;
            vd2Var = null;
        } else {
            translationX = i + ((int) view2.getTranslationX());
            i5 = i2;
            vd2Var = null;
            pm1Var = null;
        }
        int i8 = translationX;
        int translationY = i5 + ((int) view2.getTranslationY());
        int[] iArr = new int[4];
        if (vd2Var != null) {
            float f7 = vd2Var.getPhotoImage().L0;
            float f8 = vd2Var.getPhotoImage().M0;
            float f9 = vd2Var.getPhotoImage().N0;
            float f10 = vd2Var.getPhotoImage().O0;
            f = 0.0f;
            int i9 = 0;
            for (int i10 = 4; i9 < i10; i10 = 4) {
                iArr[i9] = vd2Var.getPhotoImage().X0[i9];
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
        R(ig9Var);
        int i11 = i3 - i8;
        int i12 = i4 - translationY;
        if (i12 != 0) {
            view2.setTranslationY(-i12);
        }
        float f11 = f2;
        pm1 pm1Var2 = pm1Var;
        yc2 yc2Var = new yc2(ig9Var, i8, translationY, i3, i4);
        if (vd2Var != null) {
            ce2 transitionParams = vd2Var.getTransitionParams();
            transitionParams.getClass();
            int[] iArr2 = transitionParams.u0;
            Rect rect = transitionParams.E0;
            ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
            if (i11 != 0) {
                vd2Var.setAnimationOffsetX(-i11);
            }
            boolean z2 = t89Var instanceof xc2;
            hf9 hf9Var = this.G;
            if (z2) {
                ImageReceiver photoImage = vd2Var.getPhotoImage();
                view = view2;
                xc2 xc2Var = (xc2) t89Var;
                i6 = i11;
                boolean z3 = (!transitionParams.w0 || xc2Var.h == f || xc2Var.g == f) ? false : true;
                yc2Var.n = z3;
                if (z3) {
                    hf9Var.setClipChildren(false);
                    hf9Var.invalidate();
                    transitionParams.g0 = true;
                    if (vd2Var.getMessageObject().h4()) {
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
                    float f13 = xc2Var.e;
                    if (f12 == f13 && transitionParams.o0 == xc2Var.f && transitionParams.q0 == xc2Var.h && transitionParams.p0 == xc2Var.g && !transitionParams.C0) {
                        transitionParams.g0 = false;
                        yc2Var.n = false;
                    } else {
                        yc2Var.o = f13;
                        yc2Var.p = xc2Var.f;
                        yc2Var.q = xc2Var.g;
                        yc2Var.r = xc2Var.h;
                        if (currentMessagesGroup != null) {
                            boolean z4 = currentMessagesGroup.c;
                            ja7 ja7Var = currentMessagesGroup.m;
                            boolean z5 = ja7Var.o;
                            if (z4 != z5) {
                                ja7Var.n = z5 ? 1.0f : f;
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
                        vd2Var.u3(yc2Var.o, yc2Var.p, yc2Var.q, yc2Var.r);
                    }
                }
                if (currentMessagesGroup == null && transitionParams.w0) {
                    if ((P3 = vd2Var.getMessageObject().P3())) {
                        yc2Var.v = vd2Var.getBackgroundDrawableBottom() - rect.bottom;
                        yc2Var.u = vd2Var.getBackgroundDrawableTop() - rect.top;
                        if (vd2Var.a7 == transitionParams.F0) {
                            yc2Var.s = vd2Var.getBackgroundDrawableLeft() - rect.left;
                            yc2Var.t = vd2Var.getBackgroundDrawableRight() - rect.right;
                        } else if (P3) {
                            yc2Var.s = vd2Var.getBackgroundDrawableLeft() - rect.left;
                        } else {
                            yc2Var.t = vd2Var.getBackgroundDrawableRight() - rect.right;
                        }
                        yc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -yc2Var.s;
                        transitionParams.i0 = -yc2Var.t;
                        transitionParams.k0 = -yc2Var.u;
                        transitionParams.j0 = -yc2Var.v;
                        hf9Var.setClipChildren(false);
                        hf9Var.invalidate();
                    } else {
                        yc2Var.v = vd2Var.getBackgroundDrawableBottom() - rect.bottom;
                        yc2Var.u = vd2Var.getBackgroundDrawableTop() - rect.top;
                        if (vd2Var.a7 == transitionParams.F0) {
                        }
                        yc2Var.l = true;
                        transitionParams.x0 = true;
                        transitionParams.h0 = -yc2Var.s;
                        transitionParams.i0 = -yc2Var.t;
                        transitionParams.k0 = -yc2Var.u;
                        transitionParams.j0 = -yc2Var.v;
                        hf9Var.setClipChildren(false);
                        hf9Var.invalidate();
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
                    hf9 hf9Var2 = (hf9) view.getParent();
                    ja7 ja7Var2 = currentMessagesGroup.m;
                    boolean z6 = true;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    while (i15 < hf9Var2.getChildCount()) {
                        View childAt = hf9Var2.getChildAt(i15);
                        if (childAt instanceof vd2) {
                            vd2 vd2Var3 = (vd2) childAt;
                            if (vd2Var3.getCurrentMessagesGroup() == currentMessagesGroup && !vd2Var3.getMessageObject().Z) {
                                int backgroundDrawableLeft = vd2Var3.getBackgroundDrawableLeft() + vd2Var3.getLeft();
                                ka7Var = currentMessagesGroup;
                                int backgroundDrawableRight = vd2Var3.getBackgroundDrawableRight() + vd2Var3.getLeft();
                                i7 = i15;
                                int backgroundDrawableTop = vd2Var3.getBackgroundDrawableTop() + vd2Var3.getPaddingTop() + vd2Var3.getTop();
                                int backgroundDrawableBottom = vd2Var3.getBackgroundDrawableBottom() + vd2Var3.getPaddingTop() + vd2Var3.getTop();
                                if (i18 == 0 || backgroundDrawableLeft < i18) {
                                    i18 = backgroundDrawableLeft;
                                }
                                if (i19 == 0 || backgroundDrawableRight > i19) {
                                    i19 = backgroundDrawableRight;
                                }
                                if (vd2Var3.getTransitionParams().w0 || ja7Var2.p) {
                                    if (i16 == 0 || backgroundDrawableTop < i16) {
                                        i16 = backgroundDrawableTop;
                                    }
                                    if (i17 == 0 || backgroundDrawableBottom > i17) {
                                        i17 = backgroundDrawableBottom;
                                    }
                                    z6 = false;
                                }
                                i15 = i7 + 1;
                                currentMessagesGroup = ka7Var;
                            }
                        }
                        ka7Var = currentMessagesGroup;
                        i7 = i15;
                        i15 = i7 + 1;
                        currentMessagesGroup = ka7Var;
                    }
                    ja7Var2.p = false;
                    if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
                        yc2Var.j = false;
                        ja7Var2.j = false;
                    } else {
                        int i20 = (-i16) + ja7Var2.b;
                        yc2Var.f = i20;
                        int i21 = (-i17) + ja7Var2.d;
                        yc2Var.g = i21;
                        int i22 = (-i18) + ja7Var2.a;
                        yc2Var.h = i22;
                        int i23 = (-i19) + ja7Var2.c;
                        yc2Var.i = i23;
                        yc2Var.j = true;
                        ja7Var2.j = true;
                        ja7Var2.f = i20;
                        ja7Var2.h = i21;
                        ja7Var2.e = i22;
                        ja7Var2.g = i23;
                        ja7Var2.n = ja7Var2.o ? 1.0f : f;
                        hf9Var2.setClipChildren(false);
                        hf9Var2.invalidate();
                    }
                    ja7Var2.i = z6;
                }
            }
            Integer valueOf = Integer.valueOf(vd2Var.getMessageObject().f1());
            HashMap hashMap = this.H;
            ka7 ka7Var2 = (ka7) hashMap.get(valueOf);
            if (ka7Var2 != null) {
                ja7 ja7Var3 = ka7Var2.m;
                hashMap.remove(Integer.valueOf(vd2Var.getMessageObject().f1()));
                if (transitionParams.w0) {
                    int backgroundDrawableLeft2 = vd2Var.getBackgroundDrawableLeft() + vd2Var.getLeft();
                    int backgroundDrawableRight2 = vd2Var.getBackgroundDrawableRight() + vd2Var.getLeft();
                    int backgroundDrawableTop2 = vd2Var.getBackgroundDrawableTop() + vd2Var.getPaddingTop() + vd2Var.getTop();
                    int backgroundDrawableBottom2 = vd2Var.getBackgroundDrawableBottom() + vd2Var.getPaddingTop() + vd2Var.getTop();
                    yc2Var.w = true;
                    transitionParams.x0 = true;
                    yc2Var.s = backgroundDrawableLeft2 - ja7Var3.a;
                    yc2Var.t = backgroundDrawableRight2 - ja7Var3.c;
                    yc2Var.u = backgroundDrawableTop2 - ja7Var3.b;
                    yc2Var.v = backgroundDrawableBottom2 - ja7Var3.d;
                    yc2Var.l = false;
                    transitionParams.h0 = (int) ((-r6) - vd2Var.getAnimationOffsetX());
                    transitionParams.i0 = (int) ((-yc2Var.t) - vd2Var.getAnimationOffsetX());
                    transitionParams.k0 = (int) ((-yc2Var.u) - vd2Var.getTranslationY());
                    transitionParams.j0 = (int) ((-yc2Var.v) - vd2Var.getTranslationY());
                    transitionParams.D0 = true;
                    hf9Var.setClipChildren(false);
                    hf9Var.invalidate();
                } else {
                    ja7Var3.i = true;
                }
            }
            ha7 ha7Var = vd2Var.L;
            if (transitionParams.z0 != (vd2Var.E6 || vd2Var.J || (ha7Var != null && (ha7Var.l & 8) == 0 && vd2Var.K.i))) {
                z = true;
                yc2Var.k = true;
                f6 = f;
                transitionParams.A0 = f6;
            } else {
                f6 = f;
                z = true;
            }
            boolean a = transitionParams.a();
            yc2Var.m = a;
            if (a) {
                transitionParams.h = z;
                transitionParams.L1 = f6;
            }
            if (i6 == 0 && i12 == 0 && !yc2Var.n && !yc2Var.w && !yc2Var.j && !yc2Var.k && !yc2Var.l && !a) {
                v(ig9Var);
                return false;
            }
        } else if (pm1Var2 != null) {
            om1 transitionParams2 = pm1Var2.getTransitionParams();
            transitionParams2.getClass();
            if (i11 != 0) {
                view2.setTranslationX(-i11);
            }
            boolean a2 = !transitionParams2.a ? false : transitionParams2.d.E0.a();
            yc2Var.m = a2;
            if (a2) {
                transitionParams2.b = true;
                transitionParams2.c = 0.0f;
            }
            if (i11 == 0 && i12 == 0 && !a2) {
                v(ig9Var);
                return false;
            }
        } else if (view2 instanceof mr0) {
            ((mr0) view2).setAnimating(true);
        } else if (view2 instanceof wjc) {
            ((wjc) view2).setAnimating(true);
        } else if (i11 != 0) {
            view2.setTranslationX(-i11);
        } else if (i12 == 0) {
            v(ig9Var);
            return false;
        }
        this.r.add(yc2Var);
        F();
        return true;
    }

    @Override // je3, oua
    public final void s(ig9 ig9Var, t89 t89Var) {
        if (o21.a) {
            mf4.b("animate remove");
        }
        super.s(ig9Var, t89Var);
        View view = ig9Var.a;
        if (t89Var != null) {
            int i = t89Var.c;
            int top = view.getTop();
            int left = view.getLeft() - t89Var.b;
            if (top - i != 0) {
                view.setTranslationY(-r0);
            }
            if (!(view instanceof vd2)) {
                if (left != 0) {
                    view.setTranslationX(-left);
                    return;
                }
                return;
            }
            vd2 vd2Var = (vd2) view;
            if (left != 0) {
                vd2Var.setAnimationOffsetX(-left);
            }
            if (t89Var instanceof xc2) {
                xc2 xc2Var = (xc2) t89Var;
                vd2Var.u3(xc2Var.e, xc2Var.f, xc2Var.g, xc2Var.h);
            }
        }
    }
}
