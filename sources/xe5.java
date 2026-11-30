// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xe5 extends qa9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ ze5 f;

    public xe5(ze5 ze5Var, Context context) {
        this.f = ze5Var;
        this.c = context;
    }

    @Override // xa9
    public final void A(ub9 ub9Var) {
        if (ub9Var.f == 2) {
            ((df5) ub9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.R;
    }

    @Override // xa9
    public final int b() {
        return this.e.size();
    }

    @Override // xa9
    public final int d(int i) {
        return ((we5) this.e.get(i)).a;
    }

    @Override // xa9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new we5(0, true));
        ze5 ze5Var = this.f;
        if (ze5Var.Q == 5) {
            arrayList.add(new we5(6, true));
            arrayList.add(new we5(xd6.M0(2131750540, null)));
        } else {
            arrayList.add(new we5(4, true));
            arrayList.add(new we5(xd6.M0(2131749201, null)));
        }
        if (ze5Var.U != null) {
            arrayList.add(new we5(1, true));
            arrayList.add(new we5(3, true));
            arrayList.add(new we5(0, true));
        }
        if (ze5Var.L.size() > 0) {
            arrayList.add(new we5(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < ze5Var.L.size(); i++) {
                arrayList.add(new we5(2, true));
            }
            arrayList.add(new we5(7, true));
        }
        super.f();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        ArrayList arrayList = this.e;
        ze5 ze5Var = this.f;
        switch (i2) {
            case 1:
                oh5 oh5Var = (oh5) view;
                if (ze5Var.U != null && i == 1) {
                    oh5Var.setText(xd6.M0(2131753946, null));
                    break;
                } else {
                    oh5Var.setText(xd6.G(ze5Var.L.size(), "Members", new Object[0]));
                    break;
                }
            case 2:
                df5 df5Var = (df5) view;
                df5Var.d(ze5Var.getMessagesController().X1((Long) ze5Var.L.get(i - this.d)), null, null);
                df5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((oqb) view).b(ze5Var.U, false);
                break;
            case 4:
                pob pobVar = (pob) view;
                int i3 = ze5Var.X;
                String M0 = i3 == 0 ? xd6.M0(2131747158, null) : xd6.c0(i3);
                String M02 = xd6.M0(2131753835, null);
                z = ((e) ze5Var).fragmentBeginToShow;
                pobVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((fpb) view).setText(((we5) arrayList.get(i)).c);
                break;
            case 6:
                pob pobVar2 = (pob) view;
                pobVar2.n(R.drawable.msg_topics, xd6.M0(2131752239, null), true);
                pobVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new kga(context, (jl9) null);
        } else if (i == 1) {
            oh5 oh5Var = new oh5(context);
            oh5Var.setHeight(46);
            view = oh5Var;
        } else if (i == 2) {
            view = new df5(context, 0, 3, false);
        } else if (i == 4) {
            view = new pob(context);
        } else if (i == 5) {
            view = new fpb(context);
        } else if (i == 6) {
            view = new pob(23, this.f.getResourceProvider(), context, false, true);
        } else if (i != 7) {
            view = new oqb(context);
        } else {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        }
        return new ba9(view);
    }
}
