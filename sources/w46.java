// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w46 extends an9 {
    public final /* synthetic */ c56 c;

    public w46(c56 c56Var) {
        this.c = c56Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        c56 c56Var = this.c;
        if (c56Var.f2 == null) {
            return (TLObject) c56Var.X1.get(i - c56Var.R1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) c56Var.g2.get(i - c56Var.R1);
        boolean D = gl3.D(dialog.id);
        int i2 = c56Var.a;
        return D ? ep7.s1(i2).X1(Long.valueOf(dialog.id)) : ep7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // gn9
    public final int b() {
        return this.c.V1;
    }

    @Override // gn9
    public final int d(int i) {
        c56 c56Var = this.c;
        if (i == c56Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= c56Var.R1 && i < c56Var.S1) {
            return 3;
        }
        if (i == c56Var.U1) {
            return 4;
        }
        return i == c56Var.T1 ? 5 : 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            fo5 fo5Var = (fo5) view;
            TLObject E = E(i);
            Object object = fo5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            c56 c56Var = this.c;
            fo5Var.e(E, null, null, i != c56Var.S1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                cu6 cu6Var = c56Var.M1;
                if (cu6Var == null || cu6Var.h(j2) < 0) {
                    fo5Var.c(c56Var.Y1.h(j2) >= 0, j == j2);
                    fo5Var.setCheckBoxEnabled(true);
                } else {
                    fo5Var.c(true, false);
                    fo5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            c56 c56Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        lv6 lv6Var = new lv6(context, null);
                        lv6Var.b(R.drawable.msg_link, 7, on6.M0(2131742908, null), true);
                        int i3 = j6c.h5;
                        lv6Var.a(i3, i3);
                        view2 = lv6Var;
                    } else {
                        un5 un5Var = new un5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        un5Var.setLayoutParams(new on9(-1, -1));
                        un5Var.e.setVisibility(8);
                        b04 b04Var = c56Var.f2;
                        h7b h7bVar = un5Var.d;
                        if (b04Var != null) {
                            h7bVar.setText(on6.M0(2131750685, null));
                        } else {
                            h7bVar.setText(on6.M0(2131747833, null));
                        }
                        un5Var.setAnimateLayoutChange(true);
                        view2 = un5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new lm9(view2);
            }
            view = new fo5(context, 1, 0, c56Var.f2 != null);
        } else {
            view = new wb((byte) 17, context, this);
        }
        view2 = view;
        return new lm9(view2);
    }
}
