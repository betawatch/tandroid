// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vz5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public ij5 c;
    public boolean d;
    public final /* synthetic */ wz5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz5(wz5 wz5Var, Context context) {
        super(context);
        this.e = wz5Var;
        this.b = new ArrayList();
    }

    public final void a(ij5 ij5Var, boolean z) {
        byte b = 1;
        this.d = true;
        wz5 wz5Var = this.e;
        wz5Var.V1.k(ij5Var.getUid(), ij5Var);
        AnimatorSet animatorSet = wz5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            wz5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            wz5Var.T1 = animatorSet2;
            animatorSet2.addListener(new uz5(this, b));
            wz5Var.T1.setDuration(150L);
            wz5Var.T1.setInterpolator(f73.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(ij5Var, (Property<ij5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ij5Var, (Property<ij5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ij5Var, (Property<ij5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(ij5Var);
    }

    public final void b(ij5 ij5Var) {
        this.d = false;
        wz5 wz5Var = this.e;
        wz5Var.V1.l(ij5Var.getUid());
        ij5Var.setOnClickListener(null);
        AnimatorSet animatorSet = wz5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            wz5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        wz5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5((Object) this, (Object) ij5Var, (byte) 29));
        wz5Var.T1.setDuration(150L);
        this.c = ij5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<ij5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<ij5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<ij5, Float>) View.ALPHA, 1.0f, 0.0f));
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        eh9 M;
        AnimatorSet animatorSet;
        jd jdVar;
        int i3;
        wz5 wz5Var = this.e;
        jd jdVar2 = wz5Var.L1;
        wc9 wc9Var = wz5Var.j1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M2 = size - bm.M(26.0f);
        int M3 = bm.M(10.0f);
        int M4 = bm.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof ij5) {
                jdVar = jdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M2) {
                    M3 = ps9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M2) {
                    M4 = ps9.v(8.0f, childAt.getMeasuredHeight(), M4);
                    i6 = 0;
                }
                int M5 = bm.M(13.0f) + i5;
                if (!this.a) {
                    ij5 ij5Var = this.c;
                    if (childAt == ij5Var) {
                        childAt.setTranslationX(bm.M(13.0f) + i6);
                        childAt.setTranslationY(M4);
                    } else if (ij5Var != null) {
                        float f = M5;
                        if (childAt.getTranslationX() != f) {
                            i3 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.TRANSLATION_X, f));
                        } else {
                            i3 = 1;
                        }
                        float f2 = M3;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr = new float[i3];
                            fArr[0] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.TRANSLATION_Y, fArr));
                        }
                    } else {
                        childAt.setTranslationX(M5);
                        childAt.setTranslationY(M3);
                    }
                }
                if (childAt != this.c) {
                    i5 = ps9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = ps9.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                jdVar = jdVar2;
            }
            i4++;
            jdVar2 = jdVar;
        }
        jd jdVar3 = jdVar2;
        int M6 = bm.M(42.0f) + M4;
        final int M7 = bm.M(42.0f) + M3;
        int min = wz5Var.c2 != null ? wz5Var.W1 ? Math.min(wz5Var.i2, M7) : 0 : o40.d(52.0f, Math.min(wz5Var.i2, M7), 0);
        int i7 = wz5Var.k2;
        int M8 = (wz5Var.c2 != null || wz5Var.V1.m() <= 0) ? 0 : bm.M(56.0f);
        wz5Var.k2 = M8;
        if (min != wz5Var.e2 || i7 != M8) {
            wz5Var.e2 = min;
            if (wc9Var.getAdapter() != null && wc9Var.getAdapter().b() > 0 && (M = wc9Var.M(0)) != null) {
                wc9Var.getAdapter().g(0);
                wz5Var.H1.g1(0, M.a.getTop() - wc9Var.getPaddingTop());
                if (wc9Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new lf0(this, (byte) 6));
                    ofFloat.setDuration(wc9Var.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(wz5Var.i2, M7);
        int i8 = wz5Var.a2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new md4((Object) this, (byte) 23));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M7 > wz5Var.i2) {
                final byte b = 0;
                bm.f3(new Runnable(this) { // from class: tz5
                    public final /* synthetic */ vz5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M7;
                        vz5 vz5Var = this.b;
                        switch (b2) {
                            case 0:
                                wz5 wz5Var2 = vz5Var.e;
                                wz5Var2.L1.smoothScrollTo(0, i9 - wz5Var2.i2);
                                break;
                            default:
                                wz5 wz5Var3 = vz5Var.e;
                                wz5Var3.L1.smoothScrollTo(0, i9 - wz5Var3.i2);
                                break;
                        }
                    }
                });
            }
        } else if (jdVar3.getMeasuredHeight() + jdVar3.getScrollY() > M7) {
            final byte b2 = 1;
            bm.f3(new Runnable(this) { // from class: tz5
                public final /* synthetic */ vz5 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M7;
                    vz5 vz5Var = this.b;
                    switch (b22) {
                        case 0:
                            wz5 wz5Var2 = vz5Var.e;
                            wz5Var2.L1.smoothScrollTo(0, i9 - wz5Var2.i2);
                            break;
                        default:
                            wz5 wz5Var3 = vz5Var.e;
                            wz5Var3.L1.smoothScrollTo(0, i9 - wz5Var3.i2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = wz5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            wz5Var.T1.addListener(new uz5(this, (byte) 0));
            wz5Var.T1.start();
            this.a = true;
        }
        if (wz5Var.T1 == null) {
            wz5Var.a2 = min2;
            wz5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M7, M6));
        wc9Var.setTranslationY(0.0f);
    }
}
