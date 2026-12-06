// default package

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class zw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ay0 b;

    public /* synthetic */ zw0(ay0 ay0Var, byte b) {
        this.a = b;
        this.b = ay0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ay0 ay0Var = this.b;
        switch (b) {
            case 0:
                ay0Var.q();
                break;
            case 1:
                if (!ay0Var.e0 && ay0Var.L != 0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = qh7.s1(ay0Var.I).o1(ay0Var.J);
                    tL_messages_prolongWebView.peer = qh7.s1(ay0Var.I).j1(ay0Var.K);
                    tL_messages_prolongWebView.query_id = ay0Var.L;
                    tL_messages_prolongWebView.silent = false;
                    if (ay0Var.M != 0) {
                        vea.B(ay0Var.I);
                        int i = ay0Var.M;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (ay0Var.N != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = qh7.s1(ay0Var.I).j1(ay0Var.N);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (ay0Var.N != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = qh7.s1(ay0Var.I).j1(ay0Var.N);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    ConnectionsManager.getInstance(ay0Var.I).sendRequest(tL_messages_prolongWebView, new ww0(ay0Var, b2));
                    break;
                }
                break;
            case 2:
                ay0Var.I();
                break;
            case 3:
                ay0Var.x.requestLayout();
                break;
            case 4:
                if (!ay0Var.E.A()) {
                    ay0Var.v();
                    break;
                }
                break;
            case 5:
                ay0Var.z0 = true;
                ay0Var.m(true);
                break;
            case 6:
                ay0Var.w();
                break;
            case 7:
                rx0 rx0Var = ay0Var.x;
                float swipeOffsetY = rx0Var.getSwipeOffsetY();
                Paint paint = ay0Var.Q;
                if (swipeOffsetY > 0.0f) {
                    paint.setAlpha((int) ((1.0f - t1f.a(rx0Var.getSwipeOffsetY() / rx0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                ay0Var.f.invalidate();
                ay0Var.E.l(false, false);
                if (ay0Var.d != null) {
                    float f = (1.0f - (Math.min(rx0Var.getTopActionBarOffsetY(), rx0Var.getTranslationY() - rx0Var.getTopActionBarOffsetY()) / rx0Var.getTopActionBarOffsetY()) > 0.5f ? 1 : 0) * 100.0f;
                    jxa jxaVar = ay0Var.d;
                    kxa kxaVar = jxaVar.m;
                    if (((float) kxaVar.i) != f) {
                        kxaVar.i = f;
                        jxaVar.h();
                    }
                }
                if (ay0Var.f0) {
                    int i2 = ay0Var.n.bottom;
                } else {
                    rx0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                break;
            case 8:
                ay0Var.E.l(true, false);
                break;
            case 9:
                Activity activity = ay0Var.m0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).t0(gw1.ga(ay0Var.J));
                }
                ay0Var.m(true);
                break;
            case 10:
                sx0 sx0Var = ay0Var.E;
                sx0Var.getClass();
                sx0Var.Q = System.currentTimeMillis();
                sx0Var.v("settings_button_pressed", null);
                break;
            case 11:
                yw6.d0(ay0Var.I).z0(ay0Var.J, yw6.f2 ? 1 : 0, null);
                break;
            case 12:
                q11.u(ay0Var.getContext(), fg6.M0(2131752867, null));
                break;
            case 13:
                oi9.z0(ay0Var.I, ay0Var.getContext(), new h41(s21.a(ay0Var.getContext()), ay0Var.G), ay0Var.J);
                break;
            case 14:
                ay0.l(ay0Var.I, ay0Var.J, new zw0(ay0Var, (byte) 15));
                break;
            case 15:
                ay0Var.m(false);
                break;
            default:
                ay0Var.m(false);
                break;
        }
    }
}
