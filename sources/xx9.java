// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class xx9 extends b6b {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final /* synthetic */ ey9 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx9(ey9 ey9Var, Context context) {
        super(context, null);
        this.e0 = ey9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ey9 ey9Var = this.e0;
        Rect rect = ey9Var.x;
        int q1 = ord.q1(ey9Var.M, ey9Var.getThemedColor(ord.X5));
        Paint paint = this.b0;
        paint.setColor(q1);
        if (!ey9Var.I || ey9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-an.M(7.0f), -an.M(7.0f));
        float V1 = an.V1(an.O(22.0f), 0.0f, ey9Var.M);
        an.Z1(ey9Var.M, ey9Var.H, rectF, rectF);
        rect.set(ey9Var.y.getBounds());
        ey9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ey9Var.y.s(V1);
        ey9Var.y.setAlpha((int) ((1.0f - ey9Var.M) * 255.0f));
        ey9Var.y.draw(canvas);
        ey9Var.y.setBounds(rect);
        rectF.inset(an.M(7.0f), an.M(7.0f));
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (ey9Var.w != null) {
            canvas.save();
            canvas.translate(an.Y1(ey9Var.M, ey9Var.K[0], ey9Var.L[0]), an.Y1(ey9Var.M, ey9Var.K[1], ey9Var.L[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, ey9Var.w.getWidth(), ey9Var.w.getHeight(), (int) ((1.0f - ey9Var.M) * 255.0f), 31);
            ey9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(an.V1(rectF.right, (ey9Var.C0.getX() + (ey9Var.e0.getX() + (ey9Var.d0.getX() + ey9Var.c0.getX()))) + ey9Var.C0.getWidth(), ey9Var.M) - ey9Var.w.s2.getWidth(), an.V1(rectF.bottom, (ey9Var.C0.getY() + (ey9Var.e0.getY() + (ey9Var.d0.getY() + ey9Var.c0.getY()))) + ey9Var.C0.getHeight(), ey9Var.M) - ey9Var.w.s2.getHeight());
            canvas.saveLayerAlpha(-an.M(6.0f), -an.M(6.0f), ey9Var.w.s2.getWidth(), ey9Var.w.s2.getHeight(), (int) ((1.0f - ey9Var.M) * 255.0f), 31);
            ey9Var.w.s2.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
        canvas.save();
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        ey9 ey9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (ey9Var.A0()) {
                sw2.v(null, 2131745564, new x51(ey9Var.b0, ey9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!ey9Var.T.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (r8.getY() < r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        j94 j94Var;
        ey9 ey9Var = this.e0;
        if (!ey9Var.T.y3.w() || !ey9Var.T.z3.onTouchEvent(motionEvent)) {
            int height = (!ey9Var.G0 || (j94Var = ey9Var.E0) == null) ? (getHeight() - an.M(60.0f)) - Math.max(Math.max(ey9Var.H0, ey9Var.X0), ey9Var.Y0) : (int) j94Var.getY();
            if (motionEvent.getAction() == 0 && ey9Var.F0 && motionEvent.getY() < height) {
                ey9Var.p0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > an.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.a0 = ey9Var.e0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - an.M(60.0f)) - Math.max(Math.max(ey9Var.H0, ey9Var.X0), ey9Var.Y0)));
                }
                if (!this.a0 || !ey9Var.T.n3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (ey9Var.T.z3.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getAction() == 0) {
            }
            if (!this.a0) {
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }
}
