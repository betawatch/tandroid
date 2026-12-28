// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class zpf extends View {
    public final /* synthetic */ hqf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpf(hqf hqfVar, Context context) {
        super(context);
        this.a = hqfVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        hqf hqfVar = this.a;
        if (hqfVar.c1 > 0.0f) {
            boolean z = hqfVar.b1;
            float f = hqfVar.Y0;
            float B = z ? emb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = hqfVar.b1;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : hqfVar.c1 * 1.2f * B;
            gqf gqfVar = hqfVar.W0;
            if (gqfVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                hqfVar.t(canvas2, gqfVar, f3, f2, true);
            }
            gqf gqfVar2 = hqfVar.X0;
            if (gqfVar2 != null) {
                hqfVar.t(canvas2, gqfVar2, hqfVar.b1 ? B : 1.0f, f2, false);
            }
        }
    }
}
