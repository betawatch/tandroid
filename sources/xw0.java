// default package

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class xw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx0 b;

    public /* synthetic */ xw0(xx0 xx0Var, byte b) {
        this.a = b;
        this.b = xx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xx0 xx0Var = this.b;
        switch (b) {
            case 0:
                xx0Var.q();
                break;
            case 1:
                if (!xx0Var.h0 && xx0Var.O != 0) {
                    fde fdeVar = new fde();
                    fdeVar.bot = rd7.w1(xx0Var.L).s1(xx0Var.M);
                    fdeVar.peer = rd7.w1(xx0Var.L).n1(xx0Var.N);
                    fdeVar.query_id = xx0Var.O;
                    fdeVar.silent = false;
                    if (xx0Var.P != 0) {
                        u6a.B(xx0Var.L);
                        int i = xx0Var.P;
                        x3c x3cVar = new x3c();
                        x3cVar.reply_to_msg_id = i;
                        fdeVar.reply_to = x3cVar;
                        if (xx0Var.Q != 0) {
                            x3cVar.monoforum_peer_id = rd7.w1(xx0Var.L).n1(xx0Var.Q);
                        }
                    } else if (xx0Var.Q != 0) {
                        d4c d4cVar = new d4c();
                        fdeVar.reply_to = d4cVar;
                        d4cVar.monoforum_peer_id = rd7.w1(xx0Var.L).n1(xx0Var.Q);
                    }
                    ConnectionsManager.getInstance(xx0Var.L).sendRequest(fdeVar, new uw0(xx0Var, r2));
                    break;
                }
                break;
            case 2:
                xx0Var.I();
                break;
            case 3:
                xx0Var.x.requestLayout();
                break;
            case 4:
                if (!xx0Var.H.A()) {
                    xx0Var.v();
                    break;
                }
                break;
            case 5:
                xx0Var.C0 = true;
                xx0Var.m(true);
                break;
            case 6:
                xx0Var.w();
                break;
            case 7:
                px0 px0Var = xx0Var.x;
                float swipeOffsetY = px0Var.getSwipeOffsetY();
                Paint paint = xx0Var.T;
                if (swipeOffsetY > 0.0f) {
                    paint.setAlpha((int) ((1.0f - s3i.a(px0Var.getSwipeOffsetY() / px0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                xx0Var.f.invalidate();
                xx0Var.H.l(false, false);
                if (xx0Var.d != null) {
                    float f = (1.0f - (Math.min(px0Var.getTopActionBarOffsetY(), px0Var.getTranslationY() - px0Var.getTopActionBarOffsetY()) / px0Var.getTopActionBarOffsetY()) <= 0.5f ? (byte) 0 : (byte) 1) * 100.0f;
                    eoa eoaVar = xx0Var.d;
                    foa foaVar = eoaVar.m;
                    if (((float) foaVar.i) != f) {
                        foaVar.i = f;
                        eoaVar.h();
                    }
                }
                if (xx0Var.i0) {
                    int i2 = xx0Var.n.bottom;
                } else {
                    px0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                break;
            case 8:
                xx0Var.H.l(true, false);
                break;
            case 9:
                Activity activity = xx0Var.p0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).u0(ku1.ra(xx0Var.M));
                }
                xx0Var.m(true);
                break;
            case 10:
                qx0 qx0Var = xx0Var.H;
                qx0Var.getClass();
                qx0Var.T = System.currentTimeMillis();
                qx0Var.v("settings_button_pressed", null);
                break;
            case 11:
                ut6.e0(xx0Var.L).A0(xx0Var.M, ut6.i2 ? 1 : 0, null);
                break;
            case 12:
                i4h.u(xx0Var.getContext(), md6.M0(2131752836, null));
                break;
            case 13:
                ic9.A0(xx0Var.L, xx0Var.getContext(), new d41(r21.a(xx0Var.getContext()), xx0Var.J), xx0Var.M);
                break;
            case 14:
                xx0.l(xx0Var.L, xx0Var.M, new xw0(xx0Var, (byte) 15));
                break;
            case 15:
                xx0Var.m(false);
                break;
            default:
                xx0Var.m(false);
                break;
        }
    }
}
