// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xn5 extends RadialProgressView {
    public final /* synthetic */ byte R = 0;
    public final Paint S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn5(bo5 bo5Var, Context context) {
        super(context, null);
        this.T = bo5Var;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }

    @Override // org.telegram.ui.Components.RadialProgressView, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.R;
        Object obj = this.T;
        Paint paint = this.S;
        switch (b) {
            case 0:
                bo5 bo5Var = (bo5) obj;
                vg0 vg0Var = bo5Var.b;
                if (vg0Var.getImageReceiver().D() && vg0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (vg0Var.getAlpha() * vg0Var.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                bo5Var.y.setProgressColor(fr2.p(-1, (int) (vg0Var.getAlpha() * vg0Var.getImageReceiver().l1 * 255.0f)));
                super.onDraw(canvas);
                break;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                o69 o69Var = profileActivity.i0;
                if (o69Var != null && o69Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (profileActivity.i0.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                break;
            default:
                jta jtaVar = (jta) obj;
                vg0 vg0Var2 = jtaVar.K;
                if (vg0Var2 != null && vg0Var2.getImageReceiver().D()) {
                    paint.setAlpha((int) (jtaVar.K.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn5(jta jtaVar, Context context) {
        super(context, null);
        this.T = jtaVar;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.T = profileActivity;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }
}
