// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wr0 extends rpa {
    public final /* synthetic */ es0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr0(es0 es0Var, Context context) {
        super(context);
        this.v3 = es0Var;
    }

    @Override // rpa
    public final boolean G1() {
        return this.v3.b;
    }

    @Override // rpa, td9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            int bottom = getChildAt(i2).getBottom() - getPaddingTop();
            if (bottom > i) {
                i = bottom;
            }
        }
        float f = i;
        es0 es0Var = this.v3;
        bs0 bs0Var = es0Var.K;
        if (es0Var.b) {
            woa woaVar = es0Var.r;
            int i3 = 0;
            for (int i4 = 0; i4 < woaVar.getChildCount(); i4++) {
                int bottom2 = woaVar.getChildAt(i4).getBottom() - woaVar.getPaddingTop();
                if (bottom2 > i3) {
                    i3 = bottom2;
                }
            }
            f = pl.T1(f, i3, es0Var.c);
        }
        bs0Var.setVisibility(es0Var.w.b() <= 0 ? 8 : 0);
        bs0Var.setTranslationY(f);
    }

    @Override // rpa
    public final int getAnimateToColumnsCount() {
        return this.v3.e;
    }

    @Override // rpa
    public final float getChangeColumnsProgress() {
        return this.v3.c;
    }

    @Override // rpa
    public final int getColumnsCount() {
        return this.v3.d;
    }

    @Override // rpa
    public final bd9 getMovingAdapter() {
        es0 es0Var = this.v3;
        if (es0Var.H.E != 0 || es0Var.a0.H.F1) {
            return null;
        }
        return es0Var.w;
    }

    @Override // rpa
    public final bd9 getSupportingAdapter() {
        return this.v3.x;
    }

    @Override // rpa
    public final woa getSupportingListView() {
        return this.v3.r;
    }
}
