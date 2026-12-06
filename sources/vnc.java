// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vnc extends ay {
    private final Path h;
    public final /* synthetic */ xnc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vnc(xnc xncVar, Context context) {
        super(context);
        this.n = xncVar;
        this.h = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // ay, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        RectF rectF;
        super.onMeasure(i, i2);
        this.h.reset();
        xnc xncVar = this.n;
        if (xncVar.d) {
            rectF = ul.P;
            rectF.set(0.0f, -xncVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = ul.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + xncVar.N));
        }
        float M = xncVar.N - ul.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
