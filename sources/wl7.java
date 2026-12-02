// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm7 b;

    public /* synthetic */ wl7(bm7 bm7Var, byte b) {
        this.a = b;
        this.b = bm7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bm7 bm7Var = this.b;
        switch (b) {
            case 0:
                am7 am7Var = bm7Var.h2;
                HashSet hashSet = bm7Var.U1;
                if (hashSet.size() != 0 && am7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : bm7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    am7Var.a(arrayList);
                    bm7Var.dismiss();
                    break;
                }
                break;
            default:
                bm7Var.U1.clear();
                bm7Var.P1.d.b(true);
                bm7Var.W0(true, false);
                break;
        }
    }
}
