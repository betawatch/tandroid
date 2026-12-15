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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wz5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public jj5 c;
    public boolean d;
    public final /* synthetic */ xz5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz5(xz5 xz5Var, Context context) {
        super(context);
        this.e = xz5Var;
        this.b = new ArrayList();
    }

    public final void a(jj5 jj5Var, boolean z) {
        byte b = 1;
        this.d = true;
        xz5 xz5Var = this.e;
        xz5Var.V1.k(jj5Var.getUid(), jj5Var);
        AnimatorSet animatorSet = xz5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            xz5Var.T1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            xz5Var.T1 = animatorSet2;
            animatorSet2.addListener(new vz5(this, b));
            xz5Var.T1.setDuration(150L);
            xz5Var.T1.setInterpolator(f73.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(jj5Var, (Property<jj5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(jj5Var, (Property<jj5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(jj5Var, (Property<jj5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(jj5Var);
    }

    public final void b(jj5 jj5Var) {
        this.d = false;
        xz5 xz5Var = this.e;
        xz5Var.V1.l(jj5Var.getUid());
        jj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = xz5Var.T1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            xz5Var.T1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        xz5Var.T1 = animatorSet2;
        animatorSet2.addListener(new v5((Object) this, (Object) jj5Var, (byte) 29));
        xz5Var.T1.setDuration(150L);
        this.c = jj5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<jj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<jj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<jj5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        fh9 M;
        AnimatorSet animatorSet;
        jd jdVar;
        int i3;
        xz5 xz5Var = this.e;
        jd jdVar2 = xz5Var.L1;
        xc9 xc9Var = xz5Var.j1;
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
            if (childAt instanceof jj5) {
                jdVar = jdVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M2) {
                    M3 = qs9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M2) {
                    M4 = qs9.v(8.0f, childAt.getMeasuredHeight(), M4);
                    i6 = 0;
                }
                int M5 = bm.M(13.0f) + i5;
                if (!this.a) {
                    jj5 jj5Var = this.c;
                    if (childAt == jj5Var) {
                        childAt.setTranslationX(bm.M(13.0f) + i6);
                        childAt.setTranslationY(M4);
                    } else if (jj5Var != null) {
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
                    i5 = qs9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = qs9.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                jdVar = jdVar2;
            }
            i4++;
            jdVar2 = jdVar;
        }
        jd jdVar3 = jdVar2;
        int M6 = bm.M(42.0f) + M4;
        final int M7 = bm.M(42.0f) + M3;
        int min = xz5Var.c2 != null ? xz5Var.W1 ? Math.min(xz5Var.i2, M7) : 0 : o40.d(52.0f, Math.min(xz5Var.i2, M7), 0);
        int i7 = xz5Var.k2;
        int M8 = (xz5Var.c2 != null || xz5Var.V1.m() <= 0) ? 0 : bm.M(56.0f);
        xz5Var.k2 = M8;
        if (min != xz5Var.e2 || i7 != M8) {
            xz5Var.e2 = min;
            if (xc9Var.getAdapter() != null && xc9Var.getAdapter().b() > 0 && (M = xc9Var.M(0)) != null) {
                xc9Var.getAdapter().g(0);
                xz5Var.H1.g1(0, M.a.getTop() - xc9Var.getPaddingTop());
                if (xc9Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new lf0(this, (byte) 6));
                    ofFloat.setDuration(xc9Var.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(xz5Var.i2, M7);
        int i8 = xz5Var.a2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new nd4((Object) this, (byte) 23));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M7 > xz5Var.i2) {
                final byte b = 0;
                bm.f3(new Runnable(this) { // from class: uz5
                    public final /* synthetic */ wz5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M7;
                        wz5 wz5Var = this.b;
                        switch (b2) {
                            case 0:
                                xz5 xz5Var2 = wz5Var.e;
                                xz5Var2.L1.smoothScrollTo(0, i9 - xz5Var2.i2);
                                break;
                            default:
                                xz5 xz5Var3 = wz5Var.e;
                                xz5Var3.L1.smoothScrollTo(0, i9 - xz5Var3.i2);
                                break;
                        }
                    }
                });
            }
        } else if (jdVar3.getMeasuredHeight() + jdVar3.getScrollY() > M7) {
            final byte b2 = 1;
            bm.f3(new Runnable(this) { // from class: uz5
                public final /* synthetic */ wz5 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M7;
                    wz5 wz5Var = this.b;
                    switch (b22) {
                        case 0:
                            xz5 xz5Var2 = wz5Var.e;
                            xz5Var2.L1.smoothScrollTo(0, i9 - xz5Var2.i2);
                            break;
                        default:
                            xz5 xz5Var3 = wz5Var.e;
                            xz5Var3.L1.smoothScrollTo(0, i9 - xz5Var3.i2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = xz5Var.T1) != null) {
            animatorSet.playTogether(arrayList);
            xz5Var.T1.addListener(new vz5(this, (byte) 0));
            xz5Var.T1.start();
            this.a = true;
        }
        if (xz5Var.T1 == null) {
            xz5Var.a2 = min2;
            xz5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M7, M6));
        xc9Var.setTranslationY(0.0f);
    }
}
