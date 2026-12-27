// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y81 extends oa {
    public final /* synthetic */ a91 d;

    public y81(a91 a91Var) {
        this.d = a91Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // to9
    public final int b() {
        return this.d.c.size();
    }

    @Override // to9
    public final int d(int i) {
        return ((z81) this.d.c.get(i)).a;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        a91 a91Var = this.d;
        ArrayList arrayList = a91Var.c;
        if (((z81) arrayList.get(i)).a == 2) {
            jfe jfeVar = (jfe) pp9Var.a;
            r81 r81Var = ((z81) arrayList.get(i)).c;
            TLObject f2 = a91Var.getMessagesController().f2(r81Var.a);
            String str = null;
            if (f2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) f2;
                str = user.self ? qo6.M0(2131745463, null) : b03.m(0, user.first_name, user.last_name);
            } else if (f2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) f2).title;
            }
            jfeVar.setSelfAsSavedMessages(true);
            jfeVar.d(f2, str, t81.f(r81Var.b), i == arrayList.size() - 1 || ((z81) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View jfeVar = new jfe(4, 0, null, viewGroup.getContext(), false, false);
                qsd.h(ord.X5, null, jfeVar);
                view2 = jfeVar;
            } else if (i == 3) {
                view = new iva(viewGroup.getContext(), (de9) null);
            } else if (i == 4) {
                hod hodVar = new hod(viewGroup.getContext());
                hodVar.k(qo6.M0(2131747480, null), false);
                hodVar.g(-1, ord.j7);
                qsd.h(ord.X5, null, hodVar);
                view = hodVar;
            }
            return qz6.h(view2, view2, -1, -2);
        }
        hod hodVar2 = new hod(viewGroup.getContext());
        hodVar2.o(R.drawable.msg_contact_add, qo6.M0(2131747488, null), true);
        hodVar2.g(ord.p6, ord.o6);
        qsd.h(ord.X5, null, hodVar2);
        view = hodVar2;
        view2 = view;
        return qz6.h(view2, view2, -1, -2);
    }
}
