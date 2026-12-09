// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wv8 extends gf9 {
    public final Context c;
    public final /* synthetic */ xv8 d;

    public wv8(xv8 xv8Var, Context context) {
        this.d = xv8Var;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // mf9
    public final int b() {
        return this.d.e;
    }

    @Override // mf9
    public final int d(int i) {
        xv8 xv8Var = this.d;
        if (i == xv8Var.x) {
            return 4;
        }
        if (i == xv8Var.n) {
            return 3;
        }
        if (i == xv8Var.f) {
            return 2;
        }
        return (i == xv8Var.h || i == xv8Var.w) ? 1 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        String M0;
        xv8 xv8Var = this.d;
        boolean z = xv8Var.E;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 == 0) {
            jp6 jp6Var = (jp6) view;
            if (!z) {
                throw null;
            }
            long keyAt = xv8Var.getMessagesController().z0.keyAt(i - xv8Var.r);
            jp6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = xv8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    jp6Var.c(M02, null, i3 != 0 ? kh6.G(i3, "Members", new Object[0]) : M02.has_geo ? kh6.M0(2131748377, null) : !we2.t0(M02) ? kh6.M0(2131748376, null) : kh6.M0(2131748373, null), i != xv8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = xv8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = kh6.M0(2131753142, null).substring(0, 1).toUpperCase() + kh6.M0(2131753142, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? kh6.M0(2131747498, null) : kwb.k(new StringBuilder("+"), X1.phone, ze8.g());
                }
                jp6Var.c(X1, null, M0, i != xv8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            wtb wtbVar = (wtb) view;
            if (i != xv8Var.h) {
                if (i == xv8Var.w) {
                    wtbVar.setFixedSize(12);
                    wtbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                wtbVar.setFixedSize(0);
                wtbVar.setText(kh6.M0(2131753662, null));
                return;
            } else {
                wtbVar.setFixedSize(8);
                wtbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            gp6 gp6Var = (gp6) view;
            gp6Var.a(nwb.v6, nwb.u6);
            if (z) {
                gp6Var.b(R.drawable.msg_contact_add, 5, kh6.M0(2131753677, null), false);
                return;
            } else {
                kh6.M0(2131746536, null);
                throw null;
            }
        }
        if (i2 == 3) {
            zk5 zk5Var = (zk5) view;
            if (i == xv8Var.n) {
                if (z) {
                    zk5Var.setText(kh6.G(xv8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                } else {
                    zk5Var.setText(kh6.M0(2131746508, null));
                }
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frameLayout = new wtb(context);
            } else if (i == 2) {
                frameLayout = new gp6(context, null);
            } else if (i != 4) {
                zk5 zk5Var = new zk5(this.c, nwb.L6, 21, 11, false, null);
                zk5Var.setHeight(43);
                frameLayout = zk5Var;
            } else {
                gtb gtbVar = new gtb(viewGroup.getContext());
                gtbVar.k(kh6.M0(2131747581, null), false);
                gtbVar.g(-1, nwb.p7);
                frameLayout = gtbVar;
            }
        } else {
            jp6 jp6Var = new jp6(this.c, 7, 6, true, null);
            jp6Var.setDelegate(new p68(this, (byte) 17));
            frameLayout = jp6Var;
        }
        return new re9(frameLayout);
    }
}
