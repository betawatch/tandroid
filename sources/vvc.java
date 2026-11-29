// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class vvc extends View {
    public final /* synthetic */ cwc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vvc(cwc cwcVar, Context context) {
        super(context);
        this.a = cwcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        cwc cwcVar = this.a;
        if (cwcVar.Z0 > 0.0f) {
            boolean z = cwcVar.Y0;
            float f = cwcVar.V0;
            float B = z ? yqb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = cwcVar.Y0;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : cwcVar.Z0 * 1.2f * B;
            bwc bwcVar = cwcVar.T0;
            if (bwcVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                cwcVar.t(canvas2, bwcVar, f3, f2, true);
            }
            bwc bwcVar2 = cwcVar.U0;
            if (bwcVar2 != null) {
                cwcVar.t(canvas2, bwcVar2, cwcVar.Y0 ? B : 1.0f, f2, false);
            }
        }
    }
}
