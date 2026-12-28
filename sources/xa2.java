// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xa2 extends tfe {
    public final /* synthetic */ byte e0 = 0;

    public xa2(i09 i09Var, Context context, wie wieVar) {
        super(18, wieVar, context, false, false);
    }

    @Override // tfe
    public final int e(int i) {
        switch (this.e0) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                break;
        }
        return i;
    }

    @Override // tfe, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.e0) {
            case 0:
                canvas.drawLine(ki6.a0 ? 0.0f : nm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(20.0f) : 0), getMeasuredHeight() - 1, aje.h0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ xa2(Context context) {
        super(context);
    }
}
