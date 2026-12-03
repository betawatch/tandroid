// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class z2c extends lc9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public y2c e;
    public int f;
    public final /* synthetic */ a3c h;

    public z2c(a3c a3cVar) {
        this.h = a3cVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        return this.c.size();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        wg5 wg5Var = (wg5) pd9Var.a;
        wg5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        wg5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new wb9(new wg5(viewGroup.getContext(), 1, 0, false));
    }
}
