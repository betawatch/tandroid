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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w66 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o76 b;

    public /* synthetic */ w66(o76 o76Var, byte b) {
        this.a = b;
        this.b = o76Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        o76 o76Var = this.b;
        switch (b) {
            case 0:
                gl.g(o76Var.W0());
                o76Var.dismiss();
                break;
            case 1:
                c76 c76Var = o76Var.v2;
                if (!c76Var.r) {
                    c76Var.w.performClick();
                    break;
                } else {
                    c76Var.h.performClick();
                    break;
                }
            case 2:
                c76 c76Var2 = o76Var.v2;
                if (!c76Var2.r) {
                    c76Var2.w.performClick();
                    break;
                } else {
                    c76Var2.h.performClick();
                    break;
                }
            default:
                o76 o76Var2 = this.b;
                int i = o76Var2.Y1;
                HashSet hashSet = o76Var2.p2;
                byte b2 = 1;
                if (!o76Var2.a2) {
                    if (i == 19 || i == 32 || o76Var2.e1()) {
                        kh1 kh1Var = o76Var2.T1;
                        if (!kh1Var.a) {
                            if (!kh1Var.d || !zn0.k() || o76Var2.T1.m) {
                                o76Var2.dismiss();
                                break;
                            } else {
                                jn0.i(o76Var2.R1, o76Var2);
                                break;
                            }
                        } else {
                            o76Var2.v2.w.callOnClick();
                            kh1 kh1Var2 = o76Var2.T1;
                            if (kh1Var2.d && kh1Var2.l) {
                                gl.e3(new y66(o76Var2, b2), kh1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = o76Var2.B2;
                    if (eVar != null) {
                        lg0 lg0Var = new lg0();
                        lg0Var.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), lg0Var);
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i != 2) {
                            if (i == 5) {
                                TLRPC.User X1 = fg7.s1(o76Var2.a).X1(Long.valueOf(dgc.h(o76Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o76Var2.H0, o76Var2.getContext());
                                String G = ue6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = G;
                                if (arrayList.size() == 1) {
                                    hdVar.U = gl.T2(ue6.a0("ChannelLeaveAlertWithName", null, 2131752353, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    hdVar.U = gl.T2(ue6.a0("ChatsLeaveAlert", null, 2131752133, new Object[0]));
                                }
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ue6.M0(2131743003, null), new iv2(o76Var2, arrayList, X1, false, (byte) 15));
                                hdVar.show();
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    cub.X(textView, etb.q7, o76Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                o76Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            o76Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    o76Var2.k1(null);
                    break;
                } else {
                    o76Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
