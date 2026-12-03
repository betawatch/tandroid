// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class yw9 extends ne3 {
    @Override // ne3
    public final void a(Context context, int i, u40 u40Var, Handler handler, o84 o84Var, ArrayList arrayList) {
        arrayList.add(new xw9(context, this.b, handler, o84Var, u40Var));
    }

    @Override // ne3
    public final void c(Context context, int i, Handler handler, o84 o84Var, ArrayList arrayList) {
        yq6 yq6Var = new yq6(context);
        yq6Var.c = this.b;
        yq6Var.d = (short) 5000;
        yq6Var.e = handler;
        yq6Var.f = o84Var;
        yq6Var.g = (byte) 50;
        arrayList.add(new zw9(yq6Var));
    }
}
