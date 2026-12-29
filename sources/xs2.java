// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class xs2 extends ws2 {
    public final rma d;

    public xs2() {
        super((byte) 0);
        this.d = new rma(Shader.TileMode.CLAMP);
    }

    @Override // exf
    public final void Z(Canvas canvas, rwf rwfVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(rwfVar.c(), rwfVar);
        Bitmap a = rwfVar.a();
        rma rmaVar = this.d;
        boolean c = r | rmaVar.c(a);
        rmaVar.d.setLocalMatrix(rwfVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(rmaVar.d, ((rma) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, rwfVar);
    }
}
