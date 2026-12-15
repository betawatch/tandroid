// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class xxc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xxc(zxc zxcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zxcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        zxc zxcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                zxcVar.j(canvas, rectF, zxcVar.j0 ? -1 : zxcVar.k0, 1.0f);
                break;
            default:
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                zxcVar.e(canvas, rectF2, zxcVar.j0 ? -1 : zxcVar.k0, 1.0f);
                break;
        }
    }
}
