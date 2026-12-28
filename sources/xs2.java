// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xs2 extends vs2 {
    public int d;
    public boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xs2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override // jtf
    public final void a0(Canvas canvas, xsf xsfVar) {
        switch (this.f) {
            case 0:
                u(canvas, xsfVar, xsfVar.b(), -16777216);
                break;
            default:
                u(canvas, xsfVar, xsfVar.e(), xsfVar.j);
                break;
        }
    }

    public final void u(Canvas canvas, xsf xsfVar, int i, int i2) {
        r(xsfVar.k, xsfVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((wka) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, xsfVar);
    }
}
