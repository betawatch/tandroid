// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vg5 extends kc9 {
    public final Context c;
    public final /* synthetic */ wg5 d;

    public vg5(wg5 wg5Var, Context context) {
        this.d = wg5Var;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int b = od9Var.b();
        wg5 wg5Var = this.d;
        return b == wg5Var.r || b == wg5Var.n || b == wg5Var.s || b == 0;
    }

    @Override // rc9
    public final int b() {
        wg5 wg5Var = this.d;
        if (wg5Var.e) {
            return 0;
        }
        return wg5Var.x;
    }

    @Override // rc9
    public final int d(int i) {
        wg5 wg5Var = this.d;
        if (i == wg5Var.n || i == wg5Var.s || i == wg5Var.r) {
            return 0;
        }
        if (i == wg5Var.w || i == wg5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        wg5 wg5Var = this.d;
        if (i2 == 0) {
            nsb nsbVar = (nsb) view;
            if (i == wg5Var.n) {
                nsbVar.b(of6.M0(2131751719, null), true);
                return;
            } else if (i == wg5Var.s) {
                nsbVar.b(of6.M0(2131745173, null), false);
                return;
            } else {
                if (i == wg5Var.r) {
                    nsbVar.b(of6.M0(2131745737, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                oqb oqbVar = (oqb) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = wg5Var.f;
                oqbVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                oqbVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        frb frbVar = (frb) view;
        if (i == wg5Var.w) {
            frbVar.setText("");
            return;
        }
        if (i == wg5Var.h) {
            TLRPC.Chat M0 = wg5Var.getMessagesController().M0(Long.valueOf(wg5Var.d));
            if (!ne2.T(M0) || M0.megagroup) {
                frbVar.setText(of6.M0(2131748654, null));
            } else {
                frbVar.setText(of6.M0(2131752350, null));
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout nsbVar = new nsb(context);
            uub.h(wtb.d6, null, nsbVar);
            frameLayout = nsbVar;
        } else if (i != 1) {
            oqb oqbVar = new oqb(context);
            TextView textView = new TextView(context);
            oqbVar.a = textView;
            uub.X(textView, wtb.G6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((of6.a0 ? 5 : 3) | 16);
            oqbVar.addView(textView, sye.d(-1, -2.0f, (of6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            uub.h(wtb.d6, null, oqbVar);
            frameLayout = oqbVar;
        } else {
            frameLayout = new frb(context);
        }
        return new vb9(frameLayout);
    }
}
