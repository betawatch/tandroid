// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class vpc extends pu2 {
    public final yta d;
    public final Matrix e;
    public final Matrix f;

    public vpc() {
        super((byte) 3);
        this.d = new yta(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override // chd
    public final void v(Canvas canvas, qgd qgdVar) {
        Bitmap bitmap = qgdVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(qgdVar.a);
        canvas.save();
        Matrix matrix = qgdVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = qgdVar.d();
        yta ytaVar = this.d;
        ytaVar.c(d);
        Matrix matrix2 = qgdVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = ytaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = qgdVar.k;
        paint2.setAlpha(qgdVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
