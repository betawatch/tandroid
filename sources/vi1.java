// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vi1 extends ua8 {
    public final /* synthetic */ wi1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi1(wi1 wi1Var, Context context, int i, long j, nvb nvbVar) {
        super(i, j, nvbVar, context);
        this.H = wi1Var;
    }

    @Override // ua8
    public final void b(int i, boolean z) {
        super.b(i, z);
        wi1 wi1Var = this.H;
        TextView textView = wi1Var.d;
        if (textView != null) {
            textView.setTextColor(wi1Var.b.h.getTextColor());
        }
    }
}
