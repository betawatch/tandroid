// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ xw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
    
        if (r5.getVisibility() == 0) goto L30;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        oc ocVar;
        ez1 ez1Var;
        byte b = this.a;
        boolean z = false;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                chatActivityEnterView.a4 = false;
                chatActivityEnterView.o1();
                break;
            case 1:
                int i2 = ChatActivityEnterView.W7;
                if (!chatActivityEnterView.N2 && chatActivityEnterView.F()) {
                    chatActivityEnterView.l1();
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.W7;
                chatActivityEnterView.d2(false);
                break;
            case 3:
                int i4 = ChatActivityEnterView.W7;
                bm.w1(chatActivityEnterView);
                int i5 = chatActivityEnterView.R;
                long j = chatActivityEnterView.F3;
                String str = chatActivityEnterView.j0;
                String str2 = chatActivityEnterView.k0;
                kw1 kw1Var = chatActivityEnterView.E3;
                n8d b2 = n8d.b(i5, j, j, str, str2, 2, 0, kw1Var != null ? kw1Var.j7() : 0L, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b2) != null) {
                    mq0 mq0Var = chatActivityEnterView.m0;
                    if (mq0Var != null) {
                        mq0Var.setOpened(false);
                        break;
                    }
                } else if (!xb6.q(chatActivityEnterView.k0)) {
                    TLRPC.User X1 = xi7.s1(chatActivityEnterView.R).X1(Long.valueOf(chatActivityEnterView.F3));
                    String E1 = xi7.s1(chatActivityEnterView.R).E1(X1 != null ? X1.restriction_reason : null);
                    if (!TextUtils.isEmpty(E1)) {
                        xi7.s1(chatActivityEnterView.R);
                        xi7.g5(E1, kw1Var);
                        break;
                    } else {
                        fy0 fy0Var = new fy0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                        fy0Var.B(false);
                        fy0Var.C0 = true;
                        fy0Var.m0 = chatActivityEnterView.D3;
                        fy0Var.x(kw1Var, b2);
                        fy0Var.show();
                        mq0 mq0Var2 = chatActivityEnterView.m0;
                        if (mq0Var2 != null) {
                            mq0Var2.setOpened(false);
                            break;
                        }
                    }
                } else {
                    u11 u11Var = new u11();
                    u11Var.c = new xw1(chatActivityEnterView, (byte) 15);
                    v11.m(chatActivityEnterView.getContext(), chatActivityEnterView.k0, false, false, u11Var);
                    break;
                }
                break;
            case 4:
                int i6 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.m0 != null && !j8f.b(chatActivityEnterView.R, chatActivityEnterView.F3)) {
                    chatActivityEnterView.m0.setOpened(false);
                    break;
                }
                break;
            case 5:
                int i7 = ChatActivityEnterView.W7;
                ny1 ny1Var = chatActivityEnterView.K0;
                if (ny1Var != null) {
                    ny1Var.setIconDimmed(chatActivityEnterView.J1 && chatActivityEnterView.T1 && !chatActivityEnterView.u3 && !chatActivityEnterView.u1());
                    break;
                }
                break;
            case 6:
                int i8 = ChatActivityEnterView.W7;
                i02 i02Var = chatActivityEnterView.O3;
                if (i02Var != null) {
                    i02Var.Y0();
                    break;
                }
                break;
            case 7:
                int i9 = ChatActivityEnterView.W7;
                pc7 pc7Var = chatActivityEnterView.M0;
                if (pc7Var != null) {
                    pc7Var.f(chatActivityEnterView.n6);
                    chatActivityEnterView.M0 = null;
                    break;
                }
                break;
            case 8:
                int i10 = ChatActivityEnterView.W7;
                chatActivityEnterView.z0(true);
                break;
            case 9:
                int i11 = ChatActivityEnterView.W7;
                chatActivityEnterView.N2();
                break;
            case 10:
                int i12 = ChatActivityEnterView.W7;
                chatActivityEnterView.G1();
                break;
            case 11:
                int i13 = ChatActivityEnterView.W7;
                py1 py1Var = chatActivityEnterView.Z6;
                if (chatActivityEnterView.V6 == 1 && !chatActivityEnterView.N2) {
                    chatActivityEnterView.V6 = (byte) 2;
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.o0();
                        chatActivityEnterView.X6 = 0;
                        bm.r(py1Var);
                        bm.g3(py1Var, 150L);
                        break;
                    }
                }
                break;
            case 12:
                int i14 = ChatActivityEnterView.W7;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.i();
                    break;
                }
                break;
            case 13:
                int i15 = ChatActivityEnterView.W7;
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.C2;
                if (recordCircle2 != null) {
                    recordCircle2.i();
                    break;
                }
                break;
            case 14:
                int i16 = ChatActivityEnterView.W7;
                kw1 kw1Var2 = chatActivityEnterView.E3;
                if (kw1Var2 != null) {
                    kw1Var2.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 15:
                int i17 = ChatActivityEnterView.W7;
                bm.f3(new xw1(chatActivityEnterView, (byte) 22));
                break;
            case 16:
                int i18 = ChatActivityEnterView.W7;
                chatActivityEnterView.q0.callOnClick();
                break;
            case 17:
                int i19 = ChatActivityEnterView.W7;
                chatActivityEnterView.q0.callOnClick();
                break;
            case 18:
                int i20 = ChatActivityEnterView.W7;
                ez1 ez1Var2 = chatActivityEnterView.F0;
                if (ez1Var2 != null) {
                    ez1Var2.setText("");
                    break;
                }
                break;
            case 19:
                int i21 = ChatActivityEnterView.W7;
                ez1 ez1Var3 = chatActivityEnterView.F0;
                if (ez1Var3 != null) {
                    ez1Var3.setText("");
                }
                chatActivityEnterView.Q(true);
                break;
            case 20:
                int i22 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.A6 && (ocVar = chatActivityEnterView.x6) != null) {
                    ocVar.e(false);
                    break;
                }
                break;
            case 21:
                chatActivityEnterView.D1();
                break;
            case 22:
                int i23 = ChatActivityEnterView.W7;
                mq0 mq0Var3 = chatActivityEnterView.m0;
                if (mq0Var3 != null) {
                    mq0Var3.setOpened(false);
                    break;
                }
                break;
            case 23:
                int i24 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.G1 == bq3.J) {
                    bq3 bq3Var = chatActivityEnterView.y6;
                    long j2 = bq3Var.e;
                    chatActivityEnterView.F1 = j2 != 0 ? j2 + bq3Var.a : 0L;
                    break;
                }
                break;
            case 24:
                int i25 = ChatActivityEnterView.W7;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                break;
            case 25:
                int i26 = ChatActivityEnterView.W7;
                if (!chatActivityEnterView.N2) {
                    chatActivityEnterView.Q(true);
                    break;
                }
                break;
            case 26:
                int i27 = ChatActivityEnterView.W7;
                chatActivityEnterView.H2 = null;
                if (bm.R1()) {
                    Activity activity = chatActivityEnterView.D3;
                    if (activity instanceof LaunchActivity) {
                        ActionBarLayout actionBarLayout = ((LaunchActivity) activity).q0;
                        ViewGroup view = actionBarLayout != null ? actionBarLayout.getView() : null;
                        if (view != null) {
                            break;
                        }
                    }
                }
                z = true;
                if (!chatActivityEnterView.Y2 && z && (ez1Var = chatActivityEnterView.F0) != null) {
                    try {
                        ez1Var.requestFocus();
                        break;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                break;
            case 27:
                int i28 = ChatActivityEnterView.W7;
                xz1 xz1Var = chatActivityEnterView.V0;
                if (xz1Var != null) {
                    if (chatActivityEnterView.H7 == null) {
                        xz1Var.getLayoutParams().height = chatActivityEnterView.s4;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                    break;
                }
                break;
            case 28:
                int i29 = ChatActivityEnterView.W7;
                kw1 kw1Var3 = chatActivityEnterView.E3;
                if (kw1Var3 != null && !chatActivityEnterView.N2) {
                    chatActivityEnterView.A2(kw1Var3.e, kw1Var3.t8);
                    break;
                }
                break;
            default:
                int i30 = ChatActivityEnterView.W7;
                chatActivityEnterView.I2();
                break;
        }
    }
}
