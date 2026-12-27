// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yse extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ate b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yse(ate ateVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ateVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        ate ateVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                ateVar.j(canvas, rectF, ateVar.m0 ? -1 : ateVar.n0, 1.0f);
                break;
            default:
                RectF rectF2 = an.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                ateVar.e(canvas, rectF2, ateVar.m0 ? -1 : ateVar.n0, 1.0f);
                break;
        }
    }
}
