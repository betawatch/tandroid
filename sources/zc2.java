// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zc2 extends hod {
    public final /* synthetic */ byte e0 = 0;

    public zc2(b99 b99Var, Context context, krd krdVar) {
        super(18, krdVar, context, false, false);
    }

    @Override // hod
    public final int e(int i) {
        switch (this.e0) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                break;
        }
        return i;
    }

    @Override // hod, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.e0) {
            case 0:
                canvas.drawLine(qo6.a0 ? 0.0f : an.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(20.0f) : 0), getMeasuredHeight() - 1, ord.h0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ zc2(Context context) {
        super(context);
    }
}
