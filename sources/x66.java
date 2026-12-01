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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x66 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p76 b;

    public /* synthetic */ x66(p76 p76Var, byte b) {
        this.a = b;
        this.b = p76Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                gl.g(p76Var.W0());
                p76Var.dismiss();
                break;
            case 1:
                d76 d76Var = p76Var.v2;
                if (!d76Var.r) {
                    d76Var.w.performClick();
                    break;
                } else {
                    d76Var.h.performClick();
                    break;
                }
            case 2:
                d76 d76Var2 = p76Var.v2;
                if (!d76Var2.r) {
                    d76Var2.w.performClick();
                    break;
                } else {
                    d76Var2.h.performClick();
                    break;
                }
            default:
                p76 p76Var2 = this.b;
                int i = p76Var2.Y1;
                HashSet hashSet = p76Var2.p2;
                byte b2 = 1;
                if (!p76Var2.a2) {
                    if (i == 19 || i == 32 || p76Var2.e1()) {
                        kh1 kh1Var = p76Var2.T1;
                        if (!kh1Var.a) {
                            if (!kh1Var.d || !zn0.k() || p76Var2.T1.m) {
                                p76Var2.dismiss();
                                break;
                            } else {
                                jn0.i(p76Var2.R1, p76Var2);
                                break;
                            }
                        } else {
                            p76Var2.v2.w.callOnClick();
                            kh1 kh1Var2 = p76Var2.T1;
                            if (kh1Var2.d && kh1Var2.l) {
                                gl.e3(new z66(p76Var2, b2), kh1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = p76Var2.B2;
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
                                TLRPC.User X1 = fg7.s1(p76Var2.a).X1(Long.valueOf(bgc.h(p76Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p76Var2.H0, p76Var2.getContext());
                                String G = ve6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = G;
                                if (arrayList.size() == 1) {
                                    hdVar.U = gl.T2(ve6.a0("ChannelLeaveAlertWithName", null, 2131752353, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    hdVar.U = gl.T2(ve6.a0("ChatsLeaveAlert", null, 2131752133, new Object[0]));
                                }
                                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ve6.M0(2131743008, null), new iv2(p76Var2, arrayList, X1, false, (byte) 15));
                                hdVar.show();
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    aub.X(textView, ctb.q7, p76Var2.H0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                p76Var2.Z1.add((TLRPC.Chat) it2.next());
                            }
                            p76Var2.j1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    p76Var2.k1(null);
                    break;
                } else {
                    p76Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
