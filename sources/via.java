// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class via extends Drawable {
    public final Paint a = new Paint(1);
    private final Path b = new Path();
    public final /* synthetic */ ija c;

    public via(ija ijaVar) {
        this.c = ijaVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float M = gl.M(25.0f);
        float f = bounds.top;
        ija ijaVar = this.c;
        float min = Math.min(f, ijaVar.n1 - ijaVar.h1.getY());
        int v0 = ctb.v0(ctb.h5, ijaVar.H0);
        Paint paint = this.a;
        paint.setColor(v0);
        this.b.rewind();
        this.b.addRoundRect(bounds.left, min, bounds.right, bounds.bottom + M, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(bounds);
        canvas.drawPath(this.b, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
