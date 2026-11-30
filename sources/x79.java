// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x79 extends qa9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ b89 d;

    public x79(b89 b89Var, Context context) {
        this.d = b89Var;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 3 || i == 2;
    }

    @Override // xa9
    public final int b() {
        b89 b89Var = this.d;
        return b89Var.f + (b89Var.e < 0 ? b89Var.getMediaDataController().h.size() : 0) + 1;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        b89 b89Var = this.d;
        if (i == b89Var.c) {
            return 2;
        }
        if (i == b89Var.e) {
            return 3;
        }
        return i == b() - 1 ? 4 : 1;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2;
        int i3;
        if (d(i) != 1) {
            return;
        }
        xa0 xa0Var = (xa0) ub9Var.a;
        b89 b89Var = this.d;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) b89Var.getMediaDataController().h.get(i - b89Var.d);
        String str = tL_availableReaction.reaction;
        i2 = ((e) b89Var).currentAccount;
        boolean contains = str.contains(qu6.d0(i2).S());
        i3 = ((e) b89Var).currentAccount;
        xa0Var.a(tL_availableReaction, contains, i3);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        zm5 zm5Var;
        View view;
        b89 b89Var = this.d;
        Context context = this.c;
        if (i == 0) {
            zm5Var = ((e) b89Var).parentLayout;
            qub qubVar = new qub(context, zm5Var, 2);
            qubVar.setImportantForAccessibility(4);
            qubVar.x = b89Var;
            view = qubVar;
        } else if (i == 2) {
            fpb fpbVar = new fpb(context);
            fpbVar.setText(xd6.M0(2131751309, null));
            view = fpbVar;
        } else if (i == 3) {
            a89 a89Var = new a89(b89Var, context);
            a89Var.a(false);
            view = a89Var;
        } else if (i != 4) {
            view = new xa0(context, true, true);
        } else {
            View a72Var = new a72(context, (byte) 22);
            a72Var.setTag(-33024);
            view = a72Var;
        }
        return new ba9(view);
    }
}
