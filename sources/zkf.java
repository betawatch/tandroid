// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class zkf extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ blf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zkf(blf blfVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = blfVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        blf blfVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                blfVar.j(canvas, rectF, blfVar.m0 ? -1 : blfVar.n0, 1.0f);
                break;
            default:
                RectF rectF2 = nm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                blfVar.e(canvas, rectF2, blfVar.m0 ? -1 : blfVar.n0, 1.0f);
                break;
        }
    }
}
