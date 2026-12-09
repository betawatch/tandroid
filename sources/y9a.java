// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y9a extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final /* synthetic */ aaa d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9a(aaa aaaVar, Context context) {
        super(context);
        this.d = aaaVar;
        this.a = new Paint(1);
        this.b = nwb.w0(nwb.h5, aaaVar.H0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(68.0f), new int[]{nwb.r1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = nwb.w0(nwb.h5, this.d.H0);
        if (w0 != this.b) {
            this.b = w0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(68.0f), new int[]{nwb.r1(0.0f, w0), w0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
