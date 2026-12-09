// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class yzc extends io {
    public final /* synthetic */ byte s;
    public final /* synthetic */ b0d w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yzc(b0d b0dVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = b0dVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // io, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 17;
        b0d b0dVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = b0dVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, b0dVar.V / c) : 1.0f) - a) * b0dVar.U) + a;
                b0dVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - b0dVar.U) * b0dVar.g0.e(false, b0dVar.e0);
                ho drawable = getDrawable();
                Objects.requireNonNull(drawable);
                b0dVar.c(e, new j1c(drawable, b2), new gwc(this, canvas, (byte) 12));
                canvas.restoreToCount(save);
                break;
            default:
                float e2 = (1.0f - b0dVar.U) * b0dVar.g0.e(false, b0dVar.e0);
                ho drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                b0dVar.c(e2, new j1c(drawable2, b2), new gwc(this, canvas, (byte) 13));
                break;
        }
    }
}
