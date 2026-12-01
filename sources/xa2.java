// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xa2 extends TextView {
    public d0b a;
    private final Path b;

    public xa2(Context context) {
        super(context);
        this.b = new Path();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.a != null) {
            canvas.save();
            canvas.clipPath(this.b);
            this.a.d(canvas);
            canvas.restore();
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d0b d0bVar = new d0b(10);
        this.a = d0bVar;
        d0bVar.N = 100;
        d0bVar.I = false;
        d0bVar.L = true;
        d0bVar.G = false;
        d0bVar.J = true;
        d0bVar.H = true;
        d0bVar.r = (byte) 1;
        d0bVar.w = 0.98f;
        d0bVar.v = 0.98f;
        d0bVar.u = 0.98f;
        d0bVar.g = false;
        d0bVar.o = 0.0f;
        d0bVar.x = (short) 750;
        d0bVar.y = (short) 750;
        d0bVar.c();
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
