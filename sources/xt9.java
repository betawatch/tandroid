// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xt9 extends xc3 {
    @Override // xc3
    public final void a(Context context, int i, x30 x30Var, Handler handler, w64 w64Var, ArrayList arrayList) {
        arrayList.add(new wt9(context, this.b, handler, w64Var, x30Var));
    }

    @Override // xc3
    public final void c(Context context, int i, Handler handler, w64 w64Var, ArrayList arrayList) {
        eo6 eo6Var = new eo6(context);
        eo6Var.c = this.b;
        eo6Var.d = (short) 5000;
        eo6Var.e = handler;
        eo6Var.f = w64Var;
        eo6Var.g = (byte) 50;
        arrayList.add(new yt9(eo6Var));
    }
}
