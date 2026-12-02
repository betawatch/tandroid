// default package

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class x11 extends FrameLayout {
    public final /* synthetic */ h31 E;
    public final l21 a;
    public final Rect b;
    public final GestureDetector c;
    public boolean d;
    public boolean e;
    public float f;
    public float h;
    public float n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public final /* synthetic */ FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x11(h31 h31Var, l21 l21Var, FrameLayout frameLayout) {
        super(l21Var.getContext());
        this.E = h31Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = l21Var;
        GestureDetector gestureDetector = new GestureDetector(l21Var.getContext(), new w21(this, l21Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(l21Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0119  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean z = this.e;
        l21 l21Var = this.a;
        if (!z) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.b;
            l21Var.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
        }
        this.c.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        FrameLayout frameLayout = this.y;
        h31 h31Var = this.E;
        byte b = 1;
        if (actionMasked == 0) {
            if (!this.e && !this.s) {
                l21Var.animate().cancel();
                this.n = 0.0f;
                this.h = 0.0f;
                this.r = false;
                this.f = l21Var.getTranslationX();
                System.currentTimeMillis();
                h31 h31Var2 = l21Var.bulletin;
                this.d = h31Var2 == null || h31Var2.n;
                this.e = true;
                h31Var.i(false);
                if (frameLayout.getParent() != null) {
                    frameLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (l21Var.onClickListener != null) {
                    l21Var.setPressed(true);
                    return true;
                }
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && this.e) {
            if (!this.s) {
                if (Math.abs(this.f) > l21Var.getWidth() / 3.0f) {
                    float signum = Math.signum(this.f) * l21Var.getWidth();
                    float f = this.f;
                    l21Var.animate().translationX(signum).alpha(((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) < 0 && this.w) || ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 && this.x) ? 0.0f : 1.0f).setDuration(200L).setInterpolator(gl.G).withEndAction(new gt(this, signum, b)).start();
                    this.e = false;
                    h31Var.i(true);
                    if (frameLayout.getParent() != null) {
                        frameLayout.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (l21Var.onClickListener != null) {
                        l21Var.setPressed(false);
                    }
                } else {
                    l21Var.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
                }
            }
            if (actionMasked == 1 && l21Var.isPressed() && (onClickListener = l21Var.onClickListener) != null && !this.r) {
                onClickListener.onClick(l21Var);
            }
            this.e = false;
            h31Var.i(true);
            if (frameLayout.getParent() != null) {
            }
            if (l21Var.onClickListener != null) {
            }
        }
        return true;
    }
}
