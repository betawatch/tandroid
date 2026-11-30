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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z56 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s66 b;

    public /* synthetic */ z56(s66 s66Var, byte b) {
        this.a = b;
        this.b = s66Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        s66 s66Var = this.b;
        switch (b) {
            case 0:
                hl.g(s66Var.c1());
                s66Var.dismiss();
                break;
            case 1:
                g66 g66Var = s66Var.z2;
                if (!g66Var.r) {
                    g66Var.w.performClick();
                    break;
                } else {
                    g66Var.h.performClick();
                    break;
                }
            case 2:
                g66 g66Var2 = s66Var.z2;
                if (!g66Var2.r) {
                    g66Var2.w.performClick();
                    break;
                } else {
                    g66Var2.h.performClick();
                    break;
                }
            default:
                s66 s66Var2 = this.b;
                int i = s66Var2.c2;
                HashSet hashSet = s66Var2.t2;
                byte b2 = 1;
                if (!s66Var2.e2) {
                    if (i == 19 || i == 32 || s66Var2.k1()) {
                        yg1 yg1Var = s66Var2.X1;
                        if (!yg1Var.a) {
                            if (!yg1Var.d || !on0.k() || s66Var2.X1.m) {
                                s66Var2.dismiss();
                                break;
                            } else {
                                ym0.i(s66Var2.V1, s66Var2);
                                break;
                            }
                        } else {
                            s66Var2.z2.w.callOnClick();
                            yg1 yg1Var2 = s66Var2.X1;
                            if (yg1Var2.d && yg1Var2.l) {
                                hl.e3(new b66(s66Var2, b2), yg1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = s66Var2.F2;
                    if (eVar != null) {
                        bg0 bg0Var = new bg0();
                        bg0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), bg0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                TLRPC.User X1 = ef7.s1(s66Var2.a).X1(Long.valueOf(wec.h(s66Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s66Var2.J0, s66Var2.getContext());
                                String G = xd6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                id idVar = alertDialog$Builder.a;
                                idVar.S = G;
                                if (arrayList.size() == 1) {
                                    idVar.U = hl.T2(xd6.a0("ChannelLeaveAlertWithName", null, 2131752353, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    idVar.U = hl.T2(xd6.a0("ChatsLeaveAlert", null, 2131752133, new Object[0]));
                                }
                                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                alertDialog$Builder.j(xd6.M0(2131743008, null), new pu2(s66Var2, arrayList, X1, false, (byte) 15));
                                idVar.show();
                                TextView textView = (TextView) idVar.c(-1);
                                if (textView != null) {
                                    vsb.X(textView, xrb.q7, s66Var2.J0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                s66Var2.d2.add((TLRPC.Chat) it2.next());
                            }
                            s66Var2.p1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    s66Var2.q1(null);
                    break;
                } else {
                    s66Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
