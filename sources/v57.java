// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class v57 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ x57 a;

    public v57(x57 x57Var) {
        this.a = x57Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
