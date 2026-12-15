// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wa6 extends LimitPreviewView {
    public final /* synthetic */ xa6 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa6(xa6 xa6Var, Context context, int i, int i2, int i3, float f, rxb rxbVar) {
        super(context, i, i2, i3, f, rxbVar);
        this.q0 = xa6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
