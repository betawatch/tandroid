// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class y9d extends um6 {
    public final Paint M;
    public final /* synthetic */ aad N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9d(aad aadVar, f6c f6cVar) {
        super(f6cVar);
        this.N = aadVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // um6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        aad aadVar = this.N;
        RectF rectF = aadVar.f;
        if (aadVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            aadVar.o0.c((aadVar.getWidth() - aadVar.o0.j()) / 2.0f, (rectF.bottom - cm.M(7.0f)) - aadVar.o0.h(), 1.0f, -1, canvas);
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
