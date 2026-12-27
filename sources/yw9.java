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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yw9 extends c5b {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final /* synthetic */ fx9 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw9(fx9 fx9Var, Context context) {
        super(context, null);
        this.e0 = fx9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fx9 fx9Var = this.e0;
        Rect rect = fx9Var.x;
        int q1 = fqd.q1(fx9Var.M, fx9Var.getThemedColor(fqd.X5));
        Paint paint = this.b0;
        paint.setColor(q1);
        if (!fx9Var.I || fx9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-an.M(7.0f), -an.M(7.0f));
        float V1 = an.V1(an.O(22.0f), 0.0f, fx9Var.M);
        an.Z1(fx9Var.M, fx9Var.H, rectF, rectF);
        rect.set(fx9Var.y.getBounds());
        fx9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        fx9Var.y.s(V1);
        fx9Var.y.setAlpha((int) ((1.0f - fx9Var.M) * 255.0f));
        fx9Var.y.draw(canvas);
        fx9Var.y.setBounds(rect);
        rectF.inset(an.M(7.0f), an.M(7.0f));
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (fx9Var.w != null) {
            canvas.save();
            canvas.translate(an.Y1(fx9Var.M, fx9Var.K[0], fx9Var.L[0]), an.Y1(fx9Var.M, fx9Var.K[1], fx9Var.L[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, fx9Var.w.getWidth(), fx9Var.w.getHeight(), (int) ((1.0f - fx9Var.M) * 255.0f), 31);
            fx9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(an.V1(rectF.right, (fx9Var.C0.getX() + (fx9Var.e0.getX() + (fx9Var.d0.getX() + fx9Var.c0.getX()))) + fx9Var.C0.getWidth(), fx9Var.M) - fx9Var.w.s2.getWidth(), an.V1(rectF.bottom, (fx9Var.C0.getY() + (fx9Var.e0.getY() + (fx9Var.d0.getY() + fx9Var.c0.getY()))) + fx9Var.C0.getHeight(), fx9Var.M) - fx9Var.w.s2.getHeight());
            canvas.saveLayerAlpha(-an.M(6.0f), -an.M(6.0f), fx9Var.w.s2.getWidth(), fx9Var.w.s2.getHeight(), (int) ((1.0f - fx9Var.M) * 255.0f), 31);
            fx9Var.w.s2.draw(canvas);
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
        fx9 fx9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (fx9Var.A0()) {
                rw2.v(null, 2131745564, new w51(fx9Var.b0, fx9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!fx9Var.T.m3(keyEvent)) {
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
        i94 i94Var;
        fx9 fx9Var = this.e0;
        if (!fx9Var.T.y3.w() || !fx9Var.T.z3.onTouchEvent(motionEvent)) {
            int height = (!fx9Var.G0 || (i94Var = fx9Var.E0) == null) ? (getHeight() - an.M(60.0f)) - Math.max(Math.max(fx9Var.H0, fx9Var.X0), fx9Var.Y0) : (int) i94Var.getY();
            if (motionEvent.getAction() == 0 && fx9Var.F0 && motionEvent.getY() < height) {
                fx9Var.p0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > an.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.a0 = fx9Var.e0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - an.M(60.0f)) - Math.max(Math.max(fx9Var.H0, fx9Var.X0), fx9Var.Y0)));
                }
                if (!this.a0 || !fx9Var.T.n3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (fx9Var.T.z3.b(motionEvent)) {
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
