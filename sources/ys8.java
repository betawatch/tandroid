// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys8 implements nd {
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
    @Override // nd
    public final void n(qd qdVar, int i) {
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
                String M02 = qf6.M0(2131746510, "PrivacyPaymentsClearAlertTitle");
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.S = M02;
                qdVar2.U = qf6.M0(2131746512, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(qf6.M0(2131752056, "ClearButton"), new ys8(privacySettingsActivity, b2));
                alertDialog$Builder.g(qf6.M0(2131752562, "Cancel"), null);
                privacySettingsActivity.showDialog(qdVar2);
                privacySettingsActivity.showDialog(qdVar2);
                TextView textView = (TextView) qdVar2.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new og2(objArr == true ? 1 : 0));
                if (zArr[0]) {
                    M0 = zArr[1] ? qf6.M0(2131746508, "PrivacyPaymentsPaymentShippingCleared") : qf6.M0(2131746507, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = qf6.M0(2131746509, "PrivacyPaymentsPaymentInfoCleared");
                }
                c41.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                qd o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    ygc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                jx2 contactsController = privacySettingsActivity.getContactsController();
                ws8 ws8Var = new ws8(privacySettingsActivity, b2);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new yl(contactsController, ws8Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                tl6 tl6Var = new tl6();
                ws8 ws8Var2 = new ws8(privacySettingsActivity, (byte) 2);
                tl6Var.G = (byte) 3;
                tl6Var.a = 12;
                tl6Var.e0 = ws8Var2;
                privacySettingsActivity.presentFragment(tl6Var);
                break;
        }
    }
}
