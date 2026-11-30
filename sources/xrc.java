// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class xrc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zrc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xrc(zrc zrcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zrcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        zrc zrcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = hl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                zrcVar.j(canvas, rectF, zrcVar.h0 ? -1 : zrcVar.i0, 1.0f);
                break;
            default:
                RectF rectF2 = hl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                zrcVar.e(canvas, rectF2, zrcVar.h0 ? -1 : zrcVar.i0, 1.0f);
                break;
        }
    }
}
