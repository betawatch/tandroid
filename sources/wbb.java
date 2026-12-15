// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wbb extends mf0 {
    public final /* synthetic */ cyb H;
    public final /* synthetic */ ybb I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wbb(ybb ybbVar, Context context, cyb cybVar) {
        super(context);
        this.I = ybbVar;
        this.H = cybVar;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        ybb ybbVar = this.I;
        rgb rgbVar = ybbVar.r;
        sbb sbbVar = ybbVar.w;
        if (sbbVar == null || !(sbbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = bm.M(1.0f);
        rgbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        rgbVar.a = false;
        rgbVar.b = false;
        rgbVar.v = true;
        rgbVar.o = false;
        rgbVar.z = 1;
        rgbVar.J = this.H;
        ugb.h(0L, canvas, this.a, rgbVar);
    }
}
