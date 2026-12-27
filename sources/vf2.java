// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.StaticLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vf2 {
    public int g;
    public StaticLayout h;
    public final RectF a = new RectF();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final RectF d = new RectF();
    public final RectF e = new RectF();
    public final RectF f = new RectF();
    public final PointF i = new PointF(Float.NaN, Float.NaN);
    public final Matrix j = new Matrix();
    public final float[] k = new float[2];

    public final void a(Canvas canvas) {
        PointF pointF = this.i;
        if (Float.isNaN(pointF.x)) {
            Matrix matrix = this.j;
            canvas.getMatrix(matrix);
            float[] fArr = this.k;
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
            matrix.mapPoints(fArr);
            pointF.set(fArr[0], fArr[1]);
        }
    }
}
