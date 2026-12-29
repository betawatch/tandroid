// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wqa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ kqa a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ lp4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ nsa e;

    public wqa(nsa nsaVar, kqa kqaVar, SparseBooleanArray sparseBooleanArray, lp4 lp4Var, int i) {
        this.e = nsaVar;
        this.a = kqaVar;
        this.b = sparseBooleanArray;
        this.c = lp4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        nsa nsaVar = this.e;
        nsaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final kqa kqaVar = this.a;
        gh9 adapter = kqaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == nsaVar.n || adapter == nsaVar.s || adapter == nsaVar.x || adapter == nsaVar.w) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = kqaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = nsa.S(kqaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        nsaVar.F1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new k64((Object) this, S, (Object) kqaVar, (byte) 4));
                        ofFloat.addListener(new qo(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(kqaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / kqaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vqa
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                kqa kqaVar2 = kqaVar;
                                switch (b4) {
                                    case 0:
                                        if (kqaVar2.h1()) {
                                            kqaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (kqaVar2.h1()) {
                                            kqaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (kqaVar2.h1()) {
                                            kqaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    kqaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = kqaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = kqaVar.getChildAt(i2);
            lp4 lp4Var = this.c;
            if (childAt != lp4Var && RecyclerView.U(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(kqaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / kqaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vqa
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        kqa kqaVar2 = kqaVar;
                        switch (b4) {
                            case 0:
                                if (kqaVar2.h1()) {
                                    kqaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (kqaVar2.h1()) {
                                    kqaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (kqaVar2.h1()) {
                                    kqaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (lp4Var != null && lp4Var.getParent() == null) {
                kqaVar.addView(lp4Var);
                nh9 layoutManager = kqaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(lp4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(lp4Var, (Property<lp4, Float>) View.ALPHA, lp4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new by8(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vqa
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            kqa kqaVar2 = kqaVar;
                            switch (b4) {
                                case 0:
                                    if (kqaVar2.h1()) {
                                        kqaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (kqaVar2.h1()) {
                                        kqaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (kqaVar2.h1()) {
                                        kqaVar2.invalidate();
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
