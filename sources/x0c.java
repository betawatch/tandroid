// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x0c extends qa9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public w0c e;
    public int f;
    public final /* synthetic */ y0c h;

    public x0c(y0c y0cVar) {
        this.h = y0cVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override // xa9
    public final int b() {
        return this.c.size();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        df5 df5Var = (df5) ub9Var.a;
        df5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        df5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        return new ba9(new df5(viewGroup.getContext(), 1, 0, false));
    }
}
