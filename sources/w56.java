// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w56 extends no9 {
    public final /* synthetic */ c66 c;

    public w56(c66 c66Var) {
        this.c = c66Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        c66 c66Var = this.c;
        if (c66Var.f2 == null) {
            return (TLObject) c66Var.X1.get(i - c66Var.R1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) c66Var.g2.get(i - c66Var.R1);
        boolean D = dm3.D(dialog.id);
        int i2 = c66Var.a;
        return D ? kq7.w1(i2).b2(Long.valueOf(dialog.id)) : kq7.w1(i2).O0(Long.valueOf(-dialog.id));
    }

    @Override // to9
    public final int b() {
        return this.c.V1;
    }

    @Override // to9
    public final int d(int i) {
        c66 c66Var = this.c;
        if (i == c66Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= c66Var.R1 && i < c66Var.S1) {
            return 3;
        }
        if (i == c66Var.U1) {
            return 4;
        }
        return i == c66Var.T1 ? 5 : 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            dp5 dp5Var = (dp5) view;
            TLObject E = E(i);
            Object object = dp5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            c66 c66Var = this.c;
            dp5Var.e(E, null, null, i != c66Var.S1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                fv6 fv6Var = c66Var.M1;
                if (fv6Var == null || fv6Var.h(j2) < 0) {
                    dp5Var.c(c66Var.Y1.h(j2) >= 0, j == j2);
                    dp5Var.setCheckBoxEnabled(true);
                } else {
                    dp5Var.c(true, false);
                    dp5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            c66 c66Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        ow6 ow6Var = new ow6(context, null);
                        ow6Var.b(R.drawable.msg_link, 7, qo6.M0(2131742835, null), true);
                        int i3 = ord.h5;
                        ow6Var.a(i3, i3);
                        view2 = ow6Var;
                    } else {
                        so5 so5Var = new so5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        so5Var.setLayoutParams(new bp9(-1, -1));
                        so5Var.e.setVisibility(8);
                        ux3 ux3Var = c66Var.f2;
                        x8b x8bVar = so5Var.d;
                        if (ux3Var != null) {
                            x8bVar.setText(qo6.M0(2131750649, null));
                        } else {
                            x8bVar.setText(qo6.M0(2131747792, null));
                        }
                        so5Var.setAnimateLayoutChange(true);
                        view2 = so5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new yn9(view2);
            }
            view = new dp5(context, 1, 0, c66Var.f2 != null);
        } else {
            view = new wb((byte) 17, context, this);
        }
        view2 = view;
        return new yn9(view2);
    }
}
