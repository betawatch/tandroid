// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wh8 extends FrameLayout {
    private Path a;
    public final float[] b;
    public final RectF c;
    public final Paint d;

    public wh8(Context context) {
        super(context);
        this.a = new Path();
        this.b = new float[8];
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        float[] fArr = this.b;
        fArr[3] = 0.0f;
        fArr[2] = 0.0f;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        float M = nm.M(4.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[5] = M;
        fArr[4] = M;
        this.a.reset();
        this.a.addRoundRect(rectF, fArr, Path.Direction.CW);
        this.a.close();
        Paint paint = this.d;
        paint.setColor(2130706432);
        canvas.drawPath(this.a, paint);
    }
}
