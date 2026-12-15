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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yz5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public lj5 c;
    public boolean d;
    public final /* synthetic */ zz5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz5(zz5 zz5Var, Context context) {
        super(context);
        this.e = zz5Var;
        this.b = new ArrayList();
    }

    public final void a(lj5 lj5Var, boolean z) {
        byte b = 1;
        this.d = true;
        zz5 zz5Var = this.e;
        zz5Var.V1.k(lj5Var.getUid(), lj5Var);
        AnimatorSet animatorSet = zz5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            zz5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            zz5Var.T1 = animatorSet2;
            animatorSet2.addListener(new xz5(this, b));
            zz5Var.T1.setDuration(150L);
            zz5Var.T1.setInterpolator(f73.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(lj5Var, (Property<lj5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(lj5Var, (Property<lj5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(lj5Var, (Property<lj5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(lj5Var);
    }

    public final void b(lj5 lj5Var) {
        this.d = false;
        zz5 zz5Var = this.e;
        zz5Var.V1.l(lj5Var.getUid());
        lj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = zz5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            zz5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        zz5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5((Object) this, (Object) lj5Var, (byte) 29));
        zz5Var.T1.setDuration(150L);
        this.c = lj5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<lj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<lj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<lj5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        hh9 M;
        AnimatorSet animatorSet;
        jd jdVar;
        int i3;
        zz5 zz5Var = this.e;
        jd jdVar2 = zz5Var.L1;
        zc9 zc9Var = zz5Var.j1;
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
            if (childAt instanceof lj5) {
                jdVar = jdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M2) {
                    M3 = ss9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M2) {
                    M4 = ss9.v(8.0f, childAt.getMeasuredHeight(), M4);
                    i6 = 0;
                }
                int M5 = bm.M(13.0f) + i5;
                if (!this.a) {
                    lj5 lj5Var = this.c;
                    if (childAt == lj5Var) {
                        childAt.setTranslationX(bm.M(13.0f) + i6);
                        childAt.setTranslationY(M4);
                    } else if (lj5Var != null) {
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
                    i5 = ss9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = ss9.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                jdVar = jdVar2;
            }
            i4++;
            jdVar2 = jdVar;
        }
        jd jdVar3 = jdVar2;
        int M6 = bm.M(42.0f) + M4;
        final int M7 = bm.M(42.0f) + M3;
        int min = zz5Var.c2 != null ? zz5Var.W1 ? Math.min(zz5Var.i2, M7) : 0 : o40.d(52.0f, Math.min(zz5Var.i2, M7), 0);
        int i7 = zz5Var.k2;
        int M8 = (zz5Var.c2 != null || zz5Var.V1.m() <= 0) ? 0 : bm.M(56.0f);
        zz5Var.k2 = M8;
        if (min != zz5Var.e2 || i7 != M8) {
            zz5Var.e2 = min;
            if (zc9Var.getAdapter() != null && zc9Var.getAdapter().b() > 0 && (M = zc9Var.M(0)) != null) {
                zc9Var.getAdapter().g(0);
                zz5Var.H1.g1(0, M.a.getTop() - zc9Var.getPaddingTop());
                if (zc9Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new lf0(this, (byte) 6));
                    ofFloat.setDuration(zc9Var.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(zz5Var.i2, M7);
        int i8 = zz5Var.a2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new nd4((Object) this, (byte) 23));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M7 > zz5Var.i2) {
                final byte b = 0;
                bm.f3(new Runnable(this) { // from class: wz5
                    public final /* synthetic */ yz5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M7;
                        yz5 yz5Var = this.b;
                        switch (b2) {
                            case 0:
                                zz5 zz5Var2 = yz5Var.e;
                                zz5Var2.L1.smoothScrollTo(0, i9 - zz5Var2.i2);
                                break;
                            default:
                                zz5 zz5Var3 = yz5Var.e;
                                zz5Var3.L1.smoothScrollTo(0, i9 - zz5Var3.i2);
                                break;
                        }
                    }
                });
            }
        } else if (jdVar3.getMeasuredHeight() + jdVar3.getScrollY() > M7) {
            final byte b2 = 1;
            bm.f3(new Runnable(this) { // from class: wz5
                public final /* synthetic */ yz5 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M7;
                    yz5 yz5Var = this.b;
                    switch (b22) {
                        case 0:
                            zz5 zz5Var2 = yz5Var.e;
                            zz5Var2.L1.smoothScrollTo(0, i9 - zz5Var2.i2);
                            break;
                        default:
                            zz5 zz5Var3 = yz5Var.e;
                            zz5Var3.L1.smoothScrollTo(0, i9 - zz5Var3.i2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = zz5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            zz5Var.T1.addListener(new xz5(this, (byte) 0));
            zz5Var.T1.start();
            this.a = true;
        }
        if (zz5Var.T1 == null) {
            zz5Var.a2 = min2;
            zz5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M7, M6));
        zc9Var.setTranslationY(0.0f);
    }
}
