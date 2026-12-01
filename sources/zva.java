// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zva extends oec {
    public final /* synthetic */ ewa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zva(ewa ewaVar, tb9 tb9Var, Context context, int i, bn8 bn8Var, ysb ysbVar) {
        super(tb9Var, context, i, 0, true, bn8Var, ysbVar);
        this.Q = ewaVar;
    }

    @Override // oec, bc9
    public final void t(yc9 yc9Var, int i) {
        super.t(yc9Var, i);
        View view = yc9Var.a;
        if (view instanceof cwa) {
            cwa cwaVar = (cwa) view;
            awa awaVar = cwaVar.w;
            boolean V0 = this.Q.V0(awaVar);
            cwaVar.c.f(V0, false);
            cwaVar.r.a(V0, false);
            cwaVar.setOnClickListener(new e29(this, awaVar, (byte) 17));
        }
    }
}
