// default package

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class zxe extends ip {
    public final /* synthetic */ byte s;
    public final /* synthetic */ cye w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zxe(cye cyeVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = cyeVar;
    }

    public final /* synthetic */ void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final /* synthetic */ void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // ip, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        byte b2 = 1;
        cye cyeVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = cyeVar.a();
                float min = (((c > 0.0f ? Math.min(1.0f, cyeVar.c0 / c) : 1.0f) - a) * cyeVar.b0) + a;
                cyeVar.b = min;
                int save = canvas.save();
                canvas.scale(min, min, 0.0f, getHeight() / 2.0f);
                float f = (1.0f - cyeVar.b0) * cyeVar.k0.f(false, cyeVar.i0);
                hp drawable = getDrawable();
                Objects.requireNonNull(drawable);
                cyeVar.c(f, new xxe(drawable, b2), new lse(this, canvas, (byte) 15));
                canvas.restoreToCount(save);
                break;
            default:
                float f2 = (1.0f - cyeVar.b0) * cyeVar.k0.f(false, cyeVar.i0);
                hp drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                cyeVar.c(f2, new xxe(drawable2, b2), new lse(this, canvas, (byte) 16));
                break;
        }
    }
}
