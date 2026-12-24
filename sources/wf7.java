// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wf7 extends FrameLayout implements dq2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public wf7(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // dq2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // dq2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
