// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ xu1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (r5.getVisibility() == 0) goto L15;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        od odVar;
        hx1 hx1Var;
        byte b = this.a;
        boolean z = false;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(chatActivityEnterView.P);
                break;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.d4 = false;
                chatActivityEnterView.w1();
                break;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && chatActivityEnterView.F()) {
                    chatActivityEnterView.t1();
                    break;
                }
                break;
            case 3:
                float f4 = ChatActivityEnterView.s9;
                chatActivityEnterView.l2(false);
                break;
            case 4:
                float f5 = ChatActivityEnterView.s9;
                pm.x1(chatActivityEnterView);
                int i = chatActivityEnterView.U;
                long j = chatActivityEnterView.I3;
                String str = chatActivityEnterView.m0;
                String str2 = chatActivityEnterView.n0;
                ku1 ku1Var = chatActivityEnterView.H3;
                g8g b2 = g8g.b(i, j, j, str, str2, 2, 0, ku1Var != null ? ku1Var.t7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().m(b2) != null) {
                    pq0 pq0Var = chatActivityEnterView.p0;
                    if (pq0Var != null) {
                        pq0Var.setOpened(false);
                        break;
                    }
                } else if (!m76.r(chatActivityEnterView.n0)) {
                    w8d b22 = rd7.w1(chatActivityEnterView.U).b2(Long.valueOf(chatActivityEnterView.I3));
                    String I1 = rd7.w1(chatActivityEnterView.U).I1(b22 != null ? b22.restriction_reason : null);
                    if (!TextUtils.isEmpty(I1)) {
                        rd7.w1(chatActivityEnterView.U);
                        rd7.k5(I1, ku1Var);
                        break;
                    } else {
                        xx0 xx0Var = new xx0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                        xx0Var.B(false);
                        xx0Var.F0 = true;
                        xx0Var.p0 = chatActivityEnterView.G3;
                        xx0Var.x(ku1Var, b2);
                        xx0Var.show();
                        pq0 pq0Var2 = chatActivityEnterView.p0;
                        if (pq0Var2 != null) {
                            pq0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    o11 o11Var = new o11();
                    o11Var.c = new xu1(chatActivityEnterView, (byte) 14);
                    i4h.m(chatActivityEnterView.getContext(), chatActivityEnterView.n0, false, false, o11Var);
                    break;
                }
                break;
            case 5:
                float f6 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.p0 != null && !xai.b(chatActivityEnterView.U, chatActivityEnterView.I3)) {
                    chatActivityEnterView.p0.setOpened(false);
                    break;
                }
                break;
            case 6:
                float f7 = ChatActivityEnterView.s9;
                iy1 iy1Var = chatActivityEnterView.R3;
                if (iy1Var != null) {
                    iy1Var.H0();
                    break;
                }
                break;
            case 7:
                float f8 = ChatActivityEnterView.s9;
                qw1 qw1Var = chatActivityEnterView.N0;
                if (qw1Var != null) {
                    qw1Var.setIconDimmed(chatActivityEnterView.M1 && chatActivityEnterView.W1 && !chatActivityEnterView.x3 && !chatActivityEnterView.C1());
                    break;
                }
                break;
            case 8:
                float f9 = ChatActivityEnterView.s9;
                chatActivityEnterView.C0(true);
                break;
            case 9:
                float f10 = ChatActivityEnterView.s9;
                chatActivityEnterView.Q(true);
                break;
            case 10:
                float f11 = ChatActivityEnterView.s9;
                chatActivityEnterView.v3();
                break;
            case 11:
                float f12 = ChatActivityEnterView.s9;
                chatActivityEnterView.O1();
                break;
            case 12:
                float f13 = ChatActivityEnterView.s9;
                h77 h77Var = chatActivityEnterView.P0;
                if (h77Var != null) {
                    h77Var.f(chatActivityEnterView.q6);
                    chatActivityEnterView.P0 = null;
                    break;
                }
                break;
            case 13:
                float f14 = ChatActivityEnterView.s9;
                ku1 ku1Var2 = chatActivityEnterView.H3;
                if (ku1Var2 != null) {
                    ku1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 14:
                float f15 = ChatActivityEnterView.s9;
                pm.h3(new xu1(chatActivityEnterView, (byte) 25));
                break;
            case 15:
                float f16 = ChatActivityEnterView.s9;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.i();
                    break;
                }
                break;
            case 16:
                float f17 = ChatActivityEnterView.s9;
                sw1 sw1Var = chatActivityEnterView.a7;
                if (chatActivityEnterView.W6 == 1 && !chatActivityEnterView.Q2) {
                    chatActivityEnterView.W6 = (byte) 2;
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.q0();
                        chatActivityEnterView.Y6 = 0;
                        pm.r(sw1Var);
                        pm.i3(sw1Var, 150L);
                        break;
                    }
                }
                break;
            case 17:
                float f18 = ChatActivityEnterView.s9;
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.F2;
                if (recordCircle2 != null) {
                    recordCircle2.i();
                    break;
                }
                break;
            case 18:
                float f19 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.D6 && (odVar = chatActivityEnterView.A6) != null) {
                    odVar.e(false);
                    break;
                }
                break;
            case 19:
                float f20 = ChatActivityEnterView.s9;
                chatActivityEnterView.t0.callOnClick();
                break;
            case 20:
                float f21 = ChatActivityEnterView.s9;
                chatActivityEnterView.t0.callOnClick();
                break;
            case 21:
                float f22 = ChatActivityEnterView.s9;
                hx1 hx1Var2 = chatActivityEnterView.I0;
                if (hx1Var2 != null) {
                    hx1Var2.setText("");
                    break;
                }
                break;
            case 22:
                float f23 = ChatActivityEnterView.s9;
                hx1 hx1Var3 = chatActivityEnterView.I0;
                if (hx1Var3 != null) {
                    hx1Var3.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 23:
                float f24 = ChatActivityEnterView.s9;
                chatActivityEnterView.k7 = false;
                if (chatActivityEnterView.I0 != null && chatActivityEnterView.X0()) {
                    pm.x1(chatActivityEnterView.I0);
                    break;
                }
                break;
            case 24:
                chatActivityEnterView.L1();
                break;
            case 25:
                float f25 = ChatActivityEnterView.s9;
                pq0 pq0Var3 = chatActivityEnterView.p0;
                if (pq0Var3 != null) {
                    pq0Var3.setOpened(false);
                    break;
                }
                break;
            case 26:
                float f26 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.J1 == go3.J) {
                    go3 go3Var = chatActivityEnterView.B6;
                    long j2 = go3Var.e;
                    chatActivityEnterView.I1 = j2 != 0 ? j2 + go3Var.a : 0L;
                    break;
                }
                break;
            case 27:
                float f27 = ChatActivityEnterView.s9;
                chatActivityEnterView.I1 = 0L;
                chatActivityEnterView.J1 = null;
                break;
            case 28:
                float f28 = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2) {
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            default:
                float f29 = ChatActivityEnterView.s9;
                chatActivityEnterView.K2 = null;
                if (pm.S1()) {
                    Activity activity = chatActivityEnterView.G3;
                    if (activity instanceof LaunchActivity) {
                        ActionBarLayout actionBarLayout = ((LaunchActivity) activity).t0;
                        ViewGroup view = actionBarLayout != null ? actionBarLayout.getView() : null;
                        if (view != null) {
                            break;
                        }
                    }
                }
                z = true;
                if (!chatActivityEnterView.b3 && z && (hx1Var = chatActivityEnterView.I0) != null) {
                    try {
                        hx1Var.requestFocus();
                        break;
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                break;
        }
    }
}
