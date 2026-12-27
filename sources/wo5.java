// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wo5 extends on9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ yo5 f;

    public wo5(yo5 yo5Var, Context context) {
        this.f = yo5Var;
        this.c = context;
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        if (qo9Var.f == 2) {
            ((bp5) qo9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.S;
    }

    @Override // un9
    public final int b() {
        return this.e.size();
    }

    @Override // un9
    public final int d(int i) {
        return ((vo5) this.e.get(i)).a;
    }

    @Override // un9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new vo5(7, true));
        arrayList.add(new vo5(0, true));
        yo5 yo5Var = this.f;
        if (yo5Var.R == 5) {
            arrayList.add(new vo5(6, true));
            arrayList.add(new vo5(5, oo6.M0(2131750506, null)));
        } else {
            arrayList.add(new vo5(4, true));
            arrayList.add(new vo5(5, oo6.M0(2131749097, null)));
        }
        if (yo5Var.V != null) {
            arrayList.add(new vo5(1, oo6.M0(2131753914, null)));
            arrayList.add(new vo5(3, true));
            arrayList.add(new vo5(0, true));
        }
        if (yo5Var.M.size() > 0) {
            arrayList.add(new vo5(1, oo6.G(yo5Var.M.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < yo5Var.M.size(); i++) {
                arrayList.add(new vo5(2, true));
            }
        }
        super.f();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        boolean z;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        ArrayList arrayList = this.e;
        yo5 yo5Var = this.f;
        switch (i2) {
            case 1:
                ((mr5) view).setText(((vo5) arrayList.get(i)).c);
                break;
            case 2:
                bp5 bp5Var = (bp5) view;
                bp5Var.d(yo5Var.getMessagesController().b2((Long) yo5Var.M.get(i - this.d)), null, null);
                bp5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((wod) view).b(yo5Var.V, false);
                break;
            case 4:
                ymd ymdVar = (ymd) view;
                int i3 = yo5Var.Y;
                String M0 = i3 == 0 ? oo6.M0(2131747004, null) : oo6.c0(i3);
                String M02 = oo6.M0(2131753804, null);
                z = ((e) yo5Var).fragmentBeginToShow;
                ymdVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((ond) view).setText(((vo5) arrayList.get(i)).c);
                break;
            case 6:
                ymd ymdVar2 = (ymd) view;
                ymdVar2.n(R.drawable.msg_topics, oo6.M0(2131752206, null), true);
                ymdVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new iua(context, (dd9) null);
        } else if (i == 1) {
            mr5 mr5Var = new mr5(context);
            mr5Var.setHeight(46);
            view = mr5Var;
        } else if (i == 2) {
            view = new bp5(context, 0, 3, false);
        } else if (i == 4) {
            view = new ymd(context);
        } else if (i != 5) {
            yo5 yo5Var = this.f;
            if (i == 6) {
                view = new ymd(23, yo5Var.getResourceProvider(), this.c, false, true);
            } else {
                if (i == 7) {
                    an.F2(yo5Var.s);
                    zm9 zm9Var = new zm9(yo5Var.s);
                    zm9Var.q(false);
                    return zm9Var;
                }
                view = new wod(context);
            }
        } else {
            view = new ond(context);
        }
        return new zm9(view);
    }
}
