// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ yn1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                final byte b3 = 1;
                pl.e3(new Runnable() { // from class: fm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                bw1Var.n9(tLObject);
                                break;
                            case 1:
                                bw1 bw1Var2 = bw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (c41.a(bw1Var2)) {
                                            c41 b0 = c41.b0(bw1Var2);
                                            if (!bw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                bw1Var3.G5 = 0;
                                if (tLObject3 == null && bw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var3.Da, bw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = ag6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = ag6.M0(2131751228, null);
                                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                    bw1Var3.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var3.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M1(null, null, false);
                                        bw1Var3.D7(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                bw1Var.t8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b4 = 2;
                pl.e3(new Runnable() { // from class: fm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                bw1Var.n9(tLObject);
                                break;
                            case 1:
                                bw1 bw1Var2 = bw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (c41.a(bw1Var2)) {
                                            c41 b0 = c41.b0(bw1Var2);
                                            if (!bw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                bw1Var3.G5 = 0;
                                if (tLObject3 == null && bw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var3.Da, bw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = ag6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = ag6.M0(2131751228, null);
                                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                    bw1Var3.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var3.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M1(null, null, false);
                                        bw1Var3.D7(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                bw1Var.t8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (tL_error == null) {
                    bw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    bw1Var.getClass();
                    break;
                }
            case 3:
                final byte b5 = 3;
                pl.e3(new Runnable() { // from class: fm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                bw1Var.n9(tLObject);
                                break;
                            case 1:
                                bw1 bw1Var2 = bw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (c41.a(bw1Var2)) {
                                            c41 b0 = c41.b0(bw1Var2);
                                            if (!bw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                bw1Var3.G5 = 0;
                                if (tLObject3 == null && bw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var3.Da, bw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = ag6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = ag6.M0(2131751228, null);
                                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                    bw1Var3.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var3.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M1(null, null, false);
                                        bw1Var3.D7(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                bw1Var.t8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                bw1Var.D8(tLObject);
                break;
            default:
                pl.e3(new Runnable() { // from class: fm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                bw1Var.n9(tLObject);
                                break;
                            case 1:
                                bw1 bw1Var2 = bw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (c41.a(bw1Var2)) {
                                            c41 b0 = c41.b0(bw1Var2);
                                            if (!bw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                bw1Var3.G5 = 0;
                                if (tLObject3 == null && bw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var3.Da, bw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = ag6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = ag6.M0(2131751228, null);
                                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                    bw1Var3.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var3.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M1(null, null, false);
                                        bw1Var3.D7(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                bw1Var.t8(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
