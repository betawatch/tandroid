// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ zn1(bw1 bw1Var, byte b) {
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
                final byte b3 = 2;
                ol.d3(new Runnable() { // from class: km1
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
                                bw1Var2.G5 = 0;
                                if (tLObject2 == null && bw1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var2.Da, bw1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = of6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = of6.M0(2131751228, null);
                                    alertDialog$Builder.j(of6.M0(2131747545, null), null);
                                    bw1Var2.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var2.a0;
                                    if (ns1Var != null) {
                                        ns1Var.N1(null, null, false);
                                        bw1Var2.D7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b41.a(bw1Var3)) {
                                            b41 b0 = b41.b0(bw1Var3);
                                            if (!bw1Var3.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                        return;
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
                final byte b4 = 1;
                ol.d3(new Runnable() { // from class: km1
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
                                bw1Var2.G5 = 0;
                                if (tLObject2 == null && bw1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var2.Da, bw1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = of6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = of6.M0(2131751228, null);
                                    alertDialog$Builder.j(of6.M0(2131747545, null), null);
                                    bw1Var2.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var2.a0;
                                    if (ns1Var != null) {
                                        ns1Var.N1(null, null, false);
                                        bw1Var2.D7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b41.a(bw1Var3)) {
                                            b41 b0 = b41.b0(bw1Var3);
                                            if (!bw1Var3.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                        return;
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
                    bw1Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    bw1Var.getClass();
                    break;
                }
            case 3:
                final byte b5 = 3;
                ol.d3(new Runnable() { // from class: km1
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
                                bw1Var2.G5 = 0;
                                if (tLObject2 == null && bw1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var2.Da, bw1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = of6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = of6.M0(2131751228, null);
                                    alertDialog$Builder.j(of6.M0(2131747545, null), null);
                                    bw1Var2.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var2.a0;
                                    if (ns1Var != null) {
                                        ns1Var.N1(null, null, false);
                                        bw1Var2.D7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b41.a(bw1Var3)) {
                                            b41 b0 = b41.b0(bw1Var3);
                                            if (!bw1Var3.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                        return;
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
                ol.d3(new Runnable() { // from class: km1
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
                                bw1Var2.G5 = 0;
                                if (tLObject2 == null && bw1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var2.Da, bw1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = of6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = of6.M0(2131751228, null);
                                    alertDialog$Builder.j(of6.M0(2131747545, null), null);
                                    bw1Var2.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var2.a0;
                                    if (ns1Var != null) {
                                        ns1Var.N1(null, null, false);
                                        bw1Var2.D7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b41.a(bw1Var3)) {
                                            b41 b0 = b41.b0(bw1Var3);
                                            if (!bw1Var3.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                        return;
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
