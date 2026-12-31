// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class wp9 extends FrameLayout {
    public final gk9 a;
    public kmc b;

    public wp9(Context context, wue wueVar) {
        super(context);
        gk9 gk9Var = new gk9(context, wueVar);
        this.a = gk9Var;
        gk9Var.setTextSize(1, Math.max(8, oia.S0 - 2));
        gk9Var.setAllowNewlines(true);
        setCompact(false);
        addView(gk9Var, g2i.e(-1, -2, 51));
    }

    public final void a() {
        gk9 gk9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gk9Var.getLayoutParams();
        kmc kmcVar = this.b;
        int i = kmcVar.align_right ? 5 : kmcVar.align_center ? 1 : 3;
        layoutParams.gravity = kmcVar.valign_middle ? i | 16 : kmcVar.valign_bottom ? i | 80 : i | 48;
        gk9Var.setLayoutParams(layoutParams);
        kmc kmcVar2 = this.b;
        gk9Var.setGravity(kmcVar2.align_right ? 53 : kmcVar2.align_center ? 49 : 51);
        gk9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((eq9.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(kmc kmcVar) {
        boolean z;
        this.b = kmcVar;
        a();
        CharSequence h = gqe.h(kmcVar);
        if (kmcVar.header) {
            z = true;
            if (h.length() != 0) {
            }
            gk9 gk9Var = this.a;
            gk9Var.setAutoBold(z);
            gk9Var.setTextSilently(wx3.m(h, gk9Var.getPaint().getFontMetricsInt(), false, null, 0));
            gk9Var.f();
        }
        z = false;
        gk9 gk9Var2 = this.a;
        gk9Var2.setAutoBold(z);
        gk9Var2.setTextSilently(wx3.m(h, gk9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        gk9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        gk9 gk9Var = this.a;
        if (gk9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) gk9Var.getLeft()) && x < ((float) gk9Var.getRight());
            boolean z2 = y < ((float) gk9Var.getTop()) || y >= ((float) gk9Var.getBottom());
            if (z && z2 && gk9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - gk9Var.getTop(), gk9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - gk9Var.getLeft(), max);
                boolean onTouchEvent = gk9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        gk9 gk9Var = this.a;
        if (z) {
            gk9Var.setPadding(pm.M(5.0f), pm.M(5.0f), pm.M(5.0f), pm.M(5.0f));
            gk9Var.setMinHeight(pm.M(18.0f));
        } else {
            gk9Var.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(9.0f));
            gk9Var.setMinHeight(pm.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
