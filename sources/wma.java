// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wma implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ zla a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ mn4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ uoa e;

    public wma(uoa uoaVar, zla zlaVar, SparseBooleanArray sparseBooleanArray, mn4 mn4Var, int i) {
        this.e = uoaVar;
        this.a = zlaVar;
        this.b = sparseBooleanArray;
        this.c = mn4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        uoa uoaVar = this.e;
        uoaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final zla zlaVar = this.a;
        sc9 adapter = zlaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == uoaVar.K || adapter == uoaVar.N || adapter == uoaVar.P || adapter == uoaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = zlaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = uoa.S(zlaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        uoaVar.U1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new i54(this, S, zlaVar));
                        ofFloat.addListener(new qn(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(zlaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / zlaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vma
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                zla zlaVar2 = zlaVar;
                                switch (b4) {
                                    case 0:
                                        if (zlaVar2.g1()) {
                                            zlaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (zlaVar2.g1()) {
                                            zlaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (zlaVar2.g1()) {
                                            zlaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    zlaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = zlaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = zlaVar.getChildAt(i2);
            mn4 mn4Var = this.c;
            if (childAt != mn4Var && RecyclerView.S(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(zlaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / zlaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vma
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        zla zlaVar2 = zlaVar;
                        switch (b4) {
                            case 0:
                                if (zlaVar2.g1()) {
                                    zlaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (zlaVar2.g1()) {
                                    zlaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (zlaVar2.g1()) {
                                    zlaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (mn4Var != null && mn4Var.getParent() == null) {
                zlaVar.addView(mn4Var);
                ad9 layoutManager = zlaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(mn4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(mn4Var, (Property<mn4, Float>) View.ALPHA, mn4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new rb9(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vma
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            zla zlaVar2 = zlaVar;
                            switch (b4) {
                                case 0:
                                    if (zlaVar2.g1()) {
                                        zlaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (zlaVar2.g1()) {
                                        zlaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (zlaVar2.g1()) {
                                        zlaVar2.invalidate();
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
