// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
            float z2 = z ? zzb.z(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z3 = ezcVar.Y0;
            float f2 = (z3 || z2 >= 1.0f) ? -1.0f : ezcVar.Z0 * 1.2f * z2;
            dzc dzcVar = ezcVar.T0;
            if (dzcVar == null || z2 >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z3 ? 1.0f - z2 : 1.0f;
                canvas2 = canvas;
                ezcVar.t(canvas2, dzcVar, f3, f2, true);
            }
            dzc dzcVar2 = ezcVar.U0;
            if (dzcVar2 != null) {
                ezcVar.t(canvas2, dzcVar2, ezcVar.Y0 ? z2 : 1.0f, f2, false);
            }
        }
    }
}
