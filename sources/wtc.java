// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class wtc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ytc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wtc(ytc ytcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ytcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        ytc ytcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                ytcVar.j(canvas, rectF, ytcVar.j0 ? -1 : ytcVar.k0, 1.0f);
                break;
            default:
                RectF rectF2 = ol.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                ytcVar.e(canvas, rectF2, ytcVar.j0 ? -1 : ytcVar.k0, 1.0f);
                break;
        }
    }
}
