// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wlb extends TextView {
    public final xlb a;
    public boolean b;
    public boolean c;

    public wlb(xlb xlbVar, String str) {
        super(xlbVar.getContext());
        this.a = xlbVar;
        kqb kqbVar = xlbVar.a;
        setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        nrb.X(this, pqb.G6, kqbVar);
        setTypeface(gl.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.b;
        xlb xlbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = xlbVar.c;
            float f = xlbVar.h;
            float f2 = this.b ? M : 0.0f;
            fArr[1] = f2;
            fArr[0] = f2;
            fArr[3] = 0.0f;
            fArr[2] = 0.0f;
            fArr[5] = 0.0f;
            fArr[4] = 0.0f;
            if (!this.c) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            path = xlbVar.b;
            path.rewind();
            RectF rectF = gl.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = xlbVar.b;
            path2.addRoundRect(rectF, xlbVar.c, Path.Direction.CW);
            path3 = xlbVar.b;
            canvas2.drawPath(path3, xlbVar.d);
            path4 = xlbVar.b;
            canvas2.drawPath(path4, xlbVar.e);
        } else {
            float f3 = xlbVar.h;
            float f4 = xlbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, xlbVar.d);
            float f5 = xlbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, xlbVar.e);
        }
        super.onDraw(canvas2);
    }
}
