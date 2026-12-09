// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ze6 extends LinearLayout {
    public j8b a;
    Path b;
    public final /* synthetic */ df6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze6(df6 df6Var, Context context) {
        super(context);
        this.c = df6Var;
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
            j8b j8bVar = this.a;
            if (j8bVar == null) {
                j8bVar = new j8b(1, dv7.Y3);
                this.a = j8bVar;
            }
            j8bVar.f(0, 0, getWidth(), getHeight());
            j8b j8bVar2 = this.a;
            j8bVar2.h = 30.0f;
            j8bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
