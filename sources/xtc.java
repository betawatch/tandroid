// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class xtc extends hn {
    public final /* synthetic */ byte s;
    public final /* synthetic */ auc w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xtc(auc aucVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = aucVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // hn, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 17;
        auc aucVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = aucVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, aucVar.V / c) : 1.0f) - a) * aucVar.U) + a;
                aucVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - aucVar.U) * aucVar.g0.e(false, aucVar.e0);
                gn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                aucVar.c(e, new lvb(drawable, b2), new fmc(this, canvas, (byte) 19));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - aucVar.U) * aucVar.g0.e(false, aucVar.e0);
                gn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                aucVar.c(e2, new lvb(drawable2, b2), new fmc(this, canvas, (byte) 20));
                break;
        }
    }
}
