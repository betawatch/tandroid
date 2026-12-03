// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z61 extends la {
    public final /* synthetic */ b71 d;

    public z61(b71 b71Var) {
        this.d = b71Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // rc9
    public final int b() {
        return this.d.c.size();
    }

    @Override // rc9
    public final int d(int i) {
        return ((a71) this.d.c.get(i)).a;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        b71 b71Var = this.d;
        ArrayList arrayList = b71Var.c;
        if (((a71) arrayList.get(i)).a == 2) {
            ugc ugcVar = (ugc) od9Var.a;
            s61 s61Var = ((a71) arrayList.get(i)).c;
            TLObject b2 = b71Var.getMessagesController().b2(s61Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? of6.M0(2131745616, null) : ix2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            ugcVar.setSelfAsSavedMessages(true);
            ugcVar.d(b2, str, u61.f(s61Var.b), i == arrayList.size() - 1 || ((a71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View ugcVar = new ugc(4, 0, null, viewGroup.getContext(), false, false);
                uub.h(wtb.d6, null, ugcVar);
                view2 = ugcVar;
            } else if (i == 3) {
                view = new eia(viewGroup.getContext(), (cn9) null);
            } else if (i == 4) {
                pqb pqbVar = new pqb(viewGroup.getContext());
                pqbVar.k(of6.M0(2131747629, null), false);
                pqbVar.g(-1, wtb.p7);
                uub.h(wtb.d6, null, pqbVar);
                view = pqbVar;
            }
            return my6.h(view2, view2, -1, -2);
        }
        pqb pqbVar2 = new pqb(viewGroup.getContext());
        pqbVar2.o(R.drawable.msg_contact_add, of6.M0(2131747637, null), true);
        pqbVar2.g(wtb.v6, wtb.u6);
        uub.h(wtb.d6, null, pqbVar2);
        view = pqbVar2;
        view2 = view;
        return my6.h(view2, view2, -1, -2);
    }
}
