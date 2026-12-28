// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xv2 extends c6 {
    public final /* synthetic */ bw2 a;

    public xv2(bw2 bw2Var) {
        this.a = bw2Var;
    }

    @Override // c6
    public final void b(int i) {
        int i2;
        int i3;
        bw2 bw2Var = this.a;
        if (i == -1) {
            bw2Var.finishFragment();
            return;
        }
        if (i != 1 || bw2Var.b.getText().length() == 0) {
            return;
        }
        qzc b2 = bw2Var.getMessagesController().b2(Long.valueOf(bw2Var.L));
        rzc c2 = bw2Var.getMessagesController().c2(bw2Var.L);
        b2.first_name = bw2Var.b.getText().toString();
        b2.last_name = bw2Var.c.getText().toString();
        b2.contact = true;
        TLRPC.TL_textWithEntities textWithEntities = bw2Var.d.getTextWithEntities();
        bw2Var.getMessagesController().p4(b2, false, false);
        hx2 contactsController = bw2Var.getContactsController();
        boolean z = bw2Var.O && bw2Var.b0;
        contactsController.getClass();
        zsd zsdVar = new zsd();
        zsdVar.id = contactsController.getMessagesController().u1(b2);
        zsdVar.first_name = b2.first_name;
        zsdVar.last_name = b2.last_name;
        String str = b2.phone;
        zsdVar.phone = str;
        zsdVar.add_phone_privacy_exception = z;
        if (str == null) {
            zsdVar.phone = "";
        } else if (str.length() > 0 && !zsdVar.phone.startsWith("+")) {
            zsdVar.phone = "+" + zsdVar.phone;
        }
        if (textWithEntities != null) {
            zsdVar.note = textWithEntities;
        }
        contactsController.getConnectionsManager().sendRequest(zsdVar, new wm(contactsController, b2, (byte) 27), 6);
        i2 = ((e) bw2Var).currentAccount;
        gj7.w1(i2).c4.edit().putInt("dialog_bar_vis3" + bw2Var.L, 3).commit();
        bw2Var.getNotificationCenter().k(2, 1);
        bw2Var.getNotificationCenter().k(yv7.S0, Long.valueOf(bw2Var.L));
        if (c2 != null) {
            if (textWithEntities == null || textWithEntities.text.length() <= 0) {
                c2.flags2 &= -4194305;
                c2.note = null;
            } else {
                c2.flags2 |= TLObject.FLAG_22;
                c2.note = textWithEntities;
            }
            i3 = ((e) bw2Var).currentAccount;
            xl7.b0(i3).q2(c2, true);
            bw2Var.getNotificationCenter().k(yv7.G0, Long.valueOf(c2.id), c2);
        }
        bw2Var.finishFragment();
        aw2 aw2Var = bw2Var.S;
        if (aw2Var != null) {
            aw2Var.b();
        }
    }
}
