// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y04 extends r04 {
    public Drawable i2;
    public final /* synthetic */ int j2;
    public final /* synthetic */ e14 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(e14 e14Var, Context context, z6c z6cVar, int i) {
        super(context, z6cVar);
        this.k2 = e14Var;
        this.j2 = i;
        this.i2 = null;
    }

    @Override // r04
    public final void H(int i, int i2) {
        this.k2.t(i, i2);
    }

    @Override // v04
    public final int e() {
        return this.k2.i();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final int getActionModeStyle() {
        int i = this.j2;
        if (i == 2 || i == 3) {
            return 2;
        }
        return super.getActionModeStyle();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        e14 e14Var = this.k2;
        if (e14Var.a()) {
            wx1.L6(menu, null, e14Var.O == 3, true, true, true);
        } else {
            e14Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        e14 e14Var = this.k2;
        d14 d14Var = e14Var.T;
        if (d14Var != null) {
            e14Var.w = z && ((y42) ((wvd) d14Var).b).J;
            if (z) {
                return;
            }
            e14Var.e();
        }
    }

    @Override // v04, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        e14 e14Var = this.k2;
        pr9 pr9Var = e14Var.c;
        if (pr9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (e14Var.a() && z2) {
                wqf.b();
                z = true;
            }
            if (e14Var.n != z) {
                e14Var.n = z;
                if (z) {
                    this.i2 = pr9Var.d;
                    pr9Var.a(R.drawable.msg_edit, true);
                } else {
                    pr9Var.b(this.i2, true);
                    this.i2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        z04 z04Var;
        e14 e14Var = this.k2;
        if (e14Var.e && motionEvent.getAction() == 0) {
            e14Var.x();
            if (!e14Var.y || (z04Var = e14Var.d) == null) {
                e14Var.B(cn.D ? 0 : 2);
            } else {
                z04Var.r(false);
                e14Var.y = false;
                e14Var.m(true);
                cn.I3(this);
            }
            e14Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!cn.I3(this)) {
                clearFocus();
                requestFocus();
            }
            if (!isFocused) {
                setSelection(getText().length());
            }
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            rk4.g(e, true);
            return false;
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (this.k2.w(i2)) {
            super.scrollTo(i, i2);
        }
    }
}
