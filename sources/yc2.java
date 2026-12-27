// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yc2 extends ymd {
    public final /* synthetic */ byte e0 = 0;

    public yc2(c89 c89Var, Context context, bqd bqdVar) {
        super(18, bqdVar, context, false, false);
    }

    @Override // ymd
    public final int e(int i) {
        switch (this.e0) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                break;
        }
        return i;
    }

    @Override // ymd, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.e0) {
            case 0:
                canvas.drawLine(oo6.a0 ? 0.0f : an.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(20.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ yc2(Context context) {
        super(context);
    }
}
