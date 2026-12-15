// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class wu9 extends FrameLayout {
    public final zo9 a;
    public TL_iv.pageTableCell b;

    public wu9(Context context, ayb aybVar) {
        super(context);
        zo9 zo9Var = new zo9(context, aybVar);
        this.a = zo9Var;
        zo9Var.setTextSize(1, Math.max(8, hoa.S0 - 2));
        zo9Var.setAllowNewlines(true);
        setCompact(false);
        addView(zo9Var, j3f.e(-1, -2, 51));
    }

    public final void a() {
        zo9 zo9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zo9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        zo9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        zo9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        zo9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((iv9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = gtb.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            zo9 zo9Var = this.a;
            zo9Var.setAutoBold(z);
            zo9Var.setTextSilently(ry3.m(h, zo9Var.getPaint().getFontMetricsInt(), false, null, 0));
            zo9Var.f();
        }
        z = false;
        zo9 zo9Var2 = this.a;
        zo9Var2.setAutoBold(z);
        zo9Var2.setTextSilently(ry3.m(h, zo9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        zo9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zo9 zo9Var = this.a;
        if (zo9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) zo9Var.getLeft()) && x < ((float) zo9Var.getRight());
            boolean z2 = y < ((float) zo9Var.getTop()) || y >= ((float) zo9Var.getBottom());
            if (z && z2 && zo9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - zo9Var.getTop(), zo9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - zo9Var.getLeft(), max);
                boolean onTouchEvent = zo9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        zo9 zo9Var = this.a;
        if (z) {
            zo9Var.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
            zo9Var.setMinHeight(bm.M(18.0f));
        } else {
            zo9Var.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(9.0f));
            zo9Var.setMinHeight(bm.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
