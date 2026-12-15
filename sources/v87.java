// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class v87 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ x87 a;

    public v87(x87 x87Var) {
        this.a = x87Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
