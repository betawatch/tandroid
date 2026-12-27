// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w61 extends FrameLayout {
    public int a;
    public final Rect b;
    public final go c;
    public final /* synthetic */ a71 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w61(a71 a71Var, Context context) {
        super(context);
        this.d = a71Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new go(220L, this, d93.h);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        a71 a71Var = this.d;
        float f = this.c.f(false, a71Var.n.getWidth()) / 2.0f;
        int scaleX = (int) (width - (a71Var.n.getScaleX() * f));
        int scaleY = (int) (((1.0f - a71Var.n.getScaleY()) * a71Var.n.getHeight()) + a71Var.n.getY());
        int scaleX2 = (int) ((a71Var.n.getScaleX() * f) + width);
        int y = (int) (a71Var.n.getY() + a71Var.n.getHeight());
        Rect rect = this.b;
        rect.set(scaleX, scaleY, scaleX2, y);
        a71Var.r.setBounds(rect);
        a71Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a71 a71Var = this.d;
        a71Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, an.M(36.0f) + a71Var.n.getMeasuredHeight()), TLObject.FLAG_30));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
