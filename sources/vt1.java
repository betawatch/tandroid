// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vt1 extends lf0 {
    public final qxa H;
    private Path I;
    public final float[] J;

    public vt1(Activity activity) {
        super(activity);
        this.H = new qxa();
        this.I = new Path();
        this.J = new float[8];
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.r) {
            canvas.save();
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            int[] iArr = this.a.X0;
            float f = iArr[0];
            float[] fArr = this.J;
            fArr[1] = f;
            fArr[0] = f;
            float f2 = iArr[1];
            fArr[3] = f2;
            fArr[2] = f2;
            float f3 = iArr[2];
            fArr[5] = f3;
            fArr[4] = f3;
            float f4 = iArr[3];
            fArr[7] = f4;
            fArr[6] = f4;
            this.I.rewind();
            this.I.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.I);
            int o = vo2.o(-1, 82);
            qxa qxaVar = this.H;
            qxaVar.h(o);
            qxaVar.setBounds(0, 0, getWidth(), getHeight());
            qxaVar.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }
}
