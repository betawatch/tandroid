// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vd5 extends RadialProgressView {
    public final /* synthetic */ byte R = 1;
    public final Paint S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd5(zd5 zd5Var, Context context) {
        super(context, null);
        this.T = zd5Var;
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
                zd5 zd5Var = (zd5) obj;
                vf0 vf0Var = zd5Var.b;
                if (vf0Var.getImageReceiver().D() && vf0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (vf0Var.getAlpha() * vf0Var.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                zd5Var.y.setProgressColor(im2.p(-1, (int) (vf0Var.getAlpha() * vf0Var.getImageReceiver().l1 * 255.0f)));
                super.onDraw(canvas);
                break;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                js8 js8Var = profileActivity.i0;
                if (js8Var != null && js8Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (profileActivity.i0.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                break;
            default:
                xaa xaaVar = (xaa) obj;
                vf0 vf0Var2 = xaaVar.K;
                if (vf0Var2 != null && vf0Var2.getImageReceiver().D()) {
                    paint.setAlpha((int) (xaaVar.K.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd5(xaa xaaVar, Context context) {
        super(context, null);
        this.T = xaaVar;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.T = profileActivity;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }
}
