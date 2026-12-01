// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class xdb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ ydb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xdb(ydb ydbVar, Activity activity) {
        super(activity);
        this.e = ydbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        ydb ydbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? ydbVar.b : i >= 1 ? ydbVar.f : ydbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - gl.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ydb ydbVar = this.e;
        int floor = (int) Math.floor(ydbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(ydbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = ydbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        gl.W1(floor2, rectF, rectF2, rectF3);
        int p1 = ctb.p1(0.15f, yn2.f(ydbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
