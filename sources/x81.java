// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x81 extends oa {
    public final /* synthetic */ z81 d;

    public x81(z81 z81Var) {
        this.d = z81Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // un9
    public final int b() {
        return this.d.c.size();
    }

    @Override // un9
    public final int d(int i) {
        return ((y81) this.d.c.get(i)).a;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        z81 z81Var = this.d;
        ArrayList arrayList = z81Var.c;
        if (((y81) arrayList.get(i)).a == 2) {
            xde xdeVar = (xde) qo9Var.a;
            q81 q81Var = ((y81) arrayList.get(i)).c;
            TLObject f2 = z81Var.getMessagesController().f2(q81Var.a);
            String str = null;
            if (f2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) f2;
                str = user.self ? oo6.M0(2131745463, null) : a03.m(0, user.first_name, user.last_name);
            } else if (f2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) f2).title;
            }
            xdeVar.setSelfAsSavedMessages(true);
            xdeVar.d(f2, str, s81.f(q81Var.b), i == arrayList.size() - 1 || ((y81) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View xdeVar = new xde(4, 0, null, viewGroup.getContext(), false, false);
                hrd.h(fqd.X5, null, xdeVar);
                view2 = xdeVar;
            } else if (i == 3) {
                view = new iua(viewGroup.getContext(), (dd9) null);
            } else if (i == 4) {
                ymd ymdVar = new ymd(viewGroup.getContext());
                ymdVar.k(oo6.M0(2131747480, null), false);
                ymdVar.g(-1, fqd.j7);
                hrd.h(fqd.X5, null, ymdVar);
                view = ymdVar;
            }
            return cz6.h(view2, view2, -1, -2);
        }
        ymd ymdVar2 = new ymd(viewGroup.getContext());
        ymdVar2.o(R.drawable.msg_contact_add, oo6.M0(2131747488, null), true);
        ymdVar2.g(fqd.p6, fqd.o6);
        hrd.h(fqd.X5, null, ymdVar2);
        view = ymdVar2;
        view2 = view;
        return cz6.h(view2, view2, -1, -2);
    }
}
