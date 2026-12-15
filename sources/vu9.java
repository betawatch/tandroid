// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class vu9 extends FrameLayout {
    public final yo9 a;
    public TL_iv.pageTableCell b;

    public vu9(Context context, yxb yxbVar) {
        super(context);
        yo9 yo9Var = new yo9(context, yxbVar);
        this.a = yo9Var;
        yo9Var.setTextSize(1, Math.max(8, goa.S0 - 2));
        yo9Var.setAllowNewlines(true);
        setCompact(false);
        addView(yo9Var, h3f.e(-1, -2, 51));
    }

    public final void a() {
        yo9 yo9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yo9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        yo9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        yo9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        yo9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((hv9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = dtb.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            yo9 yo9Var = this.a;
            yo9Var.setAutoBold(z);
            yo9Var.setTextSilently(qy3.m(h, yo9Var.getPaint().getFontMetricsInt(), false, null, 0));
            yo9Var.f();
        }
        z = false;
        yo9 yo9Var2 = this.a;
        yo9Var2.setAutoBold(z);
        yo9Var2.setTextSilently(qy3.m(h, yo9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        yo9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        yo9 yo9Var = this.a;
        if (yo9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) yo9Var.getLeft()) && x < ((float) yo9Var.getRight());
            boolean z2 = y < ((float) yo9Var.getTop()) || y >= ((float) yo9Var.getBottom());
            if (z && z2 && yo9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - yo9Var.getTop(), yo9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - yo9Var.getLeft(), max);
                boolean onTouchEvent = yo9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        yo9 yo9Var = this.a;
        if (z) {
            yo9Var.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
            yo9Var.setMinHeight(bm.M(18.0f));
        } else {
            yo9Var.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(9.0f));
            yo9Var.setMinHeight(bm.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
