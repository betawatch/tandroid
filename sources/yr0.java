// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yr0 extends pla {
    public final /* synthetic */ gs0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr0(gs0 gs0Var, Context context) {
        super(context);
        this.v3 = gs0Var;
    }

    @Override // pla
    public final boolean C1() {
        return this.v3.b;
    }

    @Override // pla, u99, android.view.ViewGroup, android.view.View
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
        gs0 gs0Var = this.v3;
        ds0 ds0Var = gs0Var.K;
        if (gs0Var.b) {
            tka tkaVar = gs0Var.r;
            int i3 = 0;
            for (int i4 = 0; i4 < tkaVar.getChildCount(); i4++) {
                int bottom2 = tkaVar.getChildAt(i4).getBottom() - tkaVar.getPaddingTop();
                if (bottom2 > i3) {
                    i3 = bottom2;
                }
            }
            f = hm.R1(f, i3, gs0Var.c);
        }
        ds0Var.setVisibility(gs0Var.w.b() <= 0 ? 8 : 0);
        ds0Var.setTranslationY(f);
    }

    @Override // pla
    public final int getAnimateToColumnsCount() {
        return this.v3.e;
    }

    @Override // pla
    public final float getChangeColumnsProgress() {
        return this.v3.c;
    }

    @Override // pla
    public final int getColumnsCount() {
        return this.v3.d;
    }

    @Override // pla
    public final c99 getMovingAdapter() {
        gs0 gs0Var = this.v3;
        if (gs0Var.H.E != 0 || gs0Var.a0.H.F1) {
            return null;
        }
        return gs0Var.w;
    }

    @Override // pla
    public final c99 getSupportingAdapter() {
        return this.v3.x;
    }

    @Override // pla
    public final tka getSupportingListView() {
        return this.v3.r;
    }
}
