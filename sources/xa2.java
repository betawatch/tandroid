// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xa2 extends ksb {
    public final /* synthetic */ byte a0 = 0;

    public xa2(vy8 vy8Var, Context context, hy8 hy8Var) {
        super(18, hy8Var, context, false, false);
    }

    @Override // ksb
    public final int e(int i) {
        switch (this.a0) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                break;
        }
        return i;
    }

    @Override // ksb, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a0) {
            case 0:
                canvas.drawLine(fg6.a0 ? 0.0f : ul.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(20.0f) : 0), getMeasuredHeight() - 1, svb.j0);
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
