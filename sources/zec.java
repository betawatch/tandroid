// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ efc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ zec(efc efcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = efcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        efc efcVar = this.b;
        switch (b) {
            case 0:
                efcVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        efcVar.L0(ag6.M0(2131743527, null), tL_error.text);
                        break;
                    } else {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        efcVar.L0(ag6.M0(2131743527, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ag6.G(intValue, "Seconds", new Object[0]) : ag6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    efcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(efcVar.getParentActivity());
                    alertDialog$Builder.j(ag6.M0(2131747505, null), new vec(efcVar, (byte) 3));
                    String M0 = ag6.M0(2131747110, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.U = M0;
                    qdVar.S = ag6.M0(2131743527, null);
                    Dialog showDialog = efcVar.showDialog(qdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 1:
                efcVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            efcVar.L0(ag6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue2 = Utilities.z(tL_error.text).intValue();
                            efcVar.L0(ag6.M0(R.string.AppName, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? ag6.G(intValue2, "Seconds", new Object[0]) : ag6.G(intValue2 / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        efcVar.D0();
                        break;
                    }
                } else if (efcVar.getParentActivity() != null) {
                    efcVar.l0(new uec(efcVar, (byte) 5));
                    break;
                }
                break;
            case 2:
                efcVar.w0(tL_error);
                break;
            default:
                efcVar.r0(tL_error);
                break;
        }
    }
}
