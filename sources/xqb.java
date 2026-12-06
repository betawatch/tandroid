// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xqb extends FrameLayout {
    public final zqb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public xqb(zqb zqbVar, View view, boolean z) {
        super(zqbVar.getContext());
        this.a = zqbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
        }
        addView(view, n0f.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        zqb zqbVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = ul.M(10.0f);
            float[] fArr = zqbVar.c;
            float f = zqbVar.h;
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
            path = zqbVar.b;
            path.rewind();
            RectF rectF = ul.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = zqbVar.b;
            path2.addRoundRect(rectF, zqbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = zqbVar.b;
                canvas2.drawPath(path4, zqbVar.d);
            }
            path3 = zqbVar.b;
            canvas2.drawPath(path3, zqbVar.e);
        } else {
            if (this.b) {
                float f5 = zqbVar.h;
                float f6 = zqbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, zqbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = zqbVar.h;
            float f8 = zqbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, zqbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
