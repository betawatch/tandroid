// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class xtc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ztc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xtc(ztc ztcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ztcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        ztc ztcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                ztcVar.j(canvas, rectF, ztcVar.j0 ? -1 : ztcVar.k0, 1.0f);
                break;
            default:
                RectF rectF2 = pl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                ztcVar.e(canvas, rectF2, ztcVar.j0 ? -1 : ztcVar.k0, 1.0f);
                break;
        }
    }
}
