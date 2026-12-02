// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys8 implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ ys8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                zs8 zs8Var = privacySettingsActivity.a;
                if (zs8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    zs8Var.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.D0();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // md
    public final void n(pd pdVar, int i) {
        String M0;
        byte b = this.a;
        Object[] objArr = 0;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                privacySettingsActivity.getClass();
                try {
                    Dialog dialog = privacySettingsActivity.visibleDialog;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = pf6.M0(2131746510, "PrivacyPaymentsClearAlertTitle");
                pd pdVar2 = alertDialog$Builder.a;
                pdVar2.S = M02;
                pdVar2.U = pf6.M0(2131746512, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(pf6.M0(2131752056, "ClearButton"), new ys8(privacySettingsActivity, b2));
                alertDialog$Builder.g(pf6.M0(2131752562, "Cancel"), null);
                privacySettingsActivity.showDialog(pdVar2);
                privacySettingsActivity.showDialog(pdVar2);
                TextView textView = (TextView) pdVar2.c(-1);
                if (textView != null) {
                    vub.X(textView, xtb.q7, null);
                    break;
                }
                break;
            case 1:
                privacySettingsActivity.getClass();
                TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
                boolean[] zArr = privacySettingsActivity.a0;
                tL_payments_clearSavedInfo.credentials = zArr[1];
                tL_payments_clearSavedInfo.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new ng2(objArr == true ? 1 : 0));
                if (zArr[0]) {
                    M0 = zArr[1] ? pf6.M0(2131746508, "PrivacyPaymentsPaymentShippingCleared") : pf6.M0(2131746507, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = pf6.M0(2131746509, "PrivacyPaymentsPaymentInfoCleared");
                }
                b41.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                pd o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    ygc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                ix2 contactsController = privacySettingsActivity.getContactsController();
                ws8 ws8Var = new ws8(privacySettingsActivity, b2);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new xl(contactsController, ws8Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                sl6 sl6Var = new sl6();
                ws8 ws8Var2 = new ws8(privacySettingsActivity, (byte) 2);
                sl6Var.G = (byte) 3;
                sl6Var.a = 12;
                sl6Var.e0 = ws8Var2;
                privacySettingsActivity.presentFragment(sl6Var);
                break;
        }
    }
}
