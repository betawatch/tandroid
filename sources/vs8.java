// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs8 implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ vs8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                st stVar = privacySettingsActivity.a;
                if (stVar != null && (i = privacySettingsActivity.s) >= 0) {
                    stVar.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.L0();
                break;
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        String M0;
        byte b = this.a;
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
                    qe4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = rf6.M0(2131746327, "PrivacyPaymentsClearAlertTitle");
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.V = M02;
                bfVar2.X = rf6.M0(2131746329, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(rf6.M0(2131752022, "ClearButton"), new vs8(privacySettingsActivity, b2));
                alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                privacySettingsActivity.showDialog(bfVar2);
                privacySettingsActivity.showDialog(bfVar2);
                TextView textView = (TextView) bfVar2.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                    break;
                }
                break;
            case 1:
                privacySettingsActivity.getClass();
                vge vgeVar = new vge();
                boolean[] zArr = privacySettingsActivity.d0;
                vgeVar.credentials = zArr[1];
                vgeVar.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(vgeVar, new mf1((byte) 2));
                if (zArr[0]) {
                    M0 = zArr[1] ? rf6.M0(2131746325, "PrivacyPaymentsPaymentShippingCleared") : rf6.M0(2131746324, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = rf6.M0(2131746326, "PrivacyPaymentsPaymentInfoCleared");
                }
                j41.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                bf o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    zhf userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                uv2 contactsController = privacySettingsActivity.getContactsController();
                us8 us8Var = new us8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                z4e z4eVar = new z4e();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    z4eVar.id.add(contactsController.getMessagesController().s1(((jub) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(z4eVar, new ym(contactsController, us8Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                tl6 tl6Var = new tl6();
                us8 us8Var2 = new us8(privacySettingsActivity, (byte) 2);
                tl6Var.J = (byte) 3;
                tl6Var.a = 12;
                tl6Var.j0 = us8Var2;
                privacySettingsActivity.presentFragment(tl6Var);
                break;
        }
    }
}
