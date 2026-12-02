// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class ydb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ zdb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ydb(zdb zdbVar, Activity activity) {
        super(activity);
        this.e = zdbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        zdb zdbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? zdbVar.b : i >= 1 ? zdbVar.f : zdbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - gl.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zdb zdbVar = this.e;
        int floor = (int) Math.floor(zdbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(zdbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = zdbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        gl.W1(floor2, rectF, rectF2, rectF3);
        int p1 = etb.p1(0.15f, yn2.f(zdbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
