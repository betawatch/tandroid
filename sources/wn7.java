// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co7 b;

    public /* synthetic */ wn7(co7 co7Var, byte b) {
        this.a = b;
        this.b = co7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        co7 co7Var = this.b;
        switch (b) {
            case 0:
                bo7 bo7Var = co7Var.h2;
                HashSet hashSet = co7Var.U1;
                if (hashSet.size() != 0 && bo7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : co7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    bo7Var.a(arrayList);
                    co7Var.dismiss();
                    break;
                }
                break;
            default:
                co7Var.U1.clear();
                co7Var.P1.d.b(true);
                co7Var.W0(true, false);
                break;
        }
    }
}
