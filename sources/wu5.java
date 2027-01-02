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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wu5 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public we5 c;
    public boolean d;
    public final /* synthetic */ xu5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu5(xu5 xu5Var, Context context) {
        super(context);
        this.e = xu5Var;
        this.b = new ArrayList();
    }

    public final void a(we5 we5Var, boolean z) {
        byte b = 1;
        this.d = true;
        xu5 xu5Var = this.e;
        xu5Var.Y1.k(we5Var.getUid(), we5Var);
        AnimatorSet animatorSet = xu5Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            xu5Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            xu5Var.W1 = animatorSet2;
            animatorSet2.addListener(new vu5(this, b));
            xu5Var.W1.setDuration(150L);
            xu5Var.W1.setInterpolator(q33.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(we5Var);
    }

    public final void b(we5 we5Var) {
        this.d = false;
        xu5 xu5Var = this.e;
        xu5Var.Y1.l(we5Var.getUid());
        we5Var.setOnClickListener(null);
        AnimatorSet animatorSet = xu5Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            xu5Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        xu5Var.W1 = animatorSet2;
        animatorSet2.addListener(new w5((Object) this, (Object) we5Var, (byte) 29));
        xu5Var.W1.setDuration(150L);
        this.c = we5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<we5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<we5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<we5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        z89 N;
        AnimatorSet animatorSet;
        je jeVar;
        int i3;
        xu5 xu5Var = this.e;
        je jeVar2 = xu5Var.O1;
        b78 b78Var = xu5Var.m1;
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
            if (childAt instanceof we5) {
                jeVar = jeVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = s98.u(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = s98.u(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = pm.M(13.0f) + i5;
                if (!this.a) {
                    we5 we5Var = this.c;
                    if (childAt == we5Var) {
                        childAt.setTranslationX(pm.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (we5Var != null) {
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
                    i5 = s98.u(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = s98.u(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                jeVar = jeVar2;
            }
            i4++;
            jeVar2 = jeVar;
        }
        je jeVar3 = jeVar2;
        int M5 = pm.M(42.0f) + M3;
        final int M6 = pm.M(42.0f) + M2;
        int min = xu5Var.f2 != null ? xu5Var.Z1 ? Math.min(xu5Var.l2, M6) : 0 : b50.d(52.0f, Math.min(xu5Var.l2, M6), 0);
        int i7 = xu5Var.n2;
        int M7 = (xu5Var.f2 != null || xu5Var.Y1.m() <= 0) ? 0 : pm.M(56.0f);
        xu5Var.n2 = M7;
        if (min != xu5Var.h2 || i7 != M7) {
            xu5Var.h2 = min;
            if (b78Var.getAdapter() != null && b78Var.getAdapter().b() > 0 && (N = b78Var.N(0)) != null) {
                b78Var.getAdapter().g(0);
                xu5Var.K1.g1(0, N.a.getTop() - b78Var.getPaddingTop());
                if (b78Var.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new uf0(this, (byte) 5));
                    ofFloat.setDuration(b78Var.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(xu5Var.l2, M6);
        int i8 = xu5Var.d2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new v94((Object) this, (byte) 26));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > xu5Var.l2) {
                final byte b = 0;
                pm.h3(new Runnable(this) { // from class: uu5
                    public final /* synthetic */ wu5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        wu5 wu5Var = this.b;
                        switch (b2) {
                            case 0:
                                xu5 xu5Var2 = wu5Var.e;
                                xu5Var2.O1.smoothScrollTo(0, i9 - xu5Var2.l2);
                                break;
                            default:
                                xu5 xu5Var3 = wu5Var.e;
                                xu5Var3.O1.smoothScrollTo(0, i9 - xu5Var3.l2);
                                break;
                        }
                    }
                });
            }
        } else if (jeVar3.getMeasuredHeight() + jeVar3.getScrollY() > M6) {
            final byte b2 = 1;
            pm.h3(new Runnable(this) { // from class: uu5
                public final /* synthetic */ wu5 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    wu5 wu5Var = this.b;
                    switch (b22) {
                        case 0:
                            xu5 xu5Var2 = wu5Var.e;
                            xu5Var2.O1.smoothScrollTo(0, i9 - xu5Var2.l2);
                            break;
                        default:
                            xu5 xu5Var3 = wu5Var.e;
                            xu5Var3.O1.smoothScrollTo(0, i9 - xu5Var3.l2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = xu5Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            xu5Var.W1.addListener(new vu5(this, (byte) 0));
            xu5Var.W1.start();
            this.a = true;
        }
        if (xu5Var.W1 == null) {
            xu5Var.d2 = min2;
            xu5Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        b78Var.setTranslationY(0.0f);
    }
}
