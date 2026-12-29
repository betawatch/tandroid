// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xj4 extends vo {
    public final Paint s;
    public final /* synthetic */ yj4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj4(yj4 yj4Var, Context context) {
        super(context, false, true, true);
        this.w = yj4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yj4 yj4Var = this.w;
        int a = yj4Var.x.a(yj4Var.w, false);
        setTextColor(a);
        int q1 = yle.q1(yle.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = nm.P;
        rectF.set((getWidth() - getDrawable().c()) - nm.O(9.32f), (getHeight() - nm.O(14.66f)) / 2.0f, getWidth(), (nm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
