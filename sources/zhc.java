// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zhc extends to9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public yhc e;
    public int f;
    public final /* synthetic */ aic h;

    public zhc(aic aicVar) {
        this.h = aicVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override // zo9
    public final int b() {
        return this.c.size();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        mp5 mp5Var = (mp5) vp9Var.a;
        mp5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        mp5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new eo9(new mp5(viewGroup.getContext(), 1, 0, false));
    }
}
