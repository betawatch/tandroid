// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class w1f extends vs2 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w1f(byte b) {
        super((byte) 3);
        this.d = b;
    }

    @Override // jtf
    public final void a0(Canvas canvas, xsf xsfVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = xsfVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(xsfVar.a);
                canvas.save();
                canvas.concat(xsfVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, xsfVar.c(), xsfVar);
                break;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(xsfVar.b());
                paint2.setAlpha(xsfVar.a);
                canvas.drawRect(xsfVar.b, paint2);
                b(canvas, xsfVar.c(), xsfVar);
                break;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(xsfVar.j);
                paint3.setAlpha(xsfVar.a);
                canvas.drawRect(xsfVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(xsfVar.e());
                Bitmap bitmap = xsfVar.k;
                paint4.setAlpha(xsfVar.a);
                canvas.save();
                canvas.concat(xsfVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                break;
        }
    }
}
