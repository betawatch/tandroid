// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class z61 extends la {
    public final /* synthetic */ b71 d;

    public z61(b71 b71Var) {
        this.d = b71Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // sc9
    public final int b() {
        return this.d.c.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((a71) this.d.c.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        b71 b71Var = this.d;
        ArrayList arrayList = b71Var.c;
        if (((a71) arrayList.get(i)).a == 2) {
            vgc vgcVar = (vgc) pd9Var.a;
            s61 s61Var = ((a71) arrayList.get(i)).c;
            TLObject b2 = b71Var.getMessagesController().b2(s61Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? pf6.M0(2131745616, null) : ix2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            vgcVar.setSelfAsSavedMessages(true);
            vgcVar.d(b2, str, u61.f(s61Var.b), i == arrayList.size() - 1 || ((a71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View vgcVar = new vgc(4, 0, null, viewGroup.getContext(), false, false);
                vub.h(xtb.d6, null, vgcVar);
                view2 = vgcVar;
            } else if (i == 3) {
                view = new fia(viewGroup.getContext(), (dn9) null);
            } else if (i == 4) {
                qqb qqbVar = new qqb(viewGroup.getContext());
                qqbVar.k(pf6.M0(2131747629, null), false);
                qqbVar.g(-1, xtb.p7);
                vub.h(xtb.d6, null, qqbVar);
                view = qqbVar;
            }
            return ny6.h(view2, view2, -1, -2);
        }
        qqb qqbVar2 = new qqb(viewGroup.getContext());
        qqbVar2.o(R.drawable.msg_contact_add, pf6.M0(2131747637, null), true);
        qqbVar2.g(xtb.v6, xtb.u6);
        vub.h(xtb.d6, null, qqbVar2);
        view = qqbVar2;
        view2 = view;
        return ny6.h(view2, view2, -1, -2);
    }
}
