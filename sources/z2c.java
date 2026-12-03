// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        vg5 vg5Var = (vg5) pd9Var.a;
        vg5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        vg5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new wb9(new vg5(viewGroup.getContext(), 1, 0, false));
    }
}
