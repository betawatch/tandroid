// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ze7 extends FrameLayout implements up2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public ze7(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // up2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // up2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
