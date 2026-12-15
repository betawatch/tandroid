// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class za6 extends LimitPreviewView {
    public final /* synthetic */ ab6 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za6(ab6 ab6Var, Context context, int i, int i2, int i3, float f, ayb aybVar) {
        super(context, i, i2, i3, f, aybVar);
        this.q0 = ab6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
