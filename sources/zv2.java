// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zv2 extends d6 {
    public final /* synthetic */ dw2 a;

    public zv2(dw2 dw2Var) {
        this.a = dw2Var;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        dw2 dw2Var = this.a;
        if (i == -1) {
            dw2Var.finishFragment();
            return;
        }
        if (i != 1 || dw2Var.b.getText().length() == 0) {
            return;
        }
        TLRPC.User X1 = dw2Var.getMessagesController().X1(Long.valueOf(dw2Var.I));
        TLRPC.UserFull Y1 = dw2Var.getMessagesController().Y1(dw2Var.I);
        X1.first_name = dw2Var.b.getText().toString();
        X1.last_name = dw2Var.c.getText().toString();
        X1.contact = true;
        TLRPC.TL_textWithEntities textWithEntities = dw2Var.d.getTextWithEntities();
        dw2Var.getMessagesController().j4(X1, false, false);
        nx2 contactsController = dw2Var.getContactsController();
        boolean z = dw2Var.L && dw2Var.Y;
        contactsController.getClass();
        TLRPC.TL_contacts_addContact tL_contacts_addContact = new TLRPC.TL_contacts_addContact();
        tL_contacts_addContact.id = contactsController.getMessagesController().q1(X1);
        tL_contacts_addContact.first_name = X1.first_name;
        tL_contacts_addContact.last_name = X1.last_name;
        String str = X1.phone;
        tL_contacts_addContact.phone = str;
        tL_contacts_addContact.add_phone_privacy_exception = z;
        if (str == null) {
            tL_contacts_addContact.phone = "";
        } else if (str.length() > 0 && !tL_contacts_addContact.phone.startsWith("+")) {
            tL_contacts_addContact.phone = "+" + tL_contacts_addContact.phone;
        }
        if (textWithEntities != null) {
            tL_contacts_addContact.flags |= 2;
            tL_contacts_addContact.note = textWithEntities;
        }
        contactsController.getConnectionsManager().sendRequest(tL_contacts_addContact, new dm(contactsController, X1, (byte) 27), 6);
        i2 = ((e) dw2Var).currentAccount;
        qh7.s1(i2).Z3.edit().putInt("dialog_bar_vis3" + dw2Var.I, 3).commit();
        dw2Var.getNotificationCenter().k(2, 1);
        dw2Var.getNotificationCenter().k(yt7.S0, Long.valueOf(dw2Var.I));
        if (Y1 != null) {
            if (textWithEntities == null || textWithEntities.text.length() <= 0) {
                Y1.flags2 &= -4194305;
                Y1.note = null;
            } else {
                Y1.flags2 |= TLObject.FLAG_22;
                Y1.note = textWithEntities;
            }
            i3 = ((e) dw2Var).currentAccount;
            gk7.a0(i3).m2(Y1, true);
            dw2Var.getNotificationCenter().k(yt7.G0, Long.valueOf(Y1.id), Y1);
        }
        dw2Var.finishFragment();
        cw2 cw2Var = dw2Var.P;
        if (cw2Var != null) {
            cw2Var.a();
        }
    }
}
