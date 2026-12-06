// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class zs9 extends FrameLayout {
    public final en9 a;
    public TL_iv.pageTableCell b;

    public zs9(Context context, nvb nvbVar) {
        super(context);
        en9 en9Var = new en9(context, nvbVar);
        this.a = en9Var;
        en9Var.setTextSize(1, Math.max(8, fma.R0 - 2));
        en9Var.setAllowNewlines(true);
        setCompact(false);
        addView(en9Var, n0f.e(-1, -2, 51));
    }

    public final void a() {
        en9 en9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) en9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        int i = pagetablecell.align_right ? 5 : pagetablecell.align_center ? 1 : 3;
        layoutParams.gravity = pagetablecell.valign_middle ? i | 16 : pagetablecell.valign_bottom ? i | 80 : i | 48;
        en9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        en9Var.setGravity(pagetablecell2.align_right ? 53 : pagetablecell2.align_center ? 49 : 51);
        en9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((mt9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TL_iv.pageTableCell pagetablecell) {
        boolean z;
        this.b = pagetablecell;
        a();
        CharSequence h = sqb.h(pagetablecell);
        if (pagetablecell.header) {
            z = true;
            if (h.length() != 0) {
            }
            en9 en9Var = this.a;
            en9Var.setAutoBold(z);
            en9Var.setTextSilently(yx3.m(h, en9Var.getPaint().getFontMetricsInt(), false, null, 0));
            en9Var.f();
        }
        z = false;
        en9 en9Var2 = this.a;
        en9Var2.setAutoBold(z);
        en9Var2.setTextSilently(yx3.m(h, en9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        en9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        en9 en9Var = this.a;
        if (en9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) en9Var.getLeft()) && x < ((float) en9Var.getRight());
            boolean z2 = y < ((float) en9Var.getTop()) || y >= ((float) en9Var.getBottom());
            if (z && z2 && en9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - en9Var.getTop(), en9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - en9Var.getLeft(), max);
                boolean onTouchEvent = en9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        en9 en9Var = this.a;
        if (z) {
            en9Var.setPadding(ul.M(5.0f), ul.M(5.0f), ul.M(5.0f), ul.M(5.0f));
            en9Var.setMinHeight(ul.M(18.0f));
        } else {
            en9Var.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(12.0f), ul.M(9.0f));
            en9Var.setMinHeight(ul.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
