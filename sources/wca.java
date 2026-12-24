// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wca extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final /* synthetic */ yca d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wca(yca ycaVar, Context context) {
        super(context);
        this.d = ycaVar;
        this.a = new Paint(1);
        this.b = p0c.u0(p0c.b5, ycaVar.H0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(68.0f), new int[]{p0c.p1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = p0c.u0(p0c.b5, this.d.H0);
        if (u0 != this.b) {
            this.b = u0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(68.0f), new int[]{p0c.p1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
