// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class wf6 extends LinearLayout {
    public u9b a;
    Path b;
    public final /* synthetic */ ag6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf6(ag6 ag6Var, Context context) {
        super(context);
        this.c = ag6Var;
        this.b = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            u9b u9bVar = this.a;
            if (u9bVar == null) {
                u9bVar = new u9b(1, rv7.Y3);
                this.a = u9bVar;
            }
            u9bVar.f(0, 0, getWidth(), getHeight());
            u9b u9bVar2 = this.a;
            u9bVar2.h = 30.0f;
            u9bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
