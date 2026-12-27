// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xk9 extends on9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ bl9 d;

    public xk9(bl9 bl9Var, Context context) {
        this.d = bl9Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 3 || i == 2;
    }

    @Override // un9
    public final int b() {
        bl9 bl9Var = this.d;
        return bl9Var.f + (bl9Var.e < 0 ? bl9Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        bl9 bl9Var = this.d;
        if (i == bl9Var.c) {
            return 2;
        }
        if (i == bl9Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        pd0 pd0Var = (pd0) qo9Var.a;
        bl9 bl9Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) bl9Var.getMediaDataController().h.get(i - bl9Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) bl9Var).currentAccount;
        boolean contains = str.contains(c57.e0(i2).T());
        i3 = ((e) bl9Var).currentAccount;
        pd0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        ww5 ww5Var;
        View view;
        bl9 bl9Var = this.d;
        Context context = this.c;
        if (i == 0) {
            ww5Var = ((e) bl9Var).parentLayout;
            ftd ftdVar = new ftd(context, ww5Var, 2);
            ftdVar.setImportantForAccessibility(4);
            ftdVar.y = bl9Var;
            view = ftdVar;
        } else if (i == 2) {
            ond ondVar = new ond(context);
            ondVar.setText(oo6.M0(2131751275, null));
            view = ondVar;
        } else if (i == 3) {
            al9 al9Var = new al9(bl9Var, context);
            al9Var.a(false);
            view = al9Var;
        } else if (i != 4) {
            view = new pd0(context, true, true);
        } else {
            View fa2Var = new fa2(context, (byte) 22);
            fa2Var.setTag(-33024);
            view = fa2Var;
        }
        return new zm9(view);
    }
}
