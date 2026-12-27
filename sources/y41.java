// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y41 extends vl9 {
    public final /* synthetic */ byte q1 = 0;
    public final /* synthetic */ Object r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y41(h13 h13Var, Context context, int i, krd krdVar) {
        super(4, i, krdVar, context, null);
        this.r1 = h13Var;
    }

    @Override // vl9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        q51 q51Var;
        switch (this.q1) {
            case 0:
                b51 b51Var = (b51) this.r1;
                if (motionEvent.getAction() == 0) {
                    q51 q51Var2 = b51Var.n;
                    if (q51Var2 != null) {
                        q51Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (q51Var = b51Var.n) != null) {
                    q51Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // vl9
    public final void g() {
        switch (this.q1) {
            case 1:
                super.g();
                h13 h13Var = (h13) this.r1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = h13Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) h13Var.w.getSystemService("window")).updateViewLayout(h13Var.y, h13Var.x);
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // vl9
    public final void j() {
        switch (this.q1) {
            case 0:
                q51 q51Var = q51.x;
                if (q51Var != null) {
                    q51Var.i(false);
                }
                ((b51) this.r1).d.getReactionsWindow().c.setOnClickListener(new j1(this, (byte) 25));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y41(b51 b51Var, e eVar, Context context, int i, krd krdVar) {
        super(3, i, krdVar, context, eVar);
        this.r1 = b51Var;
    }
}
