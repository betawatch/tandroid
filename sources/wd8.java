// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wd8 extends ch9 {
    public final /* synthetic */ boolean i3;
    public final /* synthetic */ fe8 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public wd8(fe8 fe8Var, Context context, ule uleVar, int i) {
        super(context, uleVar);
        this.j3 = fe8Var;
        this.i3 = i;
    }

    @Override // ch9
    public final Integer d1(int i) {
        fe8 fe8Var = this.j3;
        if ((i < fe8Var.f0 || i >= fe8Var.g0) && (i < fe8Var.h0 || i >= fe8Var.i0)) {
            return super.d1(i);
        }
        return 0;
    }

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        fe8 fe8Var = this.j3;
        me8 me8Var = fe8Var.I;
        if (!fe8Var.K || me8Var == null || fe8Var.J == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(me8Var.getLeft() + fe8Var.J.getLeft(), fe8Var.J.getTop());
        me8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        fe8 fe8Var = this.j3;
        fe8Var.h();
        if (fe8Var.O != null) {
            if (fe8Var.N == null || !fe8Var.b()) {
                return;
            }
            fe8Var.N.r(false);
            return;
        }
        ne8 ne8Var = fe8Var.t0;
        y6b y6bVar = this.i3 ? ne8Var.c : ne8Var.b;
        if (y6bVar == null || !fe8Var.b()) {
            return;
        }
        y6bVar.a();
    }
}
