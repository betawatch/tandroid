// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ws2 extends vs2 {
    public final wka d;

    public ws2() {
        super((byte) 0);
        this.d = new wka(Shader.TileMode.CLAMP);
    }

    @Override // jtf
    public final void a0(Canvas canvas, xsf xsfVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(xsfVar.c(), xsfVar);
        Bitmap a = xsfVar.a();
        wka wkaVar = this.d;
        boolean c = r | wkaVar.c(a);
        wkaVar.d.setLocalMatrix(xsfVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(wkaVar.d, ((wka) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, xsfVar);
    }
}
