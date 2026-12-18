// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vc7 extends an9 {
    public final /* synthetic */ cd7 c;

    public vc7(cd7 cd7Var) {
        this.c = cd7Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 0;
    }

    public final void E(List list) {
        cd7 cd7Var = this.c;
        ArrayList arrayList = cd7Var.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = 0;
        while (i < list.size()) {
            long j = ((TLRPC.TL_chatInviteImporter) list.get(i)).user_id;
            int i2 = i + 1;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((TLRPC.TL_chatInviteImporter) list.get(i2)).user_id == j) {
                    list.remove(i);
                    i--;
                    break;
                }
                i2++;
            }
            i++;
        }
        arrayList.clear();
        arrayList.addAll(list);
        if (isEmpty) {
            p(!cd7Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // gn9
    public final int b() {
        cd7 cd7Var = this.c;
        return ((cd7Var.c.isEmpty() || !cd7Var.x) ? 0 : 1) + cd7Var.c.size() + (!cd7Var.B ? 1 : 0);
    }

    @Override // gn9
    public final int d(int i) {
        cd7 cd7Var = this.c;
        if (i != 0 || cd7Var.B) {
            return (i == b() + (-1) && !cd7Var.c.isEmpty() && cd7Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        cd7 cd7Var = this.c;
        ArrayList arrayList = cd7Var.c;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        qc7 qc7Var = (qc7) view;
        int i3 = i - (!cd7Var.B ? 1 : 0);
        LongSparseArray longSparseArray = cd7Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || cd7Var.x;
        t3b t3bVar = qc7Var.d;
        qc7Var.e = tL_chatInviteImporter;
        qc7Var.f = z;
        qc7Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        ld0 ld0Var = qc7Var.a;
        ld0Var.q(user);
        qc7Var.b.g(user, ld0Var);
        qc7Var.c.l(muc.r(user), false);
        String s = on6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            t3bVar.l(on6.M0(2131748754, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            t3bVar.l(on6.a0("RequestedToJoinAt", null, 2131745764, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            t3bVar.l(on6.a0("AddedBy", null, 2131754354, muc.k(user2, true), s), false);
        } else {
            t3bVar.l("", false);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        cd7 cd7Var = this.c;
        boolean z = cd7Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                q92 q92Var = new q92(viewGroup.getContext(), (byte) 12);
                q92Var.setTag(-33024);
                view = q92Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new qc7(viewGroup.getContext(), cd7Var, z);
            } else {
                e eVar = cd7Var.g;
                gp2 gp2Var = new gp2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (cd7Var.B) {
                    m7c.h(j6c.X5, eVar.getResourceProvider(), gp2Var);
                }
                gp2Var.e(j6c.X5, j6c.U6, -1);
                gp2Var.setViewType(15);
                gp2Var.setMemberRequestButton(z);
                gp2Var.setIsSingleCell(true);
                gp2Var.setItemsCount(1);
                gp2Var.setTag(-33024);
                view = gp2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new lm9(view);
    }
}
