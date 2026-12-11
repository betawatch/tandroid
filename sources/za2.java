// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class za2 extends btb {
    public final /* synthetic */ byte b0 = 0;

    public za2(uz8 uz8Var, Context context, ez8 ez8Var) {
        super(18, ez8Var, context, false, false);
    }

    @Override // btb
    public final int e(int i) {
        switch (this.b0) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                break;
        }
        return i;
    }

    @Override // btb, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.b0) {
            case 0:
                canvas.drawLine(jh6.a0 ? 0.0f : am.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(20.0f) : 0), getMeasuredHeight() - 1, jwb.j0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ za2(Context context) {
        super(context);
    }
}
