// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class wwf extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ywf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wwf(ywf ywfVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ywfVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        ywf ywfVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                ywfVar.j(canvas, rectF, ywfVar.m0 ? -1 : ywfVar.n0, 1.0f);
                break;
            default:
                RectF rectF2 = pm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                ywfVar.e(canvas, rectF2, ywfVar.m0 ? -1 : ywfVar.n0, 1.0f);
                break;
        }
    }
}
