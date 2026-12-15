// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class w87 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ y87 a;

    public w87(y87 y87Var) {
        this.a = y87Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
