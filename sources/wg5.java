// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wg5 extends lc9 {
    public final Context c;
    public final /* synthetic */ xg5 d;

    public wg5(xg5 xg5Var, Context context) {
        this.d = xg5Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        xg5 xg5Var = this.d;
        return b == xg5Var.r || b == xg5Var.n || b == xg5Var.s || b == 0;
    }

    @Override // sc9
    public final int b() {
        xg5 xg5Var = this.d;
        if (xg5Var.e) {
            return 0;
        }
        return xg5Var.x;
    }

    @Override // sc9
    public final int d(int i) {
        xg5 xg5Var = this.d;
        if (i == xg5Var.n || i == xg5Var.s || i == xg5Var.r) {
            return 0;
        }
        if (i == xg5Var.w || i == xg5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        xg5 xg5Var = this.d;
        if (i2 == 0) {
            osb osbVar = (osb) view;
            if (i == xg5Var.n) {
                osbVar.b(pf6.M0(2131751719, null), true);
                return;
            } else if (i == xg5Var.s) {
                osbVar.b(pf6.M0(2131745173, null), false);
                return;
            } else {
                if (i == xg5Var.r) {
                    osbVar.b(pf6.M0(2131745737, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                pqb pqbVar = (pqb) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = xg5Var.f;
                pqbVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                pqbVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        grb grbVar = (grb) view;
        if (i == xg5Var.w) {
            grbVar.setText("");
            return;
        }
        if (i == xg5Var.h) {
            TLRPC.Chat M0 = xg5Var.getMessagesController().M0(Long.valueOf(xg5Var.d));
            if (!ne2.T(M0) || M0.megagroup) {
                grbVar.setText(pf6.M0(2131748654, null));
            } else {
                grbVar.setText(pf6.M0(2131752350, null));
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout osbVar = new osb(context);
            vub.h(xtb.d6, null, osbVar);
            frameLayout = osbVar;
        } else if (i != 1) {
            pqb pqbVar = new pqb(context);
            TextView textView = new TextView(context);
            pqbVar.a = textView;
            vub.X(textView, xtb.G6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((pf6.a0 ? 5 : 3) | 16);
            pqbVar.addView(textView, tye.d(-1, -2.0f, (pf6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            vub.h(xtb.d6, null, pqbVar);
            frameLayout = pqbVar;
        } else {
            frameLayout = new grb(context);
        }
        return new wb9(frameLayout);
    }
}
