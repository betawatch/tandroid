// default package

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi3 implements bc9, cc9, kj4, nd, b25, lw7, c25, gka, pb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl3 b;

    public /* synthetic */ xi3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        this.b.N3(i);
        return false;
    }

    @Override // pb9
    public final void e() {
        sl3 sl3Var = this.b;
        sl3Var.R = true;
        sl3Var.fragmentView.invalidate();
    }

    public final void f(int i) {
        ak3 ak3Var = this.b.D1;
        if (ak3Var == null) {
            return;
        }
        if (i == 0) {
            ak3Var.Q0(true);
        } else {
            ak3Var.m2(true, false);
        }
    }

    @Override // bc9
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // c25
    public final int g() {
        return this.b.getThemedColor(wtb.d6);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                cec G = sl3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof u87) {
                        u87 u87Var = (u87) obj;
                        Bundle bundle = new Bundle();
                        long B0 = u87.B0(u87Var.k);
                        TLRPC.Message message = u87Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", u87.B0(message));
                        } else {
                            bundle.putLong("chat_id", -u87.B0(message));
                        }
                        bundle.putInt("message_id", u87Var.f1());
                        cw1 cw1Var = new cw1(bundle);
                        sl3.C3(cw1Var, u87Var);
                        sl3Var.presentFragment(cw1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    cw1 cw1Var2 = new cw1(bundle2);
                    u2a u2aVar = sl3Var.D0.m0;
                    u2aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= u2aVar.E.size()) {
                            cw1Var2.Ub = arrayList;
                            sl3Var.presentFragment(cw1Var2);
                            break;
                        } else {
                            cec G2 = u2aVar.G(i);
                            if (G2 != null) {
                                Object obj2 = G2.H;
                                if (obj2 instanceof TLRPC.Chat) {
                                    chat = (TLRPC.Chat) obj2;
                                    if (chat == null) {
                                        arrayList.add(chat);
                                    }
                                }
                            }
                            chat = null;
                            if (chat == null) {
                            }
                        }
                    }
                }
                break;
            case 1:
                sl3Var.M3(i);
                break;
            default:
                Object I = sl3Var.D0.e0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof m09) {
                        m09 m09Var = (m09) view;
                        if (m09Var.p0) {
                            sl3Var.i5(m09Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = sl3Var.T0;
                    zk3 zk3Var = sl3Var.D0;
                    if (i2 != 10) {
                        sl3Var.C4(view, i, zk3Var.e0);
                        break;
                    } else {
                        s1a s1aVar = zk3Var.b0;
                        sl3Var.D4(view, i, f, zk3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    sl3Var.presentFragment(cw1.ga(vh3.n(tL_sponsoredPeer.peer)));
                    s2a s2aVar = sl3Var.D0.e0;
                    s2aVar.getClass();
                    TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                    tL_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(s2aVar.t0).sendRequest(tL_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.t5(z, arrayList, arrayList2, z2, true);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 5:
                sl3Var.g4();
                break;
            case 6:
            case 7:
            default:
                sl3Var.getMessagesController().g2();
                sl3Var.A3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        sl3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        sl3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    sl3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }

    @Override // b25
    public final void o(int i) {
        this.b.D3(i);
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        sl3 sl3Var = this.b;
        sl3Var.w.j(d9dVar);
        gu5 I0 = pl.I0(d9dVar, false);
        sl3Var.l4 = I0.b;
        sl3Var.m4 = I0.d;
        int i = d9dVar.a.f(8).d;
        if (sl3Var.n4 != i) {
            sl3Var.n4 = i;
            sl3Var.fragmentView.requestLayout();
        }
        sl3Var.G0.setPadding(0, sl3Var.l4, 0, 0);
        sl3Var.u5();
        for (UndoView undoView : sl3Var.z0) {
            if (undoView != null) {
                int i2 = sl3Var.m4 + sl3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        kk3 kk3Var = sl3Var.H3;
        if (kk3Var != null) {
            knc.b(kk3Var, d9dVar);
        }
        return d9d.b;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }
}
