// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z89 extends sb9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ d99 d;

    public z89(d99 d99Var, Context context) {
        this.d = d99Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 3 || i == 2;
    }

    @Override // bc9
    public final int b() {
        d99 d99Var = this.d;
        return d99Var.f + (d99Var.e < 0 ? d99Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        d99 d99Var = this.d;
        if (i == d99Var.c) {
            return 2;
        }
        if (i == d99Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        hb0 hb0Var = (hb0) yc9Var.a;
        d99 d99Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) d99Var.getMediaDataController().h.get(i - d99Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) d99Var).currentAccount;
        boolean contains = str.contains(ov6.d0(i2).S());
        i3 = ((e) d99Var).currentAccount;
        hb0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        xn5 xn5Var;
        View view;
        d99 d99Var = this.d;
        Context context = this.c;
        if (i == 0) {
            xn5Var = ((e) d99Var).parentLayout;
            vvb vvbVar = new vvb(context, xn5Var, 2);
            vvbVar.setImportantForAccessibility(4);
            vvbVar.x = d99Var;
            view = vvbVar;
        } else if (i == 2) {
            lqb lqbVar = new lqb(context);
            lqbVar.setText(ve6.M0(2131751309, null));
            view = lqbVar;
        } else if (i == 3) {
            c99 c99Var = new c99(d99Var, context);
            c99Var.a(false);
            view = c99Var;
        } else if (i != 4) {
            view = new hb0(context, true, true);
        } else {
            View u72Var = new u72(context, (byte) 22);
            u72Var.setTag(-33024);
            view = u72Var;
        }
        return new db9(view);
    }
}
