// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xw9 extends ne3 {
    @Override // ne3
    public final void a(Context context, int i, u40 u40Var, Handler handler, o84 o84Var, ArrayList arrayList) {
        arrayList.add(new ww9(context, this.b, handler, o84Var, u40Var));
    }

    @Override // ne3
    public final void c(Context context, int i, Handler handler, o84 o84Var, ArrayList arrayList) {
        xq6 xq6Var = new xq6(context);
        xq6Var.c = this.b;
        xq6Var.d = (short) 5000;
        xq6Var.e = handler;
        xq6Var.f = o84Var;
        xq6Var.g = (byte) 50;
        arrayList.add(new yw9(xq6Var));
    }
}
