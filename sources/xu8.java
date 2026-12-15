// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xu8 extends dg9 {
    public final /* synthetic */ mt8 c;

    public xu8(mt8 mt8Var) {
        this.c = mt8Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override // jg9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        ArrayList arrayList = this.c.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        zu8 zu8Var = (zu8) fh9Var.a;
        zu8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        zu8Var.s = true;
        zu8Var.a(!r2.l3, false, false);
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        zu8 zu8Var = new zu8(this.c, viewGroup.getContext());
        zu8Var.setLayoutParams(new rg9(-1, -2));
        return new of9(zu8Var);
    }
}
