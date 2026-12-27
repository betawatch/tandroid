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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z56 extends ViewGroup {
    public boolean a;
    public final ArrayList b;
    public ap5 c;
    public boolean d;
    public final /* synthetic */ a66 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z56(a66 a66Var, Context context) {
        super(context);
        this.e = a66Var;
        this.b = new ArrayList();
    }

    public final void a(ap5 ap5Var, boolean z) {
        byte b = 1;
        this.d = true;
        a66 a66Var = this.e;
        a66Var.Y1.k(ap5Var.getUid(), ap5Var);
        AnimatorSet animatorSet = a66Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            a66Var.W1.cancel();
        }
        this.a = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            a66Var.W1 = animatorSet2;
            animatorSet2.addListener(new y56(this, b));
            a66Var.W1.setDuration(150L);
            a66Var.W1.setInterpolator(c93.f);
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.ALPHA, 0.0f, 1.0f));
        }
        addView(ap5Var);
    }

    public final void b(ap5 ap5Var) {
        this.d = false;
        a66 a66Var = this.e;
        a66Var.Y1.l(ap5Var.getUid());
        ap5Var.setOnClickListener(null);
        AnimatorSet animatorSet = a66Var.W1;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            a66Var.W1.cancel();
        }
        this.a = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        a66Var.W1 = animatorSet2;
        animatorSet2.addListener(new v5((Object) this, (Object) ap5Var, (byte) 29));
        a66Var.W1.setDuration(150L);
        this.c = ap5Var;
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<ap5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<ap5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.c, (Property<ap5, Float>) View.ALPHA, 1.0f, 0.0f));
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
        qo9 N;
        AnimatorSet animatorSet;
        le leVar;
        int i3;
        a66 a66Var = this.e;
        le leVar2 = a66Var.O1;
        uca ucaVar = a66Var.m1;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - an.M(26.0f);
        int M2 = an.M(10.0f);
        int M3 = an.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof ap5) {
                leVar = leVar2;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(32.0f), TLObject.FLAG_30));
                if (childAt != this.c && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = dd9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = dd9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = an.M(13.0f) + i5;
                if (!this.a) {
                    ap5 ap5Var = this.c;
                    if (childAt == ap5Var) {
                        childAt.setTranslationX(an.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (ap5Var != null) {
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
                    i5 = dd9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = dd9.v(9.0f, childAt.getMeasuredWidth(), i6);
            } else {
                leVar = leVar2;
            }
            i4++;
            leVar2 = leVar;
        }
        le leVar3 = leVar2;
        int M5 = an.M(42.0f) + M3;
        final int M6 = an.M(42.0f) + M2;
        int min = a66Var.f2 != null ? a66Var.Z1 ? Math.min(a66Var.l2, M6) : 0 : w50.d(52.0f, Math.min(a66Var.l2, M6), 0);
        int i7 = a66Var.n2;
        int M7 = (a66Var.f2 != null || a66Var.Y1.m() <= 0) ? 0 : an.M(56.0f);
        a66Var.n2 = M7;
        if (min != a66Var.h2 || i7 != M7) {
            a66Var.h2 = min;
            if (ucaVar.getAdapter() != null && ucaVar.getAdapter().b() > 0 && (N = ucaVar.N(0)) != null) {
                ucaVar.getAdapter().g(0);
                a66Var.K1.g1(0, N.a.getTop() - ucaVar.getPaddingTop());
                if (ucaVar.getItemAnimator() != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ug0(this, (byte) 5));
                    ofFloat.setDuration(ucaVar.getItemAnimator().i()).start();
                }
            }
        }
        int min2 = Math.min(a66Var.l2, M6);
        int i8 = a66Var.d2;
        if (i8 != min2) {
            ValueAnimator ofInt = ValueAnimator.ofInt(i8, min2);
            ofInt.addUpdateListener(new fh4((Object) this, (byte) 26));
            arrayList.add(ofInt);
        }
        if (this.d) {
            if (M6 > a66Var.l2) {
                final byte b = 0;
                an.h3(new Runnable(this) { // from class: x56
                    public final /* synthetic */ z56 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        int i9 = M6;
                        z56 z56Var = this.b;
                        switch (b2) {
                            case 0:
                                a66 a66Var2 = z56Var.e;
                                a66Var2.O1.smoothScrollTo(0, i9 - a66Var2.l2);
                                break;
                            default:
                                a66 a66Var3 = z56Var.e;
                                a66Var3.O1.smoothScrollTo(0, i9 - a66Var3.l2);
                                break;
                        }
                    }
                });
            }
        } else if (leVar3.getMeasuredHeight() + leVar3.getScrollY() > M6) {
            final byte b2 = 1;
            an.h3(new Runnable(this) { // from class: x56
                public final /* synthetic */ z56 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    int i9 = M6;
                    z56 z56Var = this.b;
                    switch (b22) {
                        case 0:
                            a66 a66Var2 = z56Var.e;
                            a66Var2.O1.smoothScrollTo(0, i9 - a66Var2.l2);
                            break;
                        default:
                            a66 a66Var3 = z56Var.e;
                            a66Var3.O1.smoothScrollTo(0, i9 - a66Var3.l2);
                            break;
                    }
                }
            });
        }
        if (!this.a && (animatorSet = a66Var.W1) != null) {
            animatorSet.playTogether(arrayList);
            a66Var.W1.addListener(new y56(this, (byte) 0));
            a66Var.W1.start();
            this.a = true;
        }
        if (a66Var.W1 == null) {
            a66Var.d2 = min2;
            a66Var.b.invalidate();
        }
        setMeasuredDimension(size, Math.max(M6, M5));
        ucaVar.setTranslationY(0.0f);
    }
}
