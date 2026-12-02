// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class xyc extends View {
    public final /* synthetic */ ezc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xyc(ezc ezcVar, Context context) {
        super(context);
        this.a = ezcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        ezc ezcVar = this.a;
        if (ezcVar.Z0 > 0.0f) {
            boolean z = ezcVar.Y0;
            float f = ezcVar.V0;
            float B = z ? utb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = ezcVar.Y0;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : ezcVar.Z0 * 1.2f * B;
            dzc dzcVar = ezcVar.T0;
            if (dzcVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                ezcVar.t(canvas2, dzcVar, f3, f2, true);
            }
            dzc dzcVar2 = ezcVar.U0;
            if (dzcVar2 != null) {
                ezcVar.t(canvas2, dzcVar2, ezcVar.Y0 ? B : 1.0f, f2, false);
            }
        }
    }
}
