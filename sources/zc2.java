// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zc2 implements bp4, bu5 {
    public final /* synthetic */ od2 a;

    public /* synthetic */ zc2(od2 od2Var) {
        this.a = od2Var;
    }

    @Override // bu5
    public final void g(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        this.a.e3(canvas, bitmap, bitmapShader, i, f, i2, i3);
    }

    @Override // bp4
    public final boolean run() {
        TLRPC.Message message;
        vj5 vj5Var;
        od2 od2Var = this.a;
        xa7 xa7Var = od2Var.W5;
        if (xa7Var == null || (message = xa7Var.k) == null) {
            return false;
        }
        if (xa7Var.D != 29 || ((vj5Var = od2Var.d6) != null && vj5Var.i)) {
            return (message.noforwards && !xa7.p3(message)) || od2Var.W5.f5() || od2Var.W5.I2();
        }
        return true;
    }
}
