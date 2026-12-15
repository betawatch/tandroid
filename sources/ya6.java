// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ya6 extends LimitPreviewView {
    public final /* synthetic */ za6 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya6(za6 za6Var, Context context, int i, int i2, int i3, float f, yxb yxbVar) {
        super(context, i, i2, i3, f, yxbVar);
        this.q0 = za6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
