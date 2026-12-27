// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v61 extends FrameLayout {
    public int a;
    public final Rect b;
    public final go c;
    public final /* synthetic */ z61 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v61(z61 z61Var, Context context) {
        super(context);
        this.d = z61Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new go(220L, this, c93.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        z61 z61Var = this.d;
        float f = this.c.f(false, z61Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (z61Var.n.getScaleX() * f));
        int scaleY = (int) (((1.0f - z61Var.n.getScaleY()) * z61Var.n.getHeight()) + z61Var.n.getY());
        int scaleX2 = (int) ((z61Var.n.getScaleX() * f) + width);
        int y = (int) (z61Var.n.getY() + z61Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        z61Var.r.setBounds(rect);
        z61Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        z61 z61Var = this.d;
        z61Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, an.M(36.0f) + z61Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
