// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y2c extends kc9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public x2c e;
    public int f;
    public final /* synthetic */ z2c h;

    public y2c(z2c z2cVar) {
        this.h = z2cVar;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override // rc9
    public final int b() {
        return this.c.size();
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        ug5 ug5Var = (ug5) od9Var.a;
        ug5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        ug5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        return new vb9(new ug5(viewGroup.getContext(), 1, 0, false));
    }
}
