// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class w1a extends FrameLayout {
    public final yv9 a;
    public TL_iv.pageTableCell b;

    public w1a(Context context, f6c f6cVar) {
        super(context);
        yv9 yv9Var = new yv9(context, f6cVar);
        this.a = yv9Var;
        yv9Var.setTextSize(1, Math.max(8, hwa.S0 - 2));
        yv9Var.setAllowNewlines(true);
        setCompact(false);
        addView(yv9Var, zdf.e(-1, -2, 51));
    }

    public final void a() {
        yv9 yv9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yv9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        yv9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        yv9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        yv9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((i2a.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = k1c.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            yv9 yv9Var = this.a;
            yv9Var.setAutoBold(z);
            yv9Var.setTextSilently(m14.m(h, yv9Var.getPaint().getFontMetricsInt(), false, null, 0));
            yv9Var.f();
        }
        z = false;
        yv9 yv9Var2 = this.a;
        yv9Var2.setAutoBold(z);
        yv9Var2.setTextSilently(m14.m(h, yv9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        yv9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        yv9 yv9Var = this.a;
        if (yv9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) yv9Var.getLeft()) && x < ((float) yv9Var.getRight());
            boolean z2 = y < ((float) yv9Var.getTop()) || y >= ((float) yv9Var.getBottom());
            if (z && z2 && yv9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - yv9Var.getTop(), yv9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - yv9Var.getLeft(), max);
                boolean onTouchEvent = yv9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        yv9 yv9Var = this.a;
        if (z) {
            yv9Var.setPadding(cm.M(5.0f), cm.M(5.0f), cm.M(5.0f), cm.M(5.0f));
            yv9Var.setMinHeight(cm.M(18.0f));
        } else {
            yv9Var.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(12.0f), cm.M(9.0f));
            yv9Var.setMinHeight(cm.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
