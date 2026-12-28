// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class zf6 extends LinearLayout {
    public d8b a;
    Path b;
    public final /* synthetic */ dg6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf6(dg6 dg6Var, Context context) {
        super(context);
        this.c = dg6Var;
        this.b = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            d8b d8bVar = this.a;
            if (d8bVar == null) {
                d8bVar = new d8b(1, yv7.Y3);
                this.a = d8bVar;
            }
            d8bVar.f(0, 0, getWidth(), getHeight());
            d8b d8bVar2 = this.a;
            d8bVar2.h = 30.0f;
            d8bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
