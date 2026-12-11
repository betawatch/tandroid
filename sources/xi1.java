// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xi1 extends qb8 {
    public final /* synthetic */ yi1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi1(yi1 yi1Var, Context context, int i, long j, ewb ewbVar) {
        super(i, j, ewbVar, context);
        this.H = yi1Var;
    }

    @Override // qb8
    public final void b(int i, boolean z) {
        super.b(i, z);
        yi1 yi1Var = this.H;
        TextView textView = yi1Var.d;
        if (textView != null) {
            textView.setTextColor(yi1Var.b.h.getTextColor());
        }
    }
}
