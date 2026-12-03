// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vv2 extends d6 {
    public final /* synthetic */ zv2 a;

    public vv2(zv2 zv2Var) {
        this.a = zv2Var;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        zv2 zv2Var = this.a;
        if (i == -1) {
            zv2Var.finishFragment();
            return;
        }
        if (i != 1 || zv2Var.b.getText().length() == 0) {
            return;
        }
        TLRPC.User X1 = zv2Var.getMessagesController().X1(Long.valueOf(zv2Var.I));
        TLRPC.UserFull Y1 = zv2Var.getMessagesController().Y1(zv2Var.I);
        X1.first_name = zv2Var.b.getText().toString();
        X1.last_name = zv2Var.c.getText().toString();
        X1.contact = true;
        TLRPC.TL_textWithEntities textWithEntities = zv2Var.d.getTextWithEntities();
        zv2Var.getMessagesController().j4(X1, false, false);
        jx2 contactsController = zv2Var.getContactsController();
        boolean z = zv2Var.L && zv2Var.Y;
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
        contactsController.getConnectionsManager().sendRequest(tL_contacts_addContact, new yl(contactsController, X1, (byte) 27), 6);
        i2 = ((e) zv2Var).currentAccount;
        ah7.s1(i2).Z3.edit().putInt("dialog_bar_vis3" + zv2Var.I, 3).commit();
        zv2Var.getNotificationCenter().k(2, 1);
        zv2Var.getNotificationCenter().k(es7.Q0, Long.valueOf(zv2Var.I));
        if (Y1 != null) {
            if (textWithEntities == null || textWithEntities.text.length() <= 0) {
                Y1.flags2 &= -4194305;
                Y1.note = null;
            } else {
                Y1.flags2 |= TLObject.FLAG_22;
                Y1.note = textWithEntities;
            }
            i3 = ((e) zv2Var).currentAccount;
            pj7.a0(i3).m2(Y1, true);
            zv2Var.getNotificationCenter().k(es7.E0, Long.valueOf(Y1.id), Y1);
        }
        zv2Var.finishFragment();
        yv2 yv2Var = zv2Var.P;
        if (yv2Var != null) {
            yv2Var.a();
        }
    }
}
