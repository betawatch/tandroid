// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class xib extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ yib e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xib(yib yibVar, Activity activity) {
        super(activity);
        this.e = yibVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        yib yibVar = this.e;
        FrameLayout frameLayout = i <= -1 ? yibVar.b : i >= 1 ? yibVar.f : yibVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - bm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yib yibVar = this.e;
        int floor = (int) Math.floor(yibVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(yibVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = yibVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        bm.Y1(floor2, rectF, rectF2, rectF3);
        int p1 = cyb.p1(0.15f, hp2.f(yibVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
