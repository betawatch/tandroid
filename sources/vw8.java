// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vw8 extends wre {
    public final zxa e0;
    public final int f0;
    public final xs8 g0;

    public vw8(int i, ave aveVar, Context context) {
        super(context, aveVar);
        this.e0 = new zxa(1, 15);
        this.g0 = new xs8(this, (byte) 5);
        this.f0 = i == 1 ? eve.Ok : eve.vk;
    }

    @Override // wre, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = a3i.e(131072);
        xs8 xs8Var = this.g0;
        if (e) {
            zxa zxaVar = this.e0;
            zxaVar.d();
            zxaVar.a(canvas, eve.v0(null, this.f0, false));
            wg2.e().a(15, xs8Var);
        } else {
            wg2.e().h(xs8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // wre, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wg2.e().h(this.g0);
    }

    @Override // wre, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        p39 p39Var = this.e;
        float width = (p39Var.getWidth() / 2.0f) + p39Var.getX();
        float height = ((p39Var.getHeight() / 2.0f) + (p39Var.getY() + p39Var.getPaddingTop())) - pm.M(3.0f);
        RectF rectF = pm.P;
        rectF.set(width - pm.M(16.0f), height - pm.M(16.0f), width + pm.M(16.0f), height + pm.M(16.0f));
        this.e0.g(rectF);
    }
}
