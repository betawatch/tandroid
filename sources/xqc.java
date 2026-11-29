// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xqc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zqc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xqc(zqc zqcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zqcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        zqc zqcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                zqcVar.j(canvas, rectF, zqcVar.h0 ? -1 : zqcVar.i0, 1.0f);
                break;
            default:
                RectF rectF2 = hm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                zqcVar.e(canvas, rectF2, zqcVar.h0 ? -1 : zqcVar.i0, 1.0f);
                break;
        }
    }
}
