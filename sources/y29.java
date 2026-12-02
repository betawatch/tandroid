// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class y29 extends Drawable {
    private Path a = new Path();
    public final Paint b = new Paint(1);
    public float c;

    public y29() {
        a();
    }

    public final void a() {
        int M = gl.M(18.0f);
        this.a.reset();
        float f = M >> 1;
        this.a.moveTo(f, gl.O(4.98f));
        this.a.lineTo(gl.O(4.95f), gl.O(9.0f));
        this.a.lineTo(M - gl.O(4.95f), gl.O(9.0f));
        this.a.lineTo(f, gl.O(4.98f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        Paint paint = this.b;
        paint.setStyle(style);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(gl.O(1.0f));
        this.c = gl.p;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.c != gl.p) {
            a();
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        Path path = this.a;
        Paint paint = this.b;
        canvas.drawPath(path, paint);
        canvas.drawRect(gl.O(7.56f), gl.O(8.0f), gl.M(18.0f) - gl.O(7.56f), gl.O(11.1f), paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return gl.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return gl.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
