// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class v57 extends FrameLayout implements tl2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public v57(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // tl2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // tl2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
