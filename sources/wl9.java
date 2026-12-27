// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wl9 extends no9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ am9 d;

    public wl9(am9 am9Var, Context context) {
        this.d = am9Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 3 || i == 2;
    }

    @Override // to9
    public final int b() {
        am9 am9Var = this.d;
        return am9Var.f + (am9Var.e < 0 ? am9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        am9 am9Var = this.d;
        if (i == am9Var.c) {
            return 2;
        }
        if (i == am9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        pd0 pd0Var = (pd0) pp9Var.a;
        am9 am9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) am9Var.getMediaDataController().h.get(i - am9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) am9Var).currentAccount;
        boolean contains = str.contains(q57.e0(i2).T());
        i3 = ((e) am9Var).currentAccount;
        pd0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        yw5 yw5Var;
        View view;
        am9 am9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            yw5Var = ((e) am9Var).parentLayout;
            oud oudVar = new oud(context, yw5Var, 2);
            oudVar.setImportantForAccessibility(4);
            oudVar.y = am9Var;
            view = oudVar;
        } else if (i == 2) {
            xod xodVar = new xod(context);
            xodVar.setText(qo6.M0(2131751275, null));
            view = xodVar;
        } else if (i == 3) {
            zl9 zl9Var = new zl9(am9Var, context);
            zl9Var.a(false);
            view = zl9Var;
        } else if (i != 4) {
            view = new pd0(context, true, true);
        } else {
            View ga2Var = new ga2(context, (byte) 22);
            ga2Var.setTag(-33024);
            view = ga2Var;
        }
        return new yn9(view);
    }
}
