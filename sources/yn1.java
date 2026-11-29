// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ yn1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                final byte b3 = 2;
                hm.c3(new Runnable() { // from class: jm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                zv1Var.o9(tLObject);
                                break;
                            case 1:
                                zv1 zv1Var2 = zv1Var;
                                TLObject tLObject2 = tLObject;
                                zv1Var2.G5 = 0;
                                if (tLObject2 == null && zv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var2.Ca, zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = nd6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = nd6.M0(2131751204, null);
                                    alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = zv1Var2.a0;
                                    if (ns1Var != null) {
                                        ns1Var.P1(null, null, false);
                                        zv1Var2.E7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                zv1 zv1Var3 = zv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (d41.a(zv1Var3)) {
                                            d41 b0 = d41.b0(zv1Var3);
                                            if (!zv1Var3.k8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            default:
                                zv1Var.u8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b4 = 1;
                hm.c3(new Runnable() { // from class: jm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                zv1Var.o9(tLObject);
                                break;
                            case 1:
                                zv1 zv1Var2 = zv1Var;
                                TLObject tLObject2 = tLObject;
                                zv1Var2.G5 = 0;
                                if (tLObject2 == null && zv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var2.Ca, zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = nd6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = nd6.M0(2131751204, null);
                                    alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = zv1Var2.a0;
                                    if (ns1Var != null) {
                                        ns1Var.P1(null, null, false);
                                        zv1Var2.E7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                zv1 zv1Var3 = zv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (d41.a(zv1Var3)) {
                                            d41 b0 = d41.b0(zv1Var3);
                                            if (!zv1Var3.k8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            default:
                                zv1Var.u8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (tL_error == null) {
                    zv1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    zv1Var.getClass();
                    break;
                }
            case 3:
                final byte b5 = 3;
                hm.c3(new Runnable() { // from class: jm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                zv1Var.o9(tLObject);
                                break;
                            case 1:
                                zv1 zv1Var2 = zv1Var;
                                TLObject tLObject2 = tLObject;
                                zv1Var2.G5 = 0;
                                if (tLObject2 == null && zv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var2.Ca, zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = nd6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = nd6.M0(2131751204, null);
                                    alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = zv1Var2.a0;
                                    if (ns1Var != null) {
                                        ns1Var.P1(null, null, false);
                                        zv1Var2.E7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                zv1 zv1Var3 = zv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (d41.a(zv1Var3)) {
                                            d41 b0 = d41.b0(zv1Var3);
                                            if (!zv1Var3.k8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            default:
                                zv1Var.u8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                zv1Var.E8(tLObject);
                break;
            default:
                hm.c3(new Runnable() { // from class: jm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                zv1Var.o9(tLObject);
                                break;
                            case 1:
                                zv1 zv1Var2 = zv1Var;
                                TLObject tLObject2 = tLObject;
                                zv1Var2.G5 = 0;
                                if (tLObject2 == null && zv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var2.Ca, zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = nd6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = nd6.M0(2131751204, null);
                                    alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = zv1Var2.a0;
                                    if (ns1Var != null) {
                                        ns1Var.P1(null, null, false);
                                        zv1Var2.E7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                zv1 zv1Var3 = zv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (d41.a(zv1Var3)) {
                                            d41 b0 = d41.b0(zv1Var3);
                                            if (!zv1Var3.k8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            default:
                                zv1Var.u8(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
