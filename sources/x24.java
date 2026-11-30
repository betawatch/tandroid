// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x24 extends de0 {
    public final /* synthetic */ y24 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x24(y24 y24Var, Context context) {
        super(context);
        this.H = y24Var;
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        y24 y24Var = this.H;
        a34 a34Var = y24Var.d;
        boolean z = y24Var.c;
        if (z) {
            return;
        }
        if (!qu6.d0(a34Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || a34Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - hl.M(8.0f), hl.M(14.0f), hl.M(3.0f), a34Var.t1);
    }
}
