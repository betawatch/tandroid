// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class wwc extends View {
    public final /* synthetic */ dxc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wwc(dxc dxcVar, Context context) {
        super(context);
        this.a = dxcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        dxc dxcVar = this.a;
        if (dxcVar.Z0 > 0.0f) {
            boolean z = dxcVar.Y0;
            float f = dxcVar.V0;
            float B = z ? irb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = dxcVar.Y0;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : dxcVar.Z0 * 1.2f * B;
            cxc cxcVar = dxcVar.T0;
            if (cxcVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                dxcVar.t(canvas2, cxcVar, f3, f2, true);
            }
            cxc cxcVar2 = dxcVar.U0;
            if (cxcVar2 != null) {
                dxcVar.t(canvas2, cxcVar2, dxcVar.Y0 ? B : 1.0f, f2, false);
            }
        }
    }
}
