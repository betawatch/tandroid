// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;

    public /* synthetic */ yp1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: qq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                yx1 yx1Var2 = yx1Var;
                                TLObject tLObject2 = tLObject;
                                yx1Var2.K5 = 0;
                                if (tLObject2 == null && yx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx1Var2.Ma, yx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = xo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = xo6.M0(2131751194, null);
                                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                    yx1Var2.showDialog(alertDialog$Builder.a);
                                    lu1 lu1Var = yx1Var2.e0;
                                    if (lu1Var != null) {
                                        lu1Var.T1(null, null, false);
                                        yx1Var2.J7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                yx1 yx1Var3 = yx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (d61.a(yx1Var3)) {
                                            d61 b0 = d61.b0(yx1Var3);
                                            if (!yx1Var3.q8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                yx1Var.A8(tLObject);
                                break;
                            default:
                                yx1Var.u9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                cn.g3(new Runnable() { // from class: qq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                yx1 yx1Var2 = yx1Var;
                                TLObject tLObject2 = tLObject;
                                yx1Var2.K5 = 0;
                                if (tLObject2 == null && yx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx1Var2.Ma, yx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = xo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = xo6.M0(2131751194, null);
                                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                    yx1Var2.showDialog(alertDialog$Builder.a);
                                    lu1 lu1Var = yx1Var2.e0;
                                    if (lu1Var != null) {
                                        lu1Var.T1(null, null, false);
                                        yx1Var2.J7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                yx1 yx1Var3 = yx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (d61.a(yx1Var3)) {
                                            d61 b0 = d61.b0(yx1Var3);
                                            if (!yx1Var3.q8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                yx1Var.A8(tLObject);
                                break;
                            default:
                                yx1Var.u9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (tL_error == null) {
                    yx1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    yx1Var.getClass();
                    break;
                }
            case 3:
                final byte b4 = 2;
                cn.g3(new Runnable() { // from class: qq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                yx1 yx1Var2 = yx1Var;
                                TLObject tLObject2 = tLObject;
                                yx1Var2.K5 = 0;
                                if (tLObject2 == null && yx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx1Var2.Ma, yx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = xo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = xo6.M0(2131751194, null);
                                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                    yx1Var2.showDialog(alertDialog$Builder.a);
                                    lu1 lu1Var = yx1Var2.e0;
                                    if (lu1Var != null) {
                                        lu1Var.T1(null, null, false);
                                        yx1Var2.J7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                yx1 yx1Var3 = yx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (d61.a(yx1Var3)) {
                                            d61 b0 = d61.b0(yx1Var3);
                                            if (!yx1Var3.q8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                yx1Var.A8(tLObject);
                                break;
                            default:
                                yx1Var.u9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                yx1Var.K8(tLObject);
                break;
            default:
                final byte b5 = 3;
                cn.g3(new Runnable() { // from class: qq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                yx1 yx1Var2 = yx1Var;
                                TLObject tLObject2 = tLObject;
                                yx1Var2.K5 = 0;
                                if (tLObject2 == null && yx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx1Var2.Ma, yx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = xo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = xo6.M0(2131751194, null);
                                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                    yx1Var2.showDialog(alertDialog$Builder.a);
                                    lu1 lu1Var = yx1Var2.e0;
                                    if (lu1Var != null) {
                                        lu1Var.T1(null, null, false);
                                        yx1Var2.J7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                yx1 yx1Var3 = yx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (d61.a(yx1Var3)) {
                                            d61 b0 = d61.b0(yx1Var3);
                                            if (!yx1Var3.q8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                yx1Var.A8(tLObject);
                                break;
                            default:
                                yx1Var.u9(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
