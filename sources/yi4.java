// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yi4 extends jo {
    public final Paint s;
    public final /* synthetic */ zi4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi4(zi4 zi4Var, Context context) {
        super(context, false, true, true);
        this.w = zi4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zi4 zi4Var = this.w;
        int a = zi4Var.x.a(zi4Var.w, false);
        setTextColor(a);
        int p1 = vxb.p1(vxb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = bm.P;
        rectF.set((getWidth() - getDrawable().c()) - bm.O(9.32f), (getHeight() - bm.O(14.66f)) / 2.0f, getWidth(), (bm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
