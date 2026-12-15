// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xu8 extends FrameLayout implements zxb {
    public static final /* synthetic */ int f = 0;
    public final mf0 a;
    public final wu8 b;
    public final Paint c;
    public boolean d;
    public final ad0 e;

    public xu8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new ad0((cyb) null);
        mf0 mf0Var = new mf0(getContext());
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(f2));
        wu8 wu8Var = new wu8(context);
        TextPaint textPaint = new TextPaint(1);
        wu8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = gyb.U6;
        textPaint.setColor(gyb.v0(null, i, false));
        ss9.o(textPaint, bm.M(11.5f));
        this.b = wu8Var;
        wu8Var.setAlpha(0.0f);
        addView(mf0Var, l3f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(wu8Var, l3f.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(gyb.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // zxb
    public final void updateColors() {
        try {
            this.c.setColor(gyb.v0(null, gyb.U6, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
