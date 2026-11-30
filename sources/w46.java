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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w46 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o56 b;

    public /* synthetic */ w46(o56 o56Var, byte b) {
        this.a = b;
        this.b = o56Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        o56 o56Var = this.b;
        switch (b) {
            case 0:
                gl.g(o56Var.c1());
                o56Var.dismiss();
                break;
            case 1:
                c56 c56Var = o56Var.z2;
                if (!c56Var.r) {
                    c56Var.w.performClick();
                    break;
                } else {
                    c56Var.h.performClick();
                    break;
                }
            case 2:
                c56 c56Var2 = o56Var.z2;
                if (!c56Var2.r) {
                    c56Var2.w.performClick();
                    break;
                } else {
                    c56Var2.h.performClick();
                    break;
                }
            default:
                o56 o56Var2 = this.b;
                int i = o56Var2.c2;
                HashSet hashSet = o56Var2.t2;
                byte b2 = 1;
                if (!o56Var2.e2) {
                    if (i == 19 || i == 32 || o56Var2.k1()) {
                        yg1 yg1Var = o56Var2.X1;
                        if (!yg1Var.a) {
                            if (!yg1Var.d || !on0.k() || o56Var2.X1.m) {
                                o56Var2.dismiss();
                                break;
                            } else {
                                ym0.i(o56Var2.V1, o56Var2);
                                break;
                            }
                        } else {
                            o56Var2.z2.w.callOnClick();
                            yg1 yg1Var2 = o56Var2.X1;
                            if (yg1Var2.d && yg1Var2.l) {
                                gl.e3(new y46(o56Var2, b2), yg1Var2.e ? 300L : 0L);
                                break;
                            }
                        }
                    }
                } else {
                    e eVar = o56Var2.F2;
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
                                TLRPC.User X1 = ce7.s1(o56Var2.a).X1(Long.valueOf(pdc.h(o56Var2.a).e()));
                                ArrayList arrayList = new ArrayList();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((TLRPC.Chat) it.next());
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o56Var2.J0, o56Var2.getContext());
                                String G = sc6.G(arrayList.size(), "LeaveCommunities", new Object[0]);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = G;
                                if (arrayList.size() == 1) {
                                    hdVar.U = gl.T2(sc6.a0("ChannelLeaveAlertWithName", null, 2131752353, ((TLRPC.Chat) arrayList.get(0)).title));
                                } else {
                                    hdVar.U = gl.T2(sc6.a0("ChatsLeaveAlert", null, 2131752133, new Object[0]));
                                }
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.j(sc6.M0(2131743008, null), new ou2(o56Var2, arrayList, X1, false, (byte) 15));
                                hdVar.show();
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, o56Var2.J0);
                                    break;
                                }
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                o56Var2.d2.add((TLRPC.Chat) it2.next());
                            }
                            o56Var2.p1(arrayList2);
                            break;
                        }
                    }
                } else if (!hashSet.isEmpty()) {
                    o56Var2.q1(null);
                    break;
                } else {
                    o56Var2.dismiss();
                    break;
                }
                break;
        }
    }
}
