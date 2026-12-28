// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xt9 extends FrameLayout {
    public final do9 a;
    public qhc b;

    public xt9(Context context, wie wieVar) {
        super(context);
        do9 do9Var = new do9(context, wieVar);
        this.a = do9Var;
        do9Var.setTextSize(1, Math.max(8, fna.S0 - 2));
        do9Var.setAllowNewlines(true);
        setCompact(false);
        addView(do9Var, nqh.e(-1, -2, 51));
    }

    public final void a() {
        do9 do9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) do9Var.getLayoutParams();
        qhc qhcVar = this.b;
        int i = qhcVar.align_right ? 5 : qhcVar.align_center ? 1 : 3;
        layoutParams.gravity = qhcVar.valign_middle ? i | 16 : qhcVar.valign_bottom ? i | 80 : i | 48;
        do9Var.setLayoutParams(layoutParams);
        qhc qhcVar2 = this.b;
        do9Var.setGravity(qhcVar2.align_right ? 53 : qhcVar2.align_center ? 49 : 51);
        do9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((ju9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(qhc qhcVar) {
        boolean z;
        this.b = qhcVar;
        a();
        CharSequence h = hee.h(qhcVar);
        if (qhcVar.header) {
            z = true;
            if (h.length() != 0) {
            }
            do9 do9Var = this.a;
            do9Var.setAutoBold(z);
            do9Var.setTextSilently(nz3.m(h, do9Var.getPaint().getFontMetricsInt(), false, null, 0));
            do9Var.f();
        }
        z = false;
        do9 do9Var2 = this.a;
        do9Var2.setAutoBold(z);
        do9Var2.setTextSilently(nz3.m(h, do9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        do9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        do9 do9Var = this.a;
        if (do9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) do9Var.getLeft()) && x < ((float) do9Var.getRight());
            boolean z2 = y < ((float) do9Var.getTop()) || y >= ((float) do9Var.getBottom());
            if (z && z2 && do9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - do9Var.getTop(), do9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - do9Var.getLeft(), max);
                boolean onTouchEvent = do9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        do9 do9Var = this.a;
        if (z) {
            do9Var.setPadding(nm.M(5.0f), nm.M(5.0f), nm.M(5.0f), nm.M(5.0f));
            do9Var.setMinHeight(nm.M(18.0f));
        } else {
            do9Var.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(9.0f));
            do9Var.setMinHeight(nm.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
