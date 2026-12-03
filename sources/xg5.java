// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xg5 extends lc9 {
    public final Context c;
    public final /* synthetic */ yg5 d;

    public xg5(yg5 yg5Var, Context context) {
        this.d = yg5Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        yg5 yg5Var = this.d;
        return b == yg5Var.r || b == yg5Var.n || b == yg5Var.s || b == 0;
    }

    @Override // sc9
    public final int b() {
        yg5 yg5Var = this.d;
        if (yg5Var.e) {
            return 0;
        }
        return yg5Var.x;
    }

    @Override // sc9
    public final int d(int i) {
        yg5 yg5Var = this.d;
        if (i == yg5Var.n || i == yg5Var.s || i == yg5Var.r) {
            return 0;
        }
        if (i == yg5Var.w || i == yg5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        yg5 yg5Var = this.d;
        if (i2 == 0) {
            osb osbVar = (osb) view;
            if (i == yg5Var.n) {
                osbVar.b(qf6.M0(2131751719, null), true);
                return;
            } else if (i == yg5Var.s) {
                osbVar.b(qf6.M0(2131745171, null), false);
                return;
            } else {
                if (i == yg5Var.r) {
                    osbVar.b(qf6.M0(2131745735, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                pqb pqbVar = (pqb) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = yg5Var.f;
                pqbVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                pqbVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        grb grbVar = (grb) view;
        if (i == yg5Var.w) {
            grbVar.setText("");
            return;
        }
        if (i == yg5Var.h) {
            TLRPC.Chat M0 = yg5Var.getMessagesController().M0(Long.valueOf(yg5Var.d));
            if (!oe2.T(M0) || M0.megagroup) {
                grbVar.setText(qf6.M0(2131748654, null));
            } else {
                grbVar.setText(qf6.M0(2131752350, null));
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout osbVar = new osb(context);
            uub.h(wtb.d6, null, osbVar);
            frameLayout = osbVar;
        } else if (i != 1) {
            pqb pqbVar = new pqb(context);
            TextView textView = new TextView(context);
            pqbVar.a = textView;
            uub.X(textView, wtb.G6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((qf6.a0 ? 5 : 3) | 16);
            pqbVar.addView(textView, sye.d(-1, -2.0f, (qf6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            uub.h(wtb.d6, null, pqbVar);
            frameLayout = pqbVar;
        } else {
            frameLayout = new grb(context);
        }
        return new wb9(frameLayout);
    }
}
