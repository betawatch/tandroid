// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm1 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;

    public /* synthetic */ zm1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                r45 r45Var = hw1Var.R8;
                r45Var.b((Bitmap) obj2);
                em0.d(r45Var, hw1Var.fragmentView);
                hw1Var.S8.d();
                break;
            case 1:
                hw1Var.T8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                hw1Var.V8 = paint;
                Bitmap bitmap = hw1Var.T8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                hw1Var.U8 = bitmapShader;
                paint.setShader(bitmapShader);
                hw1Var.W8 = new Matrix();
                r45 r45Var2 = hw1Var.R8;
                r45Var2.b((Bitmap) obj2);
                em0.d(r45Var2, hw1Var.fragmentView);
                hw1Var.S8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                hw1Var.dd = false;
                if (!hw1Var.isFinished && m41.a(hw1Var)) {
                    z = true;
                }
                m41 b0 = z ? m41.b0(hw1Var) : m41.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, jh6.M0(2131747781, null), jh6.M0(2131747782, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    hw1Var.Cd(true);
                    break;
                }
                break;
            case 3:
                hw1Var.A8((Integer) obj, (Boolean) obj2);
                break;
            default:
                hw1Var.B8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
