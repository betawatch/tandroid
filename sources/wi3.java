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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi3 implements bc9, cc9, kj4, md, a25, lw7, b25, gka, pb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ wi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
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
        rl3 rl3Var = this.b;
        rl3Var.R = true;
        rl3Var.fragmentView.invalidate();
    }

    public final void f(int i) {
        zj3 zj3Var = this.b.D1;
        if (zj3Var == null) {
            return;
        }
        if (i == 0) {
            zj3Var.R0(true);
        } else {
            zj3Var.n2(true, false);
        }
    }

    @Override // bc9
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // b25
    public final int g() {
        return this.b.getThemedColor(xtb.d6);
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
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                cec G = rl3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof t87) {
                        t87 t87Var = (t87) obj;
                        Bundle bundle = new Bundle();
                        long B0 = t87.B0(t87Var.k);
                        TLRPC.Message message = t87Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", t87.B0(message));
                        } else {
                            bundle.putLong("chat_id", -t87.B0(message));
                        }
                        bundle.putInt("message_id", t87Var.e1());
                        bw1 bw1Var = new bw1(bundle);
                        rl3.C3(bw1Var, t87Var);
                        rl3Var.presentFragment(bw1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    bw1 bw1Var2 = new bw1(bundle2);
                    u2a u2aVar = rl3Var.D0.m0;
                    u2aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= u2aVar.E.size()) {
                            bw1Var2.Ub = arrayList;
                            rl3Var.presentFragment(bw1Var2);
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
                rl3Var.M3(i);
                break;
            default:
                Object I = rl3Var.D0.e0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof l09) {
                        l09 l09Var = (l09) view;
                        if (l09Var.p0) {
                            rl3Var.i5(l09Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = rl3Var.T0;
                    yk3 yk3Var = rl3Var.D0;
                    if (i2 != 10) {
                        rl3Var.C4(view, i, yk3Var.e0);
                        break;
                    } else {
                        s1a s1aVar = yk3Var.b0;
                        rl3Var.D4(view, i, f, yk3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    rl3Var.presentFragment(bw1.ga(uh3.n(tL_sponsoredPeer.peer)));
                    s2a s2aVar = rl3Var.D0.e0;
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

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 5:
                rl3Var.g4();
                break;
            case 6:
            case 7:
            default:
                rl3Var.getMessagesController().g2();
                rl3Var.A3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        rl3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        rl3Var.getParentActivity().startActivity(intent2);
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
                    rl3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }

    @Override // a25
    public final void o(int i) {
        this.b.D3(i);
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        rl3 rl3Var = this.b;
        rl3Var.w.j(e9dVar);
        fu5 I0 = ol.I0(e9dVar, false);
        rl3Var.l4 = I0.b;
        rl3Var.m4 = I0.d;
        int i = e9dVar.a.f(8).d;
        if (rl3Var.n4 != i) {
            rl3Var.n4 = i;
            rl3Var.fragmentView.requestLayout();
        }
        rl3Var.G0.setPadding(0, rl3Var.l4, 0, 0);
        rl3Var.u5();
        for (UndoView undoView : rl3Var.z0) {
            if (undoView != null) {
                int i2 = rl3Var.m4 + rl3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        jk3 jk3Var = rl3Var.H3;
        if (jk3Var != null) {
            knc.b(jk3Var, e9dVar);
        }
        return e9d.b;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }
}
