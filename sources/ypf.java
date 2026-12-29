// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ypf extends uh6 {
    public final Paint M;
    public final /* synthetic */ aqf N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ypf(aqf aqfVar, ule uleVar) {
        super(uleVar);
        this.N = aqfVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // uh6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        aqf aqfVar = this.N;
        RectF rectF = aqfVar.f;
        if (aqfVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            aqfVar.o0.c((aqfVar.getWidth() - aqfVar.o0.j()) / 2.0f, (rectF.bottom - nm.M(7.0f)) - aqfVar.o0.h(), 1.0f, -1, canvas);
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
