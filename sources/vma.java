// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vma implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ yla a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ ln4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ uoa e;

    public vma(uoa uoaVar, yla ylaVar, SparseBooleanArray sparseBooleanArray, ln4 ln4Var, int i) {
        this.e = uoaVar;
        this.a = ylaVar;
        this.b = sparseBooleanArray;
        this.c = ln4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        uoa uoaVar = this.e;
        uoaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final yla ylaVar = this.a;
        sc9 adapter = ylaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == uoaVar.K || adapter == uoaVar.N || adapter == uoaVar.P || adapter == uoaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = ylaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int Q = uoa.Q(ylaVar.getChildAt(i));
                    if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                        uoaVar.S1.put(Q, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new h54(this, Q, ylaVar));
                        ofFloat.addListener(new pn(this, Q, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(ylaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / ylaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uma
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                yla ylaVar2 = ylaVar;
                                switch (b4) {
                                    case 0:
                                        if (ylaVar2.g1()) {
                                            ylaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (ylaVar2.g1()) {
                                            ylaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (ylaVar2.g1()) {
                                            ylaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    ylaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = ylaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = ylaVar.getChildAt(i2);
            ln4 ln4Var = this.c;
            if (childAt != ln4Var && RecyclerView.S(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(ylaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / ylaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uma
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        yla ylaVar2 = ylaVar;
                        switch (b4) {
                            case 0:
                                if (ylaVar2.g1()) {
                                    ylaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (ylaVar2.g1()) {
                                    ylaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (ylaVar2.g1()) {
                                    ylaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (ln4Var != null && ln4Var.getParent() == null) {
                ylaVar.addView(ln4Var);
                ad9 layoutManager = ylaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(ln4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ln4Var, (Property<ln4, Float>) View.ALPHA, ln4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new rb9(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uma
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            yla ylaVar2 = ylaVar;
                            switch (b4) {
                                case 0:
                                    if (ylaVar2.g1()) {
                                        ylaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (ylaVar2.g1()) {
                                        ylaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (ylaVar2.g1()) {
                                        ylaVar2.invalidate();
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    ofFloat3.start();
                }
            }
        }
        animatorSet.start();
        return true;
    }
}
