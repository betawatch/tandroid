// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wb8 extends FrameLayout {
    private Path a;
    public final float[] b;
    public final RectF c;
    public final Paint d;

    public wb8(Context context) {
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
        float L = hm.L(4.0f);
        fArr[7] = L;
        fArr[6] = L;
        fArr[5] = L;
        fArr[4] = L;
        this.a.reset();
        this.a.addRoundRect(rectF, fArr, Path.Direction.CW);
        this.a.close();
        Paint paint = this.d;
        paint.setColor(2130706432);
        canvas.drawPath(this.a, paint);
    }
}
