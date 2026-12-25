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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph6 b;

    public /* synthetic */ xg6(ph6 ph6Var, byte b) {
        this.a = b;
        this.b = ph6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ph6 ph6Var = this.b;
        switch (b) {
            case 0:
                cn.g(ph6Var.X0());
                ph6Var.dismiss();
                break;
            case 1:
                dh6 dh6Var = ph6Var.y2;
                if (!dh6Var.w) {
                    dh6Var.y.performClick();
                    break;
                } else {
                    dh6Var.r.performClick();
                    break;
                }
            case 2:
                dh6 dh6Var2 = ph6Var.y2;
                if (!dh6Var2.w) {
                    dh6Var2.y.performClick();
                    break;
                } else {
                    dh6Var2.r.performClick();
                    break;
                }
            default:
                ph6 ph6Var2 = this.b;
                int i = ph6Var2.b2;
                HashSet hashSet = ph6Var2.s2;
                byte b2 = 1;
                if (!ph6Var2.d2) {
                    if (i == 19 || i == 32 || ph6Var2.f1()) {
                        yj1 yj1Var = ph6Var2.W1;
                        if (!yj1Var.a) {
                            if (!yj1Var.d || !mq0.k() || ph6Var2.W1.m) {
                                ph6Var2.dismiss();
                                break;
                            } else {
                                wp0.i(ph6Var2.U1, ph6Var2);
                                break;
                            }
                        } else {
                            ph6Var2.y2.y.callOnClick();
                            yj1 yj1Var2 = ph6Var2.W1;
                            if (yj1Var2.d && yj1Var2.l) {
                                cn.h3(new zg6(ph6Var2, b2), yj1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = ph6Var2.E2;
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
                                TLRPC.User b22 = cq7.w1(ph6Var2.a).b2(Long.valueOf(yuc.h(ph6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ph6Var2.K0, ph6Var2.getContext());
                                String G = uo6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = G;
                                if (arrayList.size() == 1) {
                                    efVar.X = cn.W2(uo6.a0("ChannelLeaveAlertWithName", null, 2131752320, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    efVar.X = cn.W2(uo6.a0("ChatsLeaveAlert", null, 2131752099, new Object[0]));
                                }
                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(uo6.M0(2131742809, null), new cz2(ph6Var2, arrayList, b22, false, (byte) 15));
                                efVar.show();
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, ph6Var2.K0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                ph6Var2.c2.add((TLRPC.Chat) it2.next());
                            }
                            ph6Var2.k1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    ph6Var2.l1(null);
                    break;
                } else {
                    ph6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
