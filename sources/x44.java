// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x44 extends lf0 {
    public final /* synthetic */ y44 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x44(y44 y44Var, Context context) {
        super(context);
        this.H = y44Var;
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        y44 y44Var = this.H;
        a54 a54Var = y44Var.d;
        boolean z = y44Var.c;
        if (z) {
            return;
        }
        if (!dy6.d0(a54Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || a54Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - bm.M(8.0f), bm.M(14.0f), bm.M(3.0f), a54Var.t1);
    }
}
