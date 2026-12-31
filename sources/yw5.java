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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yw5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public sg5 c;
    public boolean d;
    public final /* synthetic */ zw5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw5(zw5 zw5Var, Context context) {
        super(context);
        this.e = zw5Var;
        this.b = new ArrayList();
    }

    public final void a(sg5 sg5Var, boolean z) {
        byte b = 1;
        this.d = true;
        zw5 zw5Var = this.e;
        zw5Var.Y1.k(sg5Var.getUid(), sg5Var);
        AnimatorSet animatorSet = zw5Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            zw5Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            zw5Var.W1 = animatorSet2;
            animatorSet2.addListener(new xw5(this, b));
            zw5Var.W1.setDuration(150L);
            zw5Var.W1.setInterpolator(t43.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(sg5Var, (Property<sg5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(sg5Var, (Property<sg5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(sg5Var, (Property<sg5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(sg5Var);
    }

    public final void b(sg5 sg5Var) {
        this.d = false;
        zw5 zw5Var = this.e;
        zw5Var.Y1.l(sg5Var.getUid());
        sg5Var.setOnClickListener(null);
        AnimatorSet animatorSet = zw5Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            zw5Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        zw5Var.W1 = animatorSet2;
        animatorSet2.addListener(new w5((Object) this, (Object) sg5Var, (byte) 29));
        zw5Var.W1.setDuration(150L);
        this.c = sg5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<sg5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<sg5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<sg5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        rc9 N;
        AnimatorSet animatorSet;
        je jeVar;
        int i3;
        zw5 zw5Var = this.e;
        je jeVar2 = zw5Var.O1;
        u98 u98Var = zw5Var.m1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - pm.M(26.0f);
        int M2 = pm.M(10.0f);
        int M3 = pm.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof sg5) {
                jeVar = jeVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = dd8.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = dd8.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = pm.M(13.0f) + i5;
                if (!this.a) {
                    sg5 sg5Var = this.c;
                    if (childAt == sg5Var) {
                        childAt.setTranslationX(pm.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (sg5Var != null) {
                        float f = M4;
                        if (childAt.getTranslationX() != f) {
                            i3 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.TRANSLATION_X, f));
                        } else {
                            i3 = 1;
                        }
                        float f2 = M2;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr = new float[i3];
                            fArr[0] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.TRANSLATION_Y, fArr));
                        }
                    } else {
                        childAt.setTranslationX(M4);
                        childAt.setTranslationY(M2);
                    }
                }
                if (childAt != this.c) {
                    i5 = dd8.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = dd8.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                jeVar = jeVar2;
            }
            i4++;
            jeVar2 = jeVar;
        }
        je jeVar3 = jeVar2;
        int M5 = pm.M(42.0f) + M3;
        final int M6 = pm.M(42.0f) + M2;
        int min = zw5Var.f2 != null ? zw5Var.Z1 ? Math.min(zw5Var.l2, M6) : 0 : c50.d(52.0f, Math.min(zw5Var.l2, M6), 0);
        int i7 = zw5Var.n2;
        int M7 = (zw5Var.f2 != null || zw5Var.Y1.m() <= 0) ? 0 : pm.M(56.0f);
        zw5Var.n2 = M7;
        if (min != zw5Var.h2 || i7 != M7) {
            zw5Var.h2 = min;
            if (u98Var.getAdapter() != null && u98Var.getAdapter().b() > 0 && (N = u98Var.N(0)) != null) {
                u98Var.getAdapter().g(0);
                zw5Var.K1.g1(0, N.a.getTop() - u98Var.getPaddingTop());
                if (u98Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new vf0(this, (byte) 5));
                    ofFloat.setDuration(u98Var.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(zw5Var.l2, M6);
        int i8 = zw5Var.d2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new nb4((Object) this, (byte) 26));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > zw5Var.l2) {
                final byte b = 0;
                pm.h3(new Runnable(this) { // from class: ww5
                    public final /* synthetic */ yw5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        yw5 yw5Var = this.b;
                        switch (b2) {
                            case 0:
                                zw5 zw5Var2 = yw5Var.e;
                                zw5Var2.O1.smoothScrollTo(0, i9 - zw5Var2.l2);
                                break;
                            default:
                                zw5 zw5Var3 = yw5Var.e;
                                zw5Var3.O1.smoothScrollTo(0, i9 - zw5Var3.l2);
                                break;
                        }
                    }
                });
            }
        } else if (jeVar3.getMeasuredHeight() + jeVar3.getScrollY() > M6) {
            final byte b2 = 1;
            pm.h3(new Runnable(this) { // from class: ww5
                public final /* synthetic */ yw5 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    yw5 yw5Var = this.b;
                    switch (b22) {
                        case 0:
                            zw5 zw5Var2 = yw5Var.e;
                            zw5Var2.O1.smoothScrollTo(0, i9 - zw5Var2.l2);
                            break;
                        default:
                            zw5 zw5Var3 = yw5Var.e;
                            zw5Var3.O1.smoothScrollTo(0, i9 - zw5Var3.l2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = zw5Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            zw5Var.W1.addListener(new xw5(this, (byte) 0));
            zw5Var.W1.start();
            this.a = true;
        }
        if (zw5Var.W1 == null) {
            zw5Var.d2 = min2;
            zw5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        u98Var.setTranslationY(0.0f);
    }
}
