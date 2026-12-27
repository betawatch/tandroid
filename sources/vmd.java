// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vmd extends TextView {
    public static final /* synthetic */ int d = 0;
    public final wmd a;
    public boolean b;
    public boolean c;

    public vmd(wmd wmdVar, String str) {
        super(wmdVar.getContext());
        this.a = wmdVar;
        krd krdVar = wmdVar.a;
        setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        qsd.X(this, ord.A6, krdVar);
        setTypeface(an.o());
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
        wmd wmdVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = an.M(10.0f);
            float[] fArr = wmdVar.c;
            float f = wmdVar.h;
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
            path = wmdVar.b;
            path.rewind();
            RectF rectF = an.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = wmdVar.b;
            path2.addRoundRect(rectF, wmdVar.c, Path.Direction.CW);
            path3 = wmdVar.b;
            canvas2.drawPath(path3, wmdVar.d);
            path4 = wmdVar.b;
            canvas2.drawPath(path4, wmdVar.e);
        } else {
            float f3 = wmdVar.h;
            float f4 = wmdVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, wmdVar.d);
            float f5 = wmdVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, wmdVar.e);
        }
        super.onDraw(canvas2);
    }
}
