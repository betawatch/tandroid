// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class zyc extends vn {
    public final /* synthetic */ byte s;
    public final /* synthetic */ czc w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zyc(czc czcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = czcVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // vn, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 16;
        czc czcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = czcVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, czcVar.V / c) : 1.0f) - a) * czcVar.U) + a;
                czcVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - czcVar.U) * czcVar.g0.e(false, czcVar.e0);
                un drawable = getDrawable();
                Objects.requireNonNull(drawable);
                czcVar.c(e, new t0c(drawable, b2), new ixc(this, canvas, (byte) 2));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - czcVar.U) * czcVar.g0.e(false, czcVar.e0);
                un drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                czcVar.c(e2, new t0c(drawable2, b2), new ixc(this, canvas, (byte) 3));
                break;
        }
    }
}
