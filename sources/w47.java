// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w47 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ y47 a;

    public w47(y47 y47Var) {
        this.a = y47Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
