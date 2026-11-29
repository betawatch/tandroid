// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y69 extends t99 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ c79 d;

    public y69(c79 c79Var, Context context) {
        this.d = c79Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 3 || i == 2;
    }

    @Override // aa9
    public final int b() {
        c79 c79Var = this.d;
        return c79Var.f + (c79Var.e < 0 ? c79Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        c79 c79Var = this.d;
        if (i == c79Var.c) {
            return 2;
        }
        if (i == c79Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        xb0 xb0Var = (xb0) xa9Var.a;
        c79 c79Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c79Var.getMediaDataController().h.get(i - c79Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) c79Var).currentAccount;
        boolean contains = str.contains(iu6.d0(i2).S());
        i3 = ((e) c79Var).currentAccount;
        xb0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        qm5 qm5Var;
        View view;
        c79 c79Var = this.d;
        Context context = this.c;
        if (i == 0) {
            qm5Var = ((e) c79Var).parentLayout;
            vtb vtbVar = new vtb(context, qm5Var, 2);
            vtbVar.setImportantForAccessibility(4);
            vtbVar.x = c79Var;
            view = vtbVar;
        } else if (i == 2) {
            job jobVar = new job(context);
            jobVar.setText(nd6.M0(2131751285, null));
            view = jobVar;
        } else if (i == 3) {
            b79 b79Var = new b79(c79Var, context);
            b79Var.a(false);
            view = b79Var;
        } else if (i != 4) {
            view = new xb0(context, true, true);
        } else {
            View w72Var = new w72(context, (byte) 22);
            w72Var.setTag(-33024);
            view = w72Var;
        }
        return new e99(view);
    }
}
