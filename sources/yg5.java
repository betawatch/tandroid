// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yg5 extends sd9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ ah5 f;

    public yg5(ah5 ah5Var, Context context) {
        this.f = ah5Var;
        this.c = context;
    }

    @Override // yd9
    public final void A(ue9 ue9Var) {
        if (ue9Var.f == 2) {
            ((dh5) ue9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.R;
    }

    @Override // yd9
    public final int b() {
        return this.e.size();
    }

    @Override // yd9
    public final int d(int i) {
        return ((xg5) this.e.get(i)).a;
    }

    @Override // yd9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new xg5(0, true));
        ah5 ah5Var = this.f;
        if (ah5Var.Q == 5) {
            arrayList.add(new xg5(6, true));
            arrayList.add(new xg5(ag6.M0(2131750540, null)));
        } else {
            arrayList.add(new xg5(4, true));
            arrayList.add(new xg5(ag6.M0(2131749201, null)));
        }
        if (ah5Var.U != null) {
            arrayList.add(new xg5(1, true));
            arrayList.add(new xg5(3, true));
            arrayList.add(new xg5(0, true));
        }
        if (ah5Var.L.size() > 0) {
            arrayList.add(new xg5(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < ah5Var.L.size(); i++) {
                arrayList.add(new xg5(2, true));
            }
            arrayList.add(new xg5(7, true));
        }
        super.f();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        ArrayList arrayList = this.e;
        ah5 ah5Var = this.f;
        switch (i2) {
            case 1:
                pj5 pj5Var = (pj5) view;
                if (ah5Var.U != null && i == 1) {
                    pj5Var.setText(ag6.M0(2131753946, null));
                    break;
                } else {
                    pj5Var.setText(ag6.G(ah5Var.L.size(), "Members", new Object[0]));
                    break;
                }
            case 2:
                dh5 dh5Var = (dh5) view;
                dh5Var.d(ah5Var.getMessagesController().X1((Long) ah5Var.L.get(i - this.d)), null, null);
                dh5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((bub) view).b(ah5Var.U, false);
                break;
            case 4:
                dsb dsbVar = (dsb) view;
                int i3 = ah5Var.X;
                String M0 = i3 == 0 ? ag6.M0(2131747113, null) : ag6.c0(i3);
                String M02 = ag6.M0(2131753835, null);
                z = ((e) ah5Var).fragmentBeginToShow;
                dsbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((tsb) view).setText(((xg5) arrayList.get(i)).c);
                break;
            case 6:
                dsb dsbVar2 = (dsb) view;
                dsbVar2.n(R.drawable.msg_topics, ag6.M0(2131752239, null), true);
                dsbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new mja(context, (io9) null);
        } else if (i == 1) {
            pj5 pj5Var = new pj5(context);
            pj5Var.setHeight(46);
            view = pj5Var;
        } else if (i == 2) {
            view = new dh5(context, 0, 3, false);
        } else if (i == 4) {
            view = new dsb(context);
        } else if (i == 5) {
            view = new tsb(context);
        } else if (i == 6) {
            view = new dsb(23, this.f.getResourceProvider(), context, false, true);
        } else if (i != 7) {
            view = new bub(context);
        } else {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        }
        return new dd9(view);
    }
}
