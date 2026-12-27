// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y19 extends FrameLayout implements ypd {
    public static final /* synthetic */ int f = 0;
    public final vg0 a;
    public final x19 b;
    public final Paint c;
    public boolean d;
    public final je0 e;

    public y19(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new je0((bqd) null);
        vg0 vg0Var = new vg0(getContext());
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(f2));
        x19 x19Var = new x19(context);
        TextPaint textPaint = new TextPaint(1);
        x19Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = fqd.U6;
        textPaint.setColor(fqd.v0(null, i, false));
        dd9.o(textPaint, an.M(11.5f));
        this.b = x19Var;
        x19Var.setAlpha(0.0f);
        addView(vg0Var, hyg.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(x19Var, hyg.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(fqd.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - an.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.c.setColor(fqd.v0(null, fqd.U6, false));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
