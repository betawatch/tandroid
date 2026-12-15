// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zu8 extends fg9 {
    public final /* synthetic */ ot8 c;

    public zu8(ot8 ot8Var) {
        this.c = ot8Var;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override // lg9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        ArrayList arrayList = this.c.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        bv8 bv8Var = (bv8) hh9Var.a;
        bv8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        bv8Var.s = true;
        bv8Var.a(!r2.l3, false, false);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        bv8 bv8Var = new bv8(this.c, viewGroup.getContext());
        bv8Var.setLayoutParams(new tg9(-1, -2));
        return new qf9(bv8Var);
    }
}
