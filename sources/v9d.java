// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class v9d extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x9d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v9d(x9d x9dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = x9dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        x9d x9dVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                x9dVar.j(canvas, rectF, x9dVar.m0 ? -1 : x9dVar.n0, 1.0f);
                break;
            default:
                RectF rectF2 = cn.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                x9dVar.e(canvas, rectF2, x9dVar.m0 ? -1 : x9dVar.n0, 1.0f);
                break;
        }
    }
}
