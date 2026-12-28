// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z65 implements c75 {
    public final Paint a = new Paint(1);
    public int b;

    public final void a(int i) {
        if (this.b != i) {
            this.b = i;
            this.a.setColor(i);
        }
    }

    @Override // c75
    public final void g(Paint paint, float f, float f2, float f3, float f4, float f5) {
        paint.setShader(null);
        paint.setColor(this.b);
        paint.setAlpha(rh4.f(f5, Color.alpha(this.b)));
    }

    @Override // u65
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.drawRect(f, f2, f3, f4, this.a);
    }
}
