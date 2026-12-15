// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wu8 extends cg9 {
    public final /* synthetic */ lt8 c;

    public wu8(lt8 lt8Var) {
        this.c = lt8Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override // ig9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        ArrayList arrayList = this.c.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        yu8 yu8Var = (yu8) eh9Var.a;
        yu8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        yu8Var.s = true;
        yu8Var.a(!r2.l3, false, false);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        yu8 yu8Var = new yu8(this.c, viewGroup.getContext());
        yu8Var.setLayoutParams(new qg9(-1, -2));
        return new nf9(yu8Var);
    }
}
