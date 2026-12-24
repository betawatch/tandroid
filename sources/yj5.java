// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yj5 extends ai9 {
    public final Context c;
    public final /* synthetic */ zj5 d;

    public yj5(zj5 zj5Var, Context context) {
        this.d = zj5Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int b = cj9Var.b();
        zj5 zj5Var = this.d;
        return b == zj5Var.r || b == zj5Var.n || b == zj5Var.s || b == 0;
    }

    @Override // gi9
    public final int b() {
        zj5 zj5Var = this.d;
        if (zj5Var.e) {
            return 0;
        }
        return zj5Var.x;
    }

    @Override // gi9
    public final int d(int i) {
        zj5 zj5Var = this.d;
        if (i == zj5Var.n || i == zj5Var.s || i == zj5Var.r) {
            return 0;
        }
        if (i == zj5Var.w || i == zj5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        zj5 zj5Var = this.d;
        if (i2 == 0) {
            fzb fzbVar = (fzb) view;
            if (i == zj5Var.n) {
                fzbVar.b(wi6.M0(2131751718, null), true);
                return;
            } else if (i == zj5Var.s) {
                fzbVar.b(wi6.M0(2131745042, null), false);
                return;
            } else {
                if (i == zj5Var.r) {
                    fzbVar.b(wi6.M0(2131745612, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fxb fxbVar = (fxb) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = zj5Var.f;
                fxbVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                fxbVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        wxb wxbVar = (wxb) view;
        if (i == zj5Var.w) {
            wxbVar.setText("");
            return;
        }
        if (i == zj5Var.h) {
            TLRPC.Chat M0 = zj5Var.getMessagesController().M0(Long.valueOf(zj5Var.d));
            if (!bf2.T(M0) || M0.megagroup) {
                wxbVar.setText(wi6.M0(2131748580, null));
            } else {
                wxbVar.setText(wi6.M0(2131752349, null));
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout fzbVar = new fzb(context);
            r1c.h(p0c.X5, null, fzbVar);
            frameLayout = fzbVar;
        } else if (i != 1) {
            fxb fxbVar = new fxb(context);
            TextView textView = new TextView(context);
            fxbVar.a = textView;
            r1c.X(textView, p0c.A6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((wi6.a0 ? 5 : 3) | 16);
            fxbVar.addView(textView, o6f.d(-1, -2.0f, (wi6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            r1c.h(p0c.X5, null, fxbVar);
            frameLayout = fxbVar;
        } else {
            frameLayout = new wxb(context);
        }
        return new lh9(frameLayout);
    }
}
