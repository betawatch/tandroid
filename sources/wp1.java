// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;

    public /* synthetic */ wp1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: oq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                wx1 wx1Var2 = wx1Var;
                                TLObject tLObject2 = tLObject;
                                wx1Var2.K5 = 0;
                                if (tLObject2 == null && wx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var2.Ma, wx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = uo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = uo6.M0(2131751194, null);
                                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                    wx1Var2.showDialog(alertDialog$Builder.a);
                                    ju1 ju1Var = wx1Var2.e0;
                                    if (ju1Var != null) {
                                        ju1Var.T1(null, null, false);
                                        wx1Var2.J7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                wx1 wx1Var3 = wx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b61.a(wx1Var3)) {
                                            b61 b0 = b61.b0(wx1Var3);
                                            if (!wx1Var3.r8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                wx1Var.B8(tLObject);
                                break;
                            default:
                                wx1Var.v9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                cn.g3(new Runnable() { // from class: oq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                wx1 wx1Var2 = wx1Var;
                                TLObject tLObject2 = tLObject;
                                wx1Var2.K5 = 0;
                                if (tLObject2 == null && wx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var2.Ma, wx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = uo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = uo6.M0(2131751194, null);
                                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                    wx1Var2.showDialog(alertDialog$Builder.a);
                                    ju1 ju1Var = wx1Var2.e0;
                                    if (ju1Var != null) {
                                        ju1Var.T1(null, null, false);
                                        wx1Var2.J7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                wx1 wx1Var3 = wx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b61.a(wx1Var3)) {
                                            b61 b0 = b61.b0(wx1Var3);
                                            if (!wx1Var3.r8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                wx1Var.B8(tLObject);
                                break;
                            default:
                                wx1Var.v9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (tL_error == null) {
                    wx1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    wx1Var.getClass();
                    break;
                }
            case 3:
                final byte b4 = 2;
                cn.g3(new Runnable() { // from class: oq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                wx1 wx1Var2 = wx1Var;
                                TLObject tLObject2 = tLObject;
                                wx1Var2.K5 = 0;
                                if (tLObject2 == null && wx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var2.Ma, wx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = uo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = uo6.M0(2131751194, null);
                                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                    wx1Var2.showDialog(alertDialog$Builder.a);
                                    ju1 ju1Var = wx1Var2.e0;
                                    if (ju1Var != null) {
                                        ju1Var.T1(null, null, false);
                                        wx1Var2.J7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                wx1 wx1Var3 = wx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b61.a(wx1Var3)) {
                                            b61 b0 = b61.b0(wx1Var3);
                                            if (!wx1Var3.r8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                wx1Var.B8(tLObject);
                                break;
                            default:
                                wx1Var.v9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                wx1Var.L8(tLObject);
                break;
            default:
                final byte b5 = 3;
                cn.g3(new Runnable() { // from class: oq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                wx1 wx1Var2 = wx1Var;
                                TLObject tLObject2 = tLObject;
                                wx1Var2.K5 = 0;
                                if (tLObject2 == null && wx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var2.Ma, wx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = uo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = uo6.M0(2131751194, null);
                                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                    wx1Var2.showDialog(alertDialog$Builder.a);
                                    ju1 ju1Var = wx1Var2.e0;
                                    if (ju1Var != null) {
                                        ju1Var.T1(null, null, false);
                                        wx1Var2.J7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                wx1 wx1Var3 = wx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b61.a(wx1Var3)) {
                                            b61 b0 = b61.b0(wx1Var3);
                                            if (!wx1Var3.r8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                wx1Var.B8(tLObject);
                                break;
                            default:
                                wx1Var.v9(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
