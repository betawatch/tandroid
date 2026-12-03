// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wr0 extends koa {
    public final /* synthetic */ es0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr0(es0 es0Var, Context context) {
        super(context);
        this.v3 = es0Var;
    }

    @Override // koa
    public final boolean H1() {
        return this.v3.b;
    }

    @Override // koa, mc9, android.view.ViewGroup, android.view.View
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
            ona onaVar = es0Var.r;
            int i3 = 0;
            for (int i4 = 0; i4 < onaVar.getChildCount(); i4++) {
                int bottom2 = onaVar.getChildAt(i4).getBottom() - onaVar.getPaddingTop();
                if (bottom2 > i3) {
                    i3 = bottom2;
                }
            }
            f = pl.T1(f, i3, es0Var.c);
        }
        bs0Var.setVisibility(es0Var.w.b() <= 0 ? 8 : 0);
        bs0Var.setTranslationY(f);
    }

    @Override // koa
    public final int getAnimateToColumnsCount() {
        return this.v3.e;
    }

    @Override // koa
    public final float getChangeColumnsProgress() {
        return this.v3.c;
    }

    @Override // koa
    public final int getColumnsCount() {
        return this.v3.d;
    }

    @Override // koa
    public final ub9 getMovingAdapter() {
        es0 es0Var = this.v3;
        if (es0Var.H.E != 0 || es0Var.a0.H.F1) {
            return null;
        }
        return es0Var.w;
    }

    @Override // koa
    public final ub9 getSupportingAdapter() {
        return this.v3.x;
    }

    @Override // koa
    public final ona getSupportingListView() {
        return this.v3.r;
    }
}
