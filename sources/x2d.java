// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class x2d extends View {
    public final /* synthetic */ e3d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2d(e3d e3dVar, Context context) {
        super(context);
        this.a = e3dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        e3d e3dVar = this.a;
        if (e3dVar.Z0 > 0.0f) {
            boolean z = e3dVar.Y0;
            float f = e3dVar.V0;
            float z2 = z ? c4c.z(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z3 = e3dVar.Y0;
            float f2 = (z3 || z2 >= 1.0f) ? -1.0f : e3dVar.Z0 * 1.2f * z2;
            d3d d3dVar = e3dVar.T0;
            if (d3dVar == null || z2 >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z3 ? 1.0f - z2 : 1.0f;
                canvas2 = canvas;
                e3dVar.t(canvas2, d3dVar, f3, f2, true);
            }
            d3d d3dVar2 = e3dVar.U0;
            if (d3dVar2 != null) {
                e3dVar.t(canvas2, d3dVar2, e3dVar.Y0 ? z2 : 1.0f, f2, false);
            }
        }
    }
}
