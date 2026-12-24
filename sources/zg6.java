// default package

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh6 b;

    public /* synthetic */ zg6(rh6 rh6Var, byte b) {
        this.a = b;
        this.b = rh6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rh6 rh6Var = this.b;
        switch (b) {
            case 0:
                cn.g(rh6Var.X0());
                rh6Var.dismiss();
                break;
            case 1:
                fh6 fh6Var = rh6Var.y2;
                if (!fh6Var.w) {
                    fh6Var.y.performClick();
                    break;
                } else {
                    fh6Var.r.performClick();
                    break;
                }
            case 2:
                fh6 fh6Var2 = rh6Var.y2;
                if (!fh6Var2.w) {
                    fh6Var2.y.performClick();
                    break;
                } else {
                    fh6Var2.r.performClick();
                    break;
                }
            default:
                rh6 rh6Var2 = this.b;
                int i = rh6Var2.b2;
                HashSet hashSet = rh6Var2.s2;
                byte b2 = 1;
                if (!rh6Var2.d2) {
                    if (i == 19 || i == 32 || rh6Var2.f1()) {
                        ak1 ak1Var = rh6Var2.W1;
                        if (!ak1Var.a) {
                            if (!ak1Var.d || !nq0.k() || rh6Var2.W1.m) {
                                rh6Var2.dismiss();
                                break;
                            } else {
                                xp0.i(rh6Var2.U1, rh6Var2);
                                break;
                            }
                        } else {
                            rh6Var2.y2.y.callOnClick();
                            ak1 ak1Var2 = rh6Var2.W1;
                            if (ak1Var2.d && ak1Var2.l) {
                                cn.h3(new bh6(rh6Var2, b2), ak1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = rh6Var2.E2;
                    if (eVar != null) {
                        wi0 wi0Var = new wi0();
                        wi0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), wi0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                TLRPC.User a2 = pq7.v1(rh6Var2.a).a2(Long.valueOf(hwc.h(rh6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rh6Var2.K0, rh6Var2.getContext());
                                String G = xo6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = G;
                                if (arrayList.size() == 1) {
                                    efVar.X = cn.W2(xo6.a0("ChannelLeaveAlertWithName", null, 2131752320, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    efVar.X = cn.W2(xo6.a0("ChatsLeaveAlert", null, 2131752099, new Object[0]));
                                }
                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(xo6.M0(2131742806, null), new ez2(rh6Var2, arrayList, a2, false, (byte) 15));
                                efVar.show();
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, rh6Var2.K0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                rh6Var2.c2.add((TLRPC.Chat) it2.next());
                            }
                            rh6Var2.k1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    rh6Var2.l1(null);
                    break;
                } else {
                    rh6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
