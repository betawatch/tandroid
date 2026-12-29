// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ys2 extends ws2 {
    public int d;
    public boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ys2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override // exf
    public final void Z(Canvas canvas, rwf rwfVar) {
        switch (this.f) {
            case 0:
                u(canvas, rwfVar, rwfVar.b(), -16777216);
                break;
            default:
                u(canvas, rwfVar, rwfVar.e(), rwfVar.j);
                break;
        }
    }

    public final void u(Canvas canvas, rwf rwfVar, int i, int i2) {
        r(rwfVar.k, rwfVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((rma) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, rwfVar);
    }
}
