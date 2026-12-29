// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class w31 extends ne9 {
    public final /* synthetic */ byte q1 = 1;
    public final /* synthetic */ Object r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w31(oy2 oy2Var, Context context, int i, ule uleVar) {
        super(4, i, uleVar, context, null);
        this.r1 = oy2Var;
    }

    @Override // ne9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o41 o41Var;
        switch (this.q1) {
            case 0:
                z31 z31Var = (z31) this.r1;
                if (motionEvent.getAction() == 0) {
                    o41 o41Var2 = z31Var.n;
                    if (o41Var2 != null) {
                        o41Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (o41Var = z31Var.n) != null) {
                    o41Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ne9
    public final void g() {
        switch (this.q1) {
            case 1:
                super.g();
                oy2 oy2Var = (oy2) this.r1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = oy2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) oy2Var.w.getSystemService("window")).updateViewLayout(oy2Var.y, oy2Var.x);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // ne9
    public final void j() {
        switch (this.q1) {
            case 0:
                o41 o41Var = o41.x;
                if (o41Var != null) {
                    o41Var.i(false);
                }
                ((z31) this.r1).d.getReactionsWindow().c.setOnClickListener(new j1(this, (byte) 25));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w31(z31 z31Var, e eVar, Context context, int i, ule uleVar) {
        super(3, i, uleVar, context, eVar);
        this.r1 = z31Var;
    }
}
