// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.os.SystemClock;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yj5 extends t3b {
    public LinearGradient R0;
    public int S0;
    public final Matrix T0;
    public float U0;
    public float V0;
    public float W0;
    public float X0;
    public float Y0;
    public long Z0;
    public final /* synthetic */ rk5 a1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a1 = rk5Var;
        this.T0 = new Matrix();
        this.U0 = -1.0f;
    }

    @Override // t3b
    public final void d(int i) {
        super.d(i);
        int textWidth = getTextWidth();
        if (textWidth != this.S0) {
            float f = textWidth;
            this.Y0 = 1.3f * f;
            float textHeight = getTextHeight();
            float f2 = f * 2.0f;
            int v0 = j6c.v0(null, j6c.Rh, false);
            int v02 = j6c.v0(null, j6c.Th, false);
            int i2 = j6c.Sh;
            this.R0 = new LinearGradient(0.0f, textHeight, f2, 0.0f, new int[]{v0, v02, j6c.v0(null, i2, false), j6c.v0(null, i2, false)}, new float[]{0.0f, 0.38f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
            getPaint().setShader(this.R0);
            this.S0 = textWidth;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    @Override // t3b, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        long j;
        float f2;
        float f3;
        float i;
        float f4;
        if (this.R0 != null) {
            rk5 rk5Var = this.a1;
            bg2 bg2Var = rk5Var.S2;
            if (bg2Var != null && bg2Var.k()) {
                long currentTimeMillis = (rk5Var.S2.b.schedule_date * 1000) - ConnectionsManager.getInstance(rk5Var.m1.a).getCurrentTimeMillis();
                if (currentTimeMillis < 0) {
                    f = 1.0f;
                } else if (currentTimeMillis < 5000) {
                    f = 1.0f - (currentTimeMillis / 5000.0f);
                }
                Matrix matrix = this.T0;
                matrix.reset();
                matrix.postTranslate((-this.S0) * 0.7f * f, 0.0f);
                long elapsedRealtime = SystemClock.elapsedRealtime();
                j = elapsedRealtime - this.Z0;
                if (j > 20) {
                    j = 17;
                }
                this.Z0 = elapsedRealtime;
                f2 = this.W0;
                if (f2 != 0.0f || this.X0 >= f2) {
                    SecureRandom secureRandom = Utilities.b;
                    this.W0 = secureRandom.nextInt(v18.d3) + 1500;
                    this.X0 = 0.0f;
                    f3 = this.U0;
                    if (f3 == -1.0f) {
                        f3 = ((secureRandom.nextInt(100) - 50) * 0.2f) / 50.0f;
                        this.U0 = f3;
                    }
                    this.V0 = f3;
                    this.U0 = ((secureRandom.nextInt(100) - 50) * 0.2f) / 50.0f;
                }
                float f5 = j;
                i = xv2.i(f5 * 0.02f, rk5Var.H2, 1.0f * f5, this.X0);
                this.X0 = i;
                f4 = this.W0;
                if (i > f4) {
                    this.X0 = f4;
                    i = f4;
                }
                float interpolation = i83.g.getInterpolation(i / f4);
                float f6 = this.Y0;
                float f7 = this.V0;
                matrix.postTranslate(((((this.U0 - f7) * interpolation) + f7) * f6) - (f6 / 2.0f), 0.0f);
                this.R0.setLocalMatrix(matrix);
                invalidate();
            }
            f = 0.0f;
            Matrix matrix2 = this.T0;
            matrix2.reset();
            matrix2.postTranslate((-this.S0) * 0.7f * f, 0.0f);
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            j = elapsedRealtime2 - this.Z0;
            if (j > 20) {
            }
            this.Z0 = elapsedRealtime2;
            f2 = this.W0;
            if (f2 != 0.0f) {
            }
            SecureRandom secureRandom2 = Utilities.b;
            this.W0 = secureRandom2.nextInt(v18.d3) + 1500;
            this.X0 = 0.0f;
            f3 = this.U0;
            if (f3 == -1.0f) {
            }
            this.V0 = f3;
            this.U0 = ((secureRandom2.nextInt(100) - 50) * 0.2f) / 50.0f;
            float f52 = j;
            i = xv2.i(f52 * 0.02f, rk5Var.H2, 1.0f * f52, this.X0);
            this.X0 = i;
            f4 = this.W0;
            if (i > f4) {
            }
            float interpolation2 = i83.g.getInterpolation(i / f4);
            float f62 = this.Y0;
            float f72 = this.V0;
            matrix2.postTranslate(((((this.U0 - f72) * interpolation2) + f72) * f62) - (f62 / 2.0f), 0.0f);
            this.R0.setLocalMatrix(matrix2);
            invalidate();
        }
        super.onDraw(canvas);
    }
}
