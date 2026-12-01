// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vf5 extends tb9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ xf5 f;

    public vf5(xf5 xf5Var, Context context) {
        this.f = xf5Var;
        this.c = context;
    }

    @Override // cc9
    public final void A(zc9 zc9Var) {
        if (zc9Var.f == 2) {
            ((ag5) zc9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.R;
    }

    @Override // cc9
    public final int b() {
        return this.e.size();
    }

    @Override // cc9
    public final int d(int i) {
        return ((uf5) this.e.get(i)).a;
    }

    @Override // cc9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new uf5(0, true));
        xf5 xf5Var = this.f;
        if (xf5Var.Q == 5) {
            arrayList.add(new uf5(6, true));
            arrayList.add(new uf5(ue6.M0(2131750540, null)));
        } else {
            arrayList.add(new uf5(4, true));
            arrayList.add(new uf5(ue6.M0(2131749201, null)));
        }
        if (xf5Var.U != null) {
            arrayList.add(new uf5(1, true));
            arrayList.add(new uf5(3, true));
            arrayList.add(new uf5(0, true));
        }
        if (xf5Var.L.size() > 0) {
            arrayList.add(new uf5(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < xf5Var.L.size(); i++) {
                arrayList.add(new uf5(2, true));
            }
            arrayList.add(new uf5(7, true));
        }
        super.f();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        ArrayList arrayList = this.e;
        xf5 xf5Var = this.f;
        switch (i2) {
            case 1:
                li5 li5Var = (li5) view;
                if (xf5Var.U != null && i == 1) {
                    li5Var.setText(ue6.M0(2131753946, null));
                    break;
                } else {
                    li5Var.setText(ue6.G(xf5Var.L.size(), "Members", new Object[0]));
                    break;
                }
            case 2:
                ag5 ag5Var = (ag5) view;
                ag5Var.d(xf5Var.getMessagesController().X1((Long) xf5Var.L.get(i - this.d)), null, null);
                ag5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((vrb) view).b(xf5Var.U, false);
                break;
            case 4:
                xpb xpbVar = (xpb) view;
                int i3 = xf5Var.X;
                String M0 = i3 == 0 ? ue6.M0(2131747156, null) : ue6.c0(i3);
                String M02 = ue6.M0(2131753835, null);
                z = ((e) xf5Var).fragmentBeginToShow;
                xpbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((nqb) view).setText(((uf5) arrayList.get(i)).c);
                break;
            case 6:
                xpb xpbVar2 = (xpb) view;
                xpbVar2.n(R.drawable.msg_topics, ue6.M0(2131752239, null), true);
                xpbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new pha(context, (nm9) null);
        } else if (i == 1) {
            li5 li5Var = new li5(context);
            li5Var.setHeight(46);
            view = li5Var;
        } else if (i == 2) {
            view = new ag5(context, 0, 3, false);
        } else if (i == 4) {
            view = new xpb(context);
        } else if (i == 5) {
            view = new nqb(context);
        } else if (i == 6) {
            view = new xpb(23, this.f.getResourceProvider(), context, false, true);
        } else if (i != 7) {
            view = new vrb(context);
        } else {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        }
        return new eb9(view);
    }
}
