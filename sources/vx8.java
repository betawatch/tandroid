// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx8 implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ vx8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                n82 n82Var = privacySettingsActivity.a;
                if (n82Var != null && (i = privacySettingsActivity.s) >= 0) {
                    n82Var.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.L0();
                break;
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        byte b3 = 1;
        switch (b) {
            case 0:
                privacySettingsActivity.getClass();
                try {
                    Dialog dialog = privacySettingsActivity.visibleDialog;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = fj6.M0(2131746327, "PrivacyPaymentsClearAlertTitle");
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.V = M02;
                zeVar2.X = fj6.M0(2131746329, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(fj6.M0(2131752022, "ClearButton"), new vx8(privacySettingsActivity, b3));
                alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
                privacySettingsActivity.showDialog(zeVar2);
                privacySettingsActivity.showDialog(zeVar2);
                TextView textView = (TextView) zeVar2.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
                    break;
                }
                break;
            case 1:
                privacySettingsActivity.getClass();
                u7e u7eVar = new u7e();
                boolean[] zArr = privacySettingsActivity.d0;
                u7eVar.credentials = zArr[1];
                u7eVar.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(u7eVar, new bg1(b2));
                if (zArr[0]) {
                    M0 = zArr[1] ? fj6.M0(2131746325, "PrivacyPaymentsPaymentShippingCleared") : fj6.M0(2131746324, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = fj6.M0(2131746326, "PrivacyPaymentsPaymentInfoCleared");
                }
                v41.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                ze o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    t9f userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                jx2 contactsController = privacySettingsActivity.getContactsController();
                ux8 ux8Var = new ux8(privacySettingsActivity, b3);
                contactsController.K();
                xvd xvdVar = new xvd();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    xvdVar.id.add(contactsController.getMessagesController().s1(((zzb) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(xvdVar, new wm(contactsController, ux8Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                kp6 kp6Var = new kp6();
                ux8 ux8Var2 = new ux8(privacySettingsActivity, b2);
                kp6Var.J = (byte) 3;
                kp6Var.a = 12;
                kp6Var.j0 = ux8Var2;
                privacySettingsActivity.presentFragment(kp6Var);
                break;
        }
    }
}
