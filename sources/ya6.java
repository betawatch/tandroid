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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qb6 b;

    public /* synthetic */ ya6(qb6 qb6Var, byte b) {
        this.a = b;
        this.b = qb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qb6 qb6Var = this.b;
        switch (b) {
            case 0:
                bm.g(qb6Var.X0());
                qb6Var.dismiss();
                break;
            case 1:
                eb6 eb6Var = qb6Var.v2;
                if (!eb6Var.w) {
                    eb6Var.y.performClick();
                    break;
                } else {
                    eb6Var.r.performClick();
                    break;
                }
            case 2:
                eb6 eb6Var2 = qb6Var.v2;
                if (!eb6Var2.w) {
                    eb6Var2.y.performClick();
                    break;
                } else {
                    eb6Var2.r.performClick();
                    break;
                }
            default:
                qb6 qb6Var2 = this.b;
                int i = qb6Var2.Y1;
                HashSet hashSet = qb6Var2.p2;
                byte b2 = 1;
                if (!qb6Var2.a2) {
                    if (i == 19 || i == 32 || qb6Var2.f1()) {
                        fi1 fi1Var = qb6Var2.T1;
                        if (!fi1Var.a) {
                            if (!fi1Var.d || !vo0.k() || qb6Var2.T1.m) {
                                qb6Var2.dismiss();
                                break;
                            } else {
                                fo0.i(qb6Var2.R1, qb6Var2);
                                break;
                            }
                        } else {
                            qb6Var2.v2.y.callOnClick();
                            fi1 fi1Var2 = qb6Var2.T1;
                            if (fi1Var2.d && fi1Var2.l) {
                                bm.h3(new ab6(qb6Var2, b2), fi1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = qb6Var2.B2;
                    if (eVar != null) {
                        kh0 kh0Var = new kh0();
                        kh0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), kh0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                TLRPC.User Z1 = pk7.u1(qb6Var2.a).Z1(Long.valueOf(znc.h(qb6Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qb6Var2.H0, qb6Var2.getContext());
                                String G = wi6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = G;
                                if (arrayList.size() == 1) {
                                    deVar.U = bm.W2(wi6.a0("ChannelLeaveAlertWithName", null, 2131752352, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    deVar.U = bm.W2(wi6.a0("ChatsLeaveAlert", null, 2131752132, new Object[0]));
                                }
                                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                alertDialog$Builder.j(wi6.M0(2131742837, null), new tw2(qb6Var2, arrayList, Z1, false, (byte) 15));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, qb6Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                qb6Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            qb6Var2.k1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    qb6Var2.l1(null);
                    break;
                } else {
                    qb6Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
