// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vr0 extends koa {
    public final /* synthetic */ ds0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr0(ds0 ds0Var, Context context) {
        super(context);
        this.v3 = ds0Var;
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
        ds0 ds0Var = this.v3;
        as0 as0Var = ds0Var.K;
        if (ds0Var.b) {
            nna nnaVar = ds0Var.r;
            int i3 = 0;
            for (int i4 = 0; i4 < nnaVar.getChildCount(); i4++) {
                int bottom2 = nnaVar.getChildAt(i4).getBottom() - nnaVar.getPaddingTop();
                if (bottom2 > i3) {
                    i3 = bottom2;
                }
            }
            f = ol.S1(f, i3, ds0Var.c);
        }
        as0Var.setVisibility(ds0Var.w.b() <= 0 ? 8 : 0);
        as0Var.setTranslationY(f);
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
        ds0 ds0Var = this.v3;
        if (ds0Var.H.E != 0 || ds0Var.a0.H.F1) {
            return null;
        }
        return ds0Var.w;
    }

    @Override // koa
    public final ub9 getSupportingAdapter() {
        return this.v3.x;
    }

    @Override // koa
    public final nna getSupportingListView() {
        return this.v3.r;
    }
}
