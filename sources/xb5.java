// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xb5 extends RecyclerView {
    public final ub5 T0;
    public final Paint U0;
    public RenderNode V0;
    public float W0;
    public View X0;
    public wb5 Y0;
    public mb5 Z0;
    public int a1;
    public int b1;
    public int c1;

    public xb5(LaunchActivity launchActivity) {
        super(launchActivity);
        Paint paint = new Paint(1);
        this.U0 = paint;
        this.b1 = TLObject.FLAG_31;
        this.c1 = TLObject.FLAG_31;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(16.0f), 0, -16777216, Shader.TileMode.CLAMP));
        byte b = 7;
        setLayoutManager(new zs(b, 1, 1 == true ? 1 : 0));
        i(new bs1(b));
        ub5 ub5Var = new ub5(this);
        this.T0 = ub5Var;
        setAdapter(ub5Var);
        vb5 vb5Var = new vb5(this);
        vb5Var.m = false;
        vb5Var.C = false;
        vb5Var.o(r53.h);
        vb5Var.n(320L);
        setItemAnimator(vb5Var);
    }

    private float getMinChildY() {
        int childCount = getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                f = Math.min(f, childAt.getY());
            }
        }
        return f;
    }

    public final void F0(int i, TLRPC.InputGroupCall inputGroupCall) {
        int i2;
        ub5 ub5Var = this.T0;
        if (ub5Var.d && (i2 = ub5Var.e) != -1 && ub5Var.f != null) {
            GroupCallMessagesController.getInstance(i2).unsubscribeFromCallMessages(ub5Var.f.id, ub5Var);
        }
        ub5Var.e = i;
        ub5Var.f = inputGroupCall;
        if (ub5Var.d) {
            ub5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(ub5Var.f.id);
            ub5Var.f();
            GroupCallMessagesController.getInstance(i).subscribeToCallMessages(ub5Var.f.id, ub5Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredHeight = getMeasuredHeight() - this.a1;
        int L = hm.L(16.0f);
        int i = measuredHeight + L;
        int measuredHeight2 = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        float f = i;
        if (f < getMinChildY()) {
            super.dispatchDraw(canvas);
            return;
        }
        float f2 = measuredHeight;
        float f3 = measuredWidth;
        int saveLayer = canvas.saveLayer(0.0f, f2, f3, f, null);
        canvas.clipRect(0, measuredHeight, measuredWidth, i);
        this.b1 = measuredHeight;
        this.c1 = i;
        super.dispatchDraw(canvas);
        canvas.translate(0.0f, f2);
        canvas.drawRect(0.0f, 0.0f, f3, L, this.U0);
        canvas.restoreToCount(saveLayer);
        canvas.save();
        canvas.clipRect(0, i, measuredWidth, measuredHeight2);
        this.b1 = i;
        this.c1 = getMeasuredHeight();
        super.dispatchDraw(canvas);
        canvas.restore();
        this.b1 = TLObject.FLAG_31;
        this.c1 = TLObject.FLAG_31;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (y >= getMeasuredHeight() - this.a1) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof pb5) {
                        pb5 pb5Var = (pb5) childAt;
                        if (pb5Var.getVisibility() == 0) {
                            float x2 = x - childAt.getX();
                            float y2 = y - childAt.getY();
                            nb5 nb5Var = pb5Var.x;
                            if (!(nb5Var == null ? false : nb5Var.c.contains(x2, y2))) {
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.b1 != Integer.MIN_VALUE && view.getY() + view.getHeight() < this.b1) {
            return true;
        }
        if (this.c1 == Integer.MIN_VALUE || view.getY() <= this.c1) {
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ub5 ub5Var = this.T0;
        ub5Var.d = true;
        int i = ub5Var.e;
        if (i == -1 || ub5Var.f == null) {
            return;
        }
        ub5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(ub5Var.f.id);
        ub5Var.f();
        GroupCallMessagesController.getInstance(ub5Var.e).subscribeToCallMessages(ub5Var.f.id, ub5Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ub5 ub5Var = this.T0;
        ub5Var.d = false;
        int i = ub5Var.e;
        if (i == -1 || ub5Var.f == null) {
            return;
        }
        GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(ub5Var.f.id, ub5Var);
    }

    public void setBlurRoot(View view) {
        this.X0 = view;
    }

    public void setClickCellDelegate(mb5 mb5Var) {
        this.Z0 = mb5Var;
    }

    public void setDelegate(wb5 wb5Var) {
        this.Y0 = wb5Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            invalidate();
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).invalidate();
            }
        }
    }

    public void setVisibleHeight(int i) {
        if (this.a1 != i) {
            this.a1 = i;
            invalidate();
        }
    }
}
