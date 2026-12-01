// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class x6b extends ne0 {
    public final /* synthetic */ atb H;
    public final /* synthetic */ z6b I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6b(z6b z6bVar, Context context, atb atbVar) {
        super(context);
        this.I = z6bVar;
        this.H = atbVar;
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        z6b z6bVar = this.I;
        sbb sbbVar = z6bVar.r;
        t6b t6bVar = z6bVar.w;
        if (t6bVar == null || !(t6bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = gl.M(1.0f);
        sbbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        sbbVar.a = false;
        sbbVar.b = false;
        sbbVar.v = true;
        sbbVar.o = false;
        sbbVar.z = 1;
        sbbVar.J = this.H;
        vbb.h(0L, canvas, this.a, sbbVar);
    }
}
