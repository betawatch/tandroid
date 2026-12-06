// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ye2 extends ie9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ze2 d;

    public ye2(ze2 ze2Var, Context context) {
        this.d = ze2Var;
        this.c = context;
    }

    @Override // ie9
    public final int b() {
        ze2 ze2Var = this.d;
        return (!ze2Var.d.isEmpty() ? ze2Var.n.size() + 1 : 0) + 2;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2;
        View view = ef9Var.a;
        int d = d(i);
        ze2 ze2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((vj5) view).setText(fg6.M0(2131747497, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ze2Var.n.get(i - 3);
                    boolean contains = ze2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ze2Var).currentAccount;
                    ((ac0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        atb atbVar = (atb) view;
        qwb.X(atbVar.getTextView(), svb.B6, null);
        int i3 = ze2Var.s;
        if (i3 == 1) {
            atbVar.setText(fg6.M0(2131751105, null));
        } else if (i3 == 0) {
            atbVar.setText(fg6.M0(2131751117, null));
        } else if (i3 == 2) {
            atbVar.setText(fg6.M0(2131751387, null));
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new md9(new atb(context));
        }
        if (i == 1) {
            return new md9(new vj5(context, 23));
        }
        if (i != 3) {
            return new md9(new ac0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        ze2 ze2Var = this.d;
        ul.D2(ze2Var.r);
        frameLayout.addView(ze2Var.r);
        frameLayout.setLayoutParams(new qe9(-1, -2));
        return new md9(frameLayout);
    }
}
