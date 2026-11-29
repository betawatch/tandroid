// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ve5 extends t99 {
    public final Context c;
    public final /* synthetic */ we5 d;

    public ve5(we5 we5Var, Context context) {
        this.d = we5Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int b = xa9Var.b();
        we5 we5Var = this.d;
        return b == we5Var.r || b == we5Var.n || b == we5Var.s || b == 0;
    }

    @Override // aa9
    public final int b() {
        we5 we5Var = this.d;
        if (we5Var.e) {
            return 0;
        }
        return we5Var.x;
    }

    @Override // aa9
    public final int d(int i) {
        we5 we5Var = this.d;
        if (i == we5Var.n || i == we5Var.s || i == we5Var.r) {
            return 0;
        }
        if (i == we5Var.w || i == we5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        we5 we5Var = this.d;
        if (i2 == 0) {
            rpb rpbVar = (rpb) view;
            if (i == we5Var.n) {
                rpbVar.b(nd6.M0(2131751695, null), true);
                return;
            } else if (i == we5Var.s) {
                rpbVar.b(nd6.M0(2131745154, null), false);
                return;
            } else {
                if (i == we5Var.r) {
                    rpbVar.b(nd6.M0(2131745718, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                snb snbVar = (snb) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = we5Var.f;
                snbVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                snbVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        job jobVar = (job) view;
        if (i == we5Var.w) {
            jobVar.setText("");
            return;
        }
        if (i == we5Var.h) {
            TLRPC.Chat N0 = we5Var.getMessagesController().N0(Long.valueOf(we5Var.d));
            if (!de2.T(N0) || N0.megagroup) {
                jobVar.setText(nd6.M0(2131748633, null));
            } else {
                jobVar.setText(nd6.M0(2131752326, null));
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout rpbVar = new rpb(context);
            asb.h(brb.d6, null, rpbVar);
            frameLayout = rpbVar;
        } else if (i != 1) {
            snb snbVar = new snb(context);
            TextView textView = new TextView(context);
            snbVar.a = textView;
            asb.X(textView, brb.G6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((nd6.a0 ? 5 : 3) | 16);
            snbVar.addView(textView, dve.d(-1, -2.0f, (nd6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            asb.h(brb.d6, null, snbVar);
            frameLayout = snbVar;
        } else {
            frameLayout = new job(context);
        }
        return new e99(frameLayout);
    }
}
