// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym1 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ ym1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                k55 k55Var = gw1Var.R8;
                k55Var.c((Bitmap) obj2);
                em0.d(k55Var, gw1Var.fragmentView);
                gw1Var.S8.d();
                break;
            case 1:
                gw1Var.T8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                gw1Var.V8 = paint;
                Bitmap bitmap = gw1Var.T8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                gw1Var.U8 = bitmapShader;
                paint.setShader(bitmapShader);
                gw1Var.W8 = new Matrix();
                k55 k55Var2 = gw1Var.R8;
                k55Var2.c((Bitmap) obj2);
                em0.d(k55Var2, gw1Var.fragmentView);
                gw1Var.S8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                gw1Var.cd = false;
                if (!gw1Var.isFinished && m41.a(gw1Var)) {
                    z = true;
                }
                m41 b0 = z ? m41.b0(gw1Var) : m41.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, ki6.M0(2131747765, null), ki6.M0(2131747766, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    gw1Var.Ad(true);
                    break;
                }
                break;
            case 3:
                gw1Var.w8((Integer) obj, (Boolean) obj2);
                break;
            default:
                gw1Var.x8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
