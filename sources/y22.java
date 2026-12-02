// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class y22 extends View implements xsb {
    public final bra a;
    public final Paint b;
    public float c;
    public uua d;
    public final atb e;

    public y22(Context context, atb atbVar) {
        super(context);
        bra braVar = new bra(new x22((byte) 0), new x22((byte) 1));
        braVar.c = 100.0f;
        this.a = braVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = atbVar;
        paint.setColor(etb.v0(etb.Fi, atbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.c > 0.0f) {
            float height = getHeight();
            Paint paint = this.b;
            float strokeWidth = height - (paint.getStrokeWidth() / 2.0f);
            canvas.drawLine(0.0f, strokeWidth, getWidth() * this.c, strokeWidth, paint);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uua uuaVar = new uua(this, this.a);
        vua vuaVar = new vua();
        vuaVar.b(400.0f);
        vuaVar.a(1.0f);
        uuaVar.m = vuaVar;
        this.d = uuaVar;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.d();
        this.d = null;
    }

    public void setLoadProgress(float f) {
        this.c = f;
        invalidate();
    }

    public void setLoadProgressAnimated(float f) {
        uua uuaVar = this.d;
        if (uuaVar == null) {
            setLoadProgress(f);
            return;
        }
        uuaVar.m.i = f * 100.0f;
        uuaVar.h();
    }

    @Override // xsb
    public final void updateColors() {
        try {
            this.b.setColor(etb.v0(etb.Fi, this.e));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
