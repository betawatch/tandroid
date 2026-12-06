// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ws2 extends us2 {
    public int d;
    public boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ws2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override // c4d
    public final void B(Canvas canvas, q3d q3dVar) {
        switch (this.f) {
            case 0:
                h(canvas, q3dVar, q3dVar.b(), -16777216);
                break;
            default:
                h(canvas, q3dVar, q3dVar.e(), q3dVar.j);
                break;
        }
    }

    public final void h(Canvas canvas, q3d q3dVar, int i, int i2) {
        f(q3dVar.k, q3dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((vja) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, q3dVar);
    }
}
