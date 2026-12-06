// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xs8 extends be9 {
    public final /* synthetic */ nr8 c;

    public xs8(nr8 nr8Var) {
        this.c = nr8Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override // ie9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        ArrayList arrayList = this.c.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        zs8 zs8Var = (zs8) ef9Var.a;
        zs8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        zs8Var.s = true;
        zs8Var.a(!r2.l3, false, false);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        zs8 zs8Var = new zs8(this.c, viewGroup.getContext());
        zs8Var.setLayoutParams(new qe9(-1, -2));
        return new md9(zs8Var);
    }
}
