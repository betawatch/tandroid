// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class zu9 extends FrameLayout {
    public final bp9 a;
    public TL_iv.pageTableCell b;

    public zu9(Context context, cyb cybVar) {
        super(context);
        bp9 bp9Var = new bp9(context, cybVar);
        this.a = bp9Var;
        bp9Var.setTextSize(1, Math.max(8, joa.S0 - 2));
        bp9Var.setAllowNewlines(true);
        setCompact(false);
        addView(bp9Var, l3f.e(-1, -2, 51));
    }

    public final void a() {
        bp9 bp9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bp9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        bp9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        bp9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        bp9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((lv9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = jtb.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            bp9 bp9Var = this.a;
            bp9Var.setAutoBold(z);
            bp9Var.setTextSilently(ry3.m(h, bp9Var.getPaint().getFontMetricsInt(), false, null, 0));
            bp9Var.f();
        }
        z = false;
        bp9 bp9Var2 = this.a;
        bp9Var2.setAutoBold(z);
        bp9Var2.setTextSilently(ry3.m(h, bp9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        bp9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        bp9 bp9Var = this.a;
        if (bp9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) bp9Var.getLeft()) && x < ((float) bp9Var.getRight());
            boolean z2 = y < ((float) bp9Var.getTop()) || y >= ((float) bp9Var.getBottom());
            if (z && z2 && bp9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - bp9Var.getTop(), bp9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - bp9Var.getLeft(), max);
                boolean onTouchEvent = bp9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        bp9 bp9Var = this.a;
        if (z) {
            bp9Var.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
            bp9Var.setMinHeight(bm.M(18.0f));
        } else {
            bp9Var.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(9.0f));
            bp9Var.setMinHeight(bm.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
