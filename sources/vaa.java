// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vaa extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final /* synthetic */ xaa d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vaa(xaa xaaVar, Context context) {
        super(context);
        this.d = xaaVar;
        this.a = new Paint(1);
        this.b = vxb.u0(vxb.b5, xaaVar.H0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(68.0f), new int[]{vxb.p1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = vxb.u0(vxb.b5, this.d.H0);
        if (u0 != this.b) {
            this.b = u0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(68.0f), new int[]{vxb.p1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
