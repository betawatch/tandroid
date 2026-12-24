// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class wsb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ xsb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wsb(xsb xsbVar, Activity activity) {
        super(activity);
        this.e = xsbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        xsb xsbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? xsbVar.b : i >= 1 ? xsbVar.f : xsbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - cn.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xsb xsbVar = this.e;
        int floor = (int) Math.floor(xsbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(xsbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = xsbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        cn.Z1(floor2, rectF, rectF2, rectF3);
        int q1 = l8c.q1(0.15f, or2.f(xsbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
