// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class wyc extends View {
    public final /* synthetic */ dzc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wyc(dzc dzcVar, Context context) {
        super(context);
        this.a = dzcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        dzc dzcVar = this.a;
        if (dzcVar.Z0 > 0.0f) {
            boolean z = dzcVar.Y0;
            float f = dzcVar.V0;
            float B = z ? ttb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = dzcVar.Y0;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : dzcVar.Z0 * 1.2f * B;
            czc czcVar = dzcVar.T0;
            if (czcVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                dzcVar.t(canvas2, czcVar, f3, f2, true);
            }
            czc czcVar2 = dzcVar.U0;
            if (czcVar2 != null) {
                dzcVar.t(canvas2, czcVar2, dzcVar.Y0 ? B : 1.0f, f2, false);
            }
        }
    }
}
