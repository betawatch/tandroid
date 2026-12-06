// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ywc extends lf6 {
    public final Paint M;
    public final /* synthetic */ axc N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ywc(axc axcVar, nvb nvbVar) {
        super(nvbVar);
        this.N = axcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // lf6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        axc axcVar = this.N;
        RectF rectF = axcVar.f;
        if (axcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            axcVar.o0.c((ul.M(206.0f) - axcVar.o0.j()) / 2.0f, (rectF.bottom - ul.M(7.0f)) - axcVar.o0.h(), 1.0f, -1, canvas);
            Shader shader = this.x.getShader();
            Paint paint = this.M;
            paint.setShader(shader);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.N.a.invalidate();
    }
}
