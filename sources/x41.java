// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x41 extends wk9 {
    public final /* synthetic */ byte q1 = 0;
    public final /* synthetic */ Object r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x41(g13 g13Var, Context context, int i, bqd bqdVar) {
        super(4, i, bqdVar, context, null);
        this.r1 = g13Var;
    }

    @Override // wk9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        p51 p51Var;
        switch (this.q1) {
            case 0:
                a51 a51Var = (a51) this.r1;
                if (motionEvent.getAction() == 0) {
                    p51 p51Var2 = a51Var.n;
                    if (p51Var2 != null) {
                        p51Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (p51Var = a51Var.n) != null) {
                    p51Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // wk9
    public final void g() {
        switch (this.q1) {
            case 1:
                super.g();
                g13 g13Var = (g13) this.r1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = g13Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) g13Var.w.getSystemService("window")).updateViewLayout(g13Var.y, g13Var.x);
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // wk9
    public final void j() {
        switch (this.q1) {
            case 0:
                p51 p51Var = p51.x;
                if (p51Var != null) {
                    p51Var.i(false);
                }
                ((a51) this.r1).d.getReactionsWindow().c.setOnClickListener(new j1(this, (byte) 25));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x41(a51 a51Var, e eVar, Context context, int i, bqd bqdVar) {
        super(3, i, bqdVar, context, eVar);
        this.r1 = a51Var;
    }
}
