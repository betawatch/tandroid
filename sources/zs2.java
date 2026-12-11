// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class zs2 extends ys2 {
    public final kka d;

    public zs2() {
        super((byte) 0);
        this.d = new kka(Shader.TileMode.CLAMP);
    }

    @Override // n4d
    public final void E(Canvas canvas, b4d b4dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(b4dVar.c(), b4dVar);
        Bitmap a = b4dVar.a();
        kka kkaVar = this.d;
        boolean c = f | kkaVar.c(a);
        kkaVar.d.setLocalMatrix(b4dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(kkaVar.d, ((kka) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, b4dVar);
    }
}
