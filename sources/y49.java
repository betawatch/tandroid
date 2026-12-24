// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y49 extends to9 {
    public final Context c;
    public final /* synthetic */ z49 d;

    public y49(z49 z49Var, Context context) {
        this.d = z49Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // zo9
    public final int b() {
        return this.d.e;
    }

    @Override // zo9
    public final int d(int i) {
        z49 z49Var = this.d;
        if (i == z49Var.x) {
            return 4;
        }
        if (i == z49Var.n) {
            return 3;
        }
        if (i == z49Var.f) {
            return 2;
        }
        return (i == z49Var.h || i == z49Var.w) ? 1 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        String M0;
        z49 z49Var = this.d;
        boolean z = z49Var.H;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            yw6 yw6Var = (yw6) view;
            if (!z) {
                throw null;
            }
            long keyAt = z49Var.getMessagesController().C0.keyAt(i - z49Var.r);
            yw6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat N0 = z49Var.getMessagesController().N0(Long.valueOf(-keyAt));
                if (N0 != null) {
                    int i3 = N0.participants_count;
                    yw6Var.c(N0, null, i3 != 0 ? xo6.G(i3, "Members", new Object[0]) : N0.has_geo ? xo6.M0(2131748278, null) : !hh2.t0(N0) ? xo6.M0(2131748277, null) : xo6.M0(2131748274, null), i != z49Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User a2 = z49Var.getMessagesController().a2(Long.valueOf(keyAt));
            if (a2 != null) {
                if (a2.bot) {
                    M0 = xo6.M0(2131753111, null).substring(0, 1).toUpperCase() + xo6.M0(2131753111, null).substring(1);
                } else {
                    String str = a2.phone;
                    M0 = (str == null || str.length() == 0) ? xo6.M0(2131747394, null) : xyb.j(new StringBuilder("+"), a2.phone, ao8.g());
                }
                yw6Var.c(a2, null, M0, i != z49Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            s5c s5cVar = (s5c) view;
            if (i != z49Var.h) {
                if (i == z49Var.w) {
                    s5cVar.setFixedSize(12);
                    s5cVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                s5cVar.setFixedSize(0);
                s5cVar.setText(xo6.M0(2131753631, null));
                return;
            } else {
                s5cVar.setFixedSize(8);
                s5cVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            vw6 vw6Var = (vw6) view;
            vw6Var.a(l8c.p6, l8c.o6);
            if (z) {
                vw6Var.b(R.drawable.msg_contact_add, 5, xo6.M0(2131753646, null), false);
                return;
            } else {
                xo6.M0(2131746431, null);
                throw null;
            }
        }
        if (i2 == 3) {
            xr5 xr5Var = (xr5) view;
            if (i == z49Var.n) {
                if (z) {
                    xr5Var.setText(xo6.G(z49Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                } else {
                    xr5Var.setText(xo6.M0(2131746403, null));
                }
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frameLayout = new s5c(context);
            } else if (i == 2) {
                frameLayout = new vw6(context, null);
            } else if (i != 4) {
                xr5 xr5Var = new xr5(this.c, l8c.F6, 21, 11, false, null);
                xr5Var.setHeight(43);
                frameLayout = xr5Var;
            } else {
                c5c c5cVar = new c5c(viewGroup.getContext());
                c5cVar.k(xo6.M0(2131747477, null), false);
                c5cVar.g(-1, l8c.j7);
                frameLayout = c5cVar;
            }
        } else {
            yw6 yw6Var = new yw6(7, 6, null, this.c, true);
            yw6Var.setDelegate(new xc8(this, (byte) 21));
            frameLayout = yw6Var;
        }
        return new eo9(frameLayout);
    }
}
