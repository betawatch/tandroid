// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
