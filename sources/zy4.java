// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zy4 extends mdc {
    public final ly2 c0;
    public TL_stories.PrepaidGiveaway d0;

    public zy4(Context context) {
        super(context, 0, 0, false);
        this.c0 = new ly2(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override // mdc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(sc6.a0 ? 0.0f : gl.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(70.0f) : 0), getMeasuredHeight() - 1, pqb.j0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        ly2 ly2Var = this.c0;
        rb0 rb0Var = this.F;
        if (z) {
            rb0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            ly2Var.c = valueOf;
            ly2Var.e = ly2Var.b.measureText(valueOf);
            ly2Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            rb0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                rb0Var.h(-31392, -2796986);
            } else if (i == 6) {
                rb0Var.h(-10703110, -12481584);
            } else {
                rb0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(on0.h() * prepaidGiveaway.quantity);
            ly2Var.c = valueOf2;
            ly2Var.e = ly2Var.b.measureText(valueOf2);
            ly2Var.invalidateSelf();
        }
        this.b.i(ly2Var);
    }
}
