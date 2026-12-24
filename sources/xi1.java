// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xi1 extends me8 {
    public final /* synthetic */ yi1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi1(yi1 yi1Var, Context context, int i, long j, k0c k0cVar) {
        super(i, j, k0cVar, context);
        this.H = yi1Var;
    }

    @Override // me8
    public final void b(int i, boolean z) {
        super.b(i, z);
        yi1 yi1Var = this.H;
        TextView textView = yi1Var.d;
        if (textView != null) {
            textView.setTextColor(yi1Var.b.h.getTextColor());
        }
    }
}
