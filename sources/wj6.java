// default package

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yj6 b;

    public /* synthetic */ wj6(yj6 yj6Var, byte b) {
        this.a = b;
        this.b = yj6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final yj6 yj6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pl.e3(new Runnable() { // from class: xj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        yj6 yj6Var2 = yj6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    yj6Var2.n = (TL_account.Password) tLObject2;
                                    yj6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                dm6 dm6Var = yj6Var2.E;
                                dm6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        dm6Var.z1(ag6.M0(2131745742, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        dm6Var.z1(ag6.M0(2131742359, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ag6.G(intValue, "Seconds", new Object[0]) : ag6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (dm6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dm6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            cub cubVar = new cub();
                                            cubVar.a |= 256;
                                            cubVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            cubVar.c = i2;
                                            valueOf.setSpan(new dub(cubVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = pl.n0(ag6.M0(2131745751, null), valueOf);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.U = n0;
                                        qdVar.S = ag6.M0(2131745749, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ag6.M0(2131751728, null), new y54(yj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = dm6Var.showDialog(qdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                dm6 dm6Var2 = yj6Var2.E;
                                yj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) dm6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new wj6(yj6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    dm6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            dm6Var2.z1(ag6.M0(2131745742, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? ag6.G(intValue2, "Seconds", new Object[0]) : ag6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (dm6Var2.getParentActivity() != null) {
                                        yj6Var2.a.setText("");
                                        dm6.E1(yj6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    dm6Var2.K1(false, true);
                                    yj6Var2.postDelayed(new e86(yj6Var2, tLObject2, (byte) 15), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                pl.e3(new Runnable() { // from class: xj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        yj6 yj6Var2 = yj6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    yj6Var2.n = (TL_account.Password) tLObject2;
                                    yj6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                dm6 dm6Var = yj6Var2.E;
                                dm6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        dm6Var.z1(ag6.M0(2131745742, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        dm6Var.z1(ag6.M0(2131742359, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ag6.G(intValue, "Seconds", new Object[0]) : ag6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (dm6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dm6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            cub cubVar = new cub();
                                            cubVar.a |= 256;
                                            cubVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            cubVar.c = i2;
                                            valueOf.setSpan(new dub(cubVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = pl.n0(ag6.M0(2131745751, null), valueOf);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.U = n0;
                                        qdVar.S = ag6.M0(2131745749, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ag6.M0(2131751728, null), new y54(yj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = dm6Var.showDialog(qdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                dm6 dm6Var2 = yj6Var2.E;
                                yj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) dm6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new wj6(yj6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    dm6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            dm6Var2.z1(ag6.M0(2131745742, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? ag6.G(intValue2, "Seconds", new Object[0]) : ag6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (dm6Var2.getParentActivity() != null) {
                                        yj6Var2.a.setText("");
                                        dm6.E1(yj6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    dm6Var2.K1(false, true);
                                    yj6Var2.postDelayed(new e86(yj6Var2, tLObject2, (byte) 15), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                pl.e3(new Runnable() { // from class: xj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        yj6 yj6Var2 = yj6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    yj6Var2.n = (TL_account.Password) tLObject2;
                                    yj6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                dm6 dm6Var = yj6Var2.E;
                                dm6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        dm6Var.z1(ag6.M0(2131745742, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        dm6Var.z1(ag6.M0(2131742359, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ag6.G(intValue, "Seconds", new Object[0]) : ag6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (dm6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dm6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            cub cubVar = new cub();
                                            cubVar.a |= 256;
                                            cubVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            cubVar.c = i2;
                                            valueOf.setSpan(new dub(cubVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = pl.n0(ag6.M0(2131745751, null), valueOf);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.U = n0;
                                        qdVar.S = ag6.M0(2131745749, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ag6.M0(2131751728, null), new y54(yj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = dm6Var.showDialog(qdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                dm6 dm6Var2 = yj6Var2.E;
                                yj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) dm6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new wj6(yj6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    dm6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            dm6Var2.z1(ag6.M0(2131745742, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? ag6.G(intValue2, "Seconds", new Object[0]) : ag6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (dm6Var2.getParentActivity() != null) {
                                        yj6Var2.a.setText("");
                                        dm6.E1(yj6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    dm6Var2.K1(false, true);
                                    yj6Var2.postDelayed(new e86(yj6Var2, tLObject2, (byte) 15), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
