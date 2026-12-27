// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy2 implements fn9, v68, ve {
    public final /* synthetic */ ContactsActivity a;

    public /* synthetic */ wy2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        r26 J0 = an.J0(h8fVar, false);
        int i = J0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.o0 = i;
        wi0.i(contactsActivity.d, J0.b, i, a.getCurrentActionBarHeight(), contactsActivity.l0);
        contactsActivity.l0();
        contactsActivity.k0();
        return h8f.b;
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        un9 adapter = contactsActivity.d.getAdapter();
        yy2 yy2Var = contactsActivity.b;
        if (adapter == yy2Var) {
            int S = yy2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            p51 p51Var = p51.x;
            if (p51Var != null) {
                p51Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.M;
        if (!z && !contactsActivity.N && (view instanceof xde)) {
            contactsActivity.u0((xde) view);
            return true;
        }
        if (z || contactsActivity.N || !(view instanceof qb9)) {
            return false;
        }
        qb9 qb9Var = (qb9) view;
        if (qb9Var.getUser() != null && qb9Var.getUser().contact) {
            contactsActivity.u0(qb9Var);
        }
        return true;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ContactsActivity contactsActivity = this.a;
        dv6 dv6Var = contactsActivity.d0;
        ArrayList arrayList = new ArrayList(dv6Var.m());
        for (int i2 = 0; i2 < dv6Var.m(); i2++) {
            arrayList.add((TLRPC.User) dv6Var.f(dv6Var.j(i2)));
        }
        a03 contactsController = contactsActivity.getContactsController();
        Activity parentActivity = contactsActivity.getParentActivity();
        contactsController.getClass();
        if (!arrayList.isEmpty()) {
            HashMap hashMap = new HashMap();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.User user = (TLRPC.User) arrayList.get(i3);
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) contactsController.j0.get(Long.valueOf(user.id));
                user.contact = false;
                contactsController.i0.remove(tL_contact);
                contactsController.j0.remove(Long.valueOf(user.id));
                hashMap.put(user, tL_contact);
            }
            contactsController.d(false);
            q28 notificationCenter = contactsController.getNotificationCenter();
            int i4 = wp7.A5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(q28.N, new Object[0]);
            h51 h51Var = new h51(parentActivity, contactsActivity.getResourceProvider());
            h51Var.setTimer();
            h51Var.b.setText(oo6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            n51 n51Var = new n51(contactsActivity.getResourceProvider(), parentActivity, true, true);
            n51Var.b = new be2(contactsController, hashMap, (byte) 28);
            n51Var.c = new pz2(contactsController, arrayList, (byte) 2);
            h51Var.setButton(n51Var);
            p51.g(contactsActivity, h51Var, 5000).j();
        }
        contactsActivity.p0();
    }
}
