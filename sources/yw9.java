// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yw9 extends oe3 {
    @Override // oe3
    public final void a(Context context, int i, v40 v40Var, Handler handler, p84 p84Var, ArrayList arrayList) {
        arrayList.add(new xw9(context, this.b, handler, p84Var, v40Var));
    }

    @Override // oe3
    public final void c(Context context, int i, Handler handler, p84 p84Var, ArrayList arrayList) {
        zq6 zq6Var = new zq6(context);
        zq6Var.c = this.b;
        zq6Var.d = (short) 5000;
        zq6Var.e = handler;
        zq6Var.f = p84Var;
        zq6Var.g = (byte) 50;
        arrayList.add(new zw9(zq6Var));
    }
}
