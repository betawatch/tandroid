// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zi1 extends zb8 {
    public final /* synthetic */ aj1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi1(aj1 aj1Var, Context context, int i, long j, iwb iwbVar) {
        super(i, j, iwbVar, context);
        this.H = aj1Var;
    }

    @Override // zb8
    public final void b(int i, boolean z) {
        super.b(i, z);
        aj1 aj1Var = this.H;
        TextView textView = aj1Var.d;
        if (textView != null) {
            textView.setTextColor(aj1Var.b.h.getTextColor());
        }
    }
}
