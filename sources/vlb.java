// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vlb extends FrameLayout {
    public final xlb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public vlb(xlb xlbVar, View view, boolean z) {
        super(xlbVar.getContext());
        this.a = xlbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        }
        addView(view, que.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        xlb xlbVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = xlbVar.c;
            float f = xlbVar.h;
            boolean z2 = this.c;
            float f2 = z2 ? M : 0.0f;
            fArr[1] = f2;
            fArr[0] = f2;
            float f3 = z2 ? M : 0.0f;
            fArr[3] = f3;
            fArr[2] = f3;
            boolean z3 = this.d;
            float f4 = z3 ? M : 0.0f;
            fArr[5] = f4;
            fArr[4] = f4;
            if (!z3) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            path = xlbVar.b;
            path.rewind();
            RectF rectF = gl.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = xlbVar.b;
            path2.addRoundRect(rectF, xlbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = xlbVar.b;
                canvas2.drawPath(path4, xlbVar.d);
            }
            path3 = xlbVar.b;
            canvas2.drawPath(path3, xlbVar.e);
        } else {
            if (this.b) {
                float f5 = xlbVar.h;
                float f6 = xlbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, xlbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = xlbVar.h;
            float f8 = xlbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, xlbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
