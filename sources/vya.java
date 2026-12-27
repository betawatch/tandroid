// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vya implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ cya a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ ht4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ t0b e;

    public vya(t0b t0bVar, cya cyaVar, SparseBooleanArray sparseBooleanArray, ht4 ht4Var, int i) {
        this.e = t0bVar;
        this.a = cyaVar;
        this.b = sparseBooleanArray;
        this.c = ht4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        t0b t0bVar = this.e;
        t0bVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final cya cyaVar = this.a;
        un9 adapter = cyaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == t0bVar.n || adapter == t0bVar.s || adapter == t0bVar.x || adapter == t0bVar.w) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = cyaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int R = t0b.R(cyaVar.getChildAt(i));
                    if (R != 0 && sparseBooleanArray.get(R, false)) {
                        t0bVar.F1.put(R, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new y94((Object) this, R, (Object) cyaVar, (byte) 4));
                        ofFloat.addListener(new dp(this, R, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(cyaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / cyaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uya
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                cya cyaVar2 = cyaVar;
                                switch (b4) {
                                    case 0:
                                        if (cyaVar2.h1()) {
                                            cyaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (cyaVar2.h1()) {
                                            cyaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (cyaVar2.h1()) {
                                            cyaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    cyaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = cyaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = cyaVar.getChildAt(i2);
            ht4 ht4Var = this.c;
            if (childAt != ht4Var && RecyclerView.U(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(cyaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / cyaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uya
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        cya cyaVar2 = cyaVar;
                        switch (b4) {
                            case 0:
                                if (cyaVar2.h1()) {
                                    cyaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (cyaVar2.h1()) {
                                    cyaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (cyaVar2.h1()) {
                                    cyaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (ht4Var != null && ht4Var.getParent() == null) {
                cyaVar.addView(ht4Var);
                bo9 layoutManager = cyaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(ht4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ht4Var, (Property<ht4, Float>) View.ALPHA, ht4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new f49(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uya
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            cya cyaVar2 = cyaVar;
                            switch (b4) {
                                case 0:
                                    if (cyaVar2.h1()) {
                                        cyaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (cyaVar2.h1()) {
                                        cyaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (cyaVar2.h1()) {
                                        cyaVar2.invalidate();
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
