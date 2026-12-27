// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yxe extends View {
    public final /* synthetic */ gye a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yxe(gye gyeVar, Context context) {
        super(context);
        this.a = gyeVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        gye gyeVar = this.a;
        if (gyeVar.c1 > 0.0f) {
            boolean z = gyeVar.b1;
            float f = gyeVar.Y0;
            float B = z ? uwb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = gyeVar.b1;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : gyeVar.c1 * 1.2f * B;
            fye fyeVar = gyeVar.W0;
            if (fyeVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                gyeVar.t(canvas2, fyeVar, f3, f2, true);
            }
            fye fyeVar2 = gyeVar.X0;
            if (fyeVar2 != null) {
                gyeVar.t(canvas2, fyeVar2, gyeVar.b1 ? B : 1.0f, f2, false);
            }
        }
    }
}
