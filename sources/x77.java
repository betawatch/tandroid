// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class x77 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ z77 a;

    public x77(z77 z77Var) {
        this.a = z77Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
