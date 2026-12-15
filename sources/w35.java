// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w35 extends elc {
    public final t03 c0;
    public TL_stories.PrepaidGiveaway d0;

    public w35(Context context) {
        super(context, 0, 0, false);
        this.c0 = new t03(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override // elc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(ki6.a0 ? 0.0f : bm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? bm.M(70.0f) : 0), getMeasuredHeight() - 1, gyb.h0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        t03 t03Var = this.c0;
        ad0 ad0Var = this.F;
        if (z) {
            ad0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            t03Var.c = valueOf;
            t03Var.e = t03Var.b.measureText(valueOf);
            t03Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            ad0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                ad0Var.h(-31392, -2796986);
            } else if (i == 6) {
                ad0Var.h(-10703110, -12481584);
            } else {
                ad0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(xo0.h() * prepaidGiveaway.quantity);
            t03Var.c = valueOf2;
            t03Var.e = t03Var.b.measureText(valueOf2);
            t03Var.invalidateSelf();
        }
        this.b.i(t03Var);
    }
}
