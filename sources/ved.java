// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ved extends View {
    public final /* synthetic */ dfd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ved(dfd dfdVar, Context context) {
        super(context);
        this.a = dfdVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        dfd dfdVar = this.a;
        if (dfdVar.c1 > 0.0f) {
            boolean z = dfdVar.b1;
            float f = dfdVar.Y0;
            float B = z ? bxb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = dfdVar.b1;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : dfdVar.c1 * 1.2f * B;
            cfd cfdVar = dfdVar.W0;
            if (cfdVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                dfdVar.t(canvas2, cfdVar, f3, f2, true);
            }
            cfd cfdVar2 = dfdVar.X0;
            if (cfdVar2 != null) {
                dfdVar.t(canvas2, cfdVar2, dfdVar.b1 ? B : 1.0f, f2, false);
            }
        }
    }
}
