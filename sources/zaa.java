// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zaa extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final /* synthetic */ bba d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zaa(bba bbaVar, Context context) {
        super(context);
        this.d = bbaVar;
        this.a = new Paint(1);
        this.b = eyb.u0(eyb.b5, bbaVar.H0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(68.0f), new int[]{eyb.p1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = eyb.u0(eyb.b5, this.d.H0);
        if (u0 != this.b) {
            this.b = u0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(68.0f), new int[]{eyb.p1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
