// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class xrb extends LinearLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final /* synthetic */ yrb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xrb(yrb yrbVar, Activity activity) {
        super(activity);
        this.e = yrbVar;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    public final void a(RectF rectF, int i) {
        yrb yrbVar = this.e;
        FrameLayout frameLayout = i <= -1 ? yrbVar.b : i >= 1 ? yrbVar.f : yrbVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - cn.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yrb yrbVar = this.e;
        int floor = (int) Math.floor(yrbVar.r);
        RectF rectF = this.a;
        a(rectF, floor);
        int ceil = (int) Math.ceil(yrbVar.r);
        RectF rectF2 = this.b;
        a(rectF2, ceil);
        float f = yrbVar.r;
        float floor2 = f - ((float) Math.floor(f));
        RectF rectF3 = this.c;
        cn.Z1(floor2, rectF, rectF2, rectF3);
        int q1 = d7c.q1(0.15f, mr2.f(yrbVar.n, -1, -16777216));
        Paint paint = this.d;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
        super.dispatchDraw(canvas);
    }
}
