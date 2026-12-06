// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm1 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ xm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                m35 m35Var = gw1Var.R8;
                m35Var.b((Bitmap) obj2);
                yl0.d(m35Var, gw1Var.fragmentView);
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
                m35 m35Var2 = gw1Var.R8;
                m35Var2.b((Bitmap) obj2);
                yl0.d(m35Var2, gw1Var.fragmentView);
                gw1Var.S8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                gw1Var.Zc = false;
                if (!gw1Var.isFinished && h41.a(gw1Var)) {
                    z = true;
                }
                h41 b0 = z ? h41.b0(gw1Var) : h41.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, fg6.M0(2131747798, null), fg6.M0(2131747799, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    gw1Var.Bd(true);
                    break;
                }
                break;
            case 3:
                gw1Var.z8((Integer) obj, (Boolean) obj2);
                break;
            default:
                gw1Var.A8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
