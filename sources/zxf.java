// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class zxf extends ec6 {
    public final Paint M;
    public final /* synthetic */ byf N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zxf(byf byfVar, ave aveVar) {
        super(aveVar);
        this.N = byfVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // ec6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        byf byfVar = this.N;
        RectF rectF = byfVar.f;
        if (byfVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            byfVar.o0.c((byfVar.getWidth() - byfVar.o0.j()) / 2.0f, (rectF.bottom - pm.M(7.0f)) - byfVar.o0.h(), 1.0f, -1, canvas);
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
