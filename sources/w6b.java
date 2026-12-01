// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w6b extends ne0 {
    public final /* synthetic */ ysb H;
    public final /* synthetic */ y6b I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6b(y6b y6bVar, Context context, ysb ysbVar) {
        super(context);
        this.I = y6bVar;
        this.H = ysbVar;
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        y6b y6bVar = this.I;
        qbb qbbVar = y6bVar.r;
        s6b s6bVar = y6bVar.w;
        if (s6bVar == null || !(s6bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = gl.M(1.0f);
        qbbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        qbbVar.a = false;
        qbbVar.b = false;
        qbbVar.v = true;
        qbbVar.o = false;
        qbbVar.z = 1;
        qbbVar.J = this.H;
        tbb.h(0L, canvas, this.a, qbbVar);
    }
}
