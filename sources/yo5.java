// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yo5 extends no9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ ap5 f;

    public yo5(ap5 ap5Var, Context context) {
        this.f = ap5Var;
        this.c = context;
    }

    @Override // to9
    public final void A(pp9 pp9Var) {
        if (pp9Var.f == 2) {
            ((dp5) pp9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.S;
    }

    @Override // to9
    public final int b() {
        return this.e.size();
    }

    @Override // to9
    public final int d(int i) {
        return ((xo5) this.e.get(i)).a;
    }

    @Override // to9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new xo5(7, true));
        arrayList.add(new xo5(0, true));
        ap5 ap5Var = this.f;
        if (ap5Var.R == 5) {
            arrayList.add(new xo5(6, true));
            arrayList.add(new xo5(5, qo6.M0(2131750506, null)));
        } else {
            arrayList.add(new xo5(4, true));
            arrayList.add(new xo5(5, qo6.M0(2131749097, null)));
        }
        if (ap5Var.V != null) {
            arrayList.add(new xo5(1, qo6.M0(2131753914, null)));
            arrayList.add(new xo5(3, true));
            arrayList.add(new xo5(0, true));
        }
        if (ap5Var.M.size() > 0) {
            arrayList.add(new xo5(1, qo6.G(ap5Var.M.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < ap5Var.M.size(); i++) {
                arrayList.add(new xo5(2, true));
            }
        }
        super.f();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        ArrayList arrayList = this.e;
        ap5 ap5Var = this.f;
        switch (i2) {
            case 1:
                ((or5) view).setText(((xo5) arrayList.get(i)).c);
                break;
            case 2:
                dp5 dp5Var = (dp5) view;
                dp5Var.d(ap5Var.getMessagesController().b2((Long) ap5Var.M.get(i - this.d)), null, null);
                dp5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((fqd) view).b(ap5Var.V, false);
                break;
            case 4:
                hod hodVar = (hod) view;
                int i3 = ap5Var.Y;
                String M0 = i3 == 0 ? qo6.M0(2131747004, null) : qo6.c0(i3);
                String M02 = qo6.M0(2131753804, null);
                z = ((e) ap5Var).fragmentBeginToShow;
                hodVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((xod) view).setText(((xo5) arrayList.get(i)).c);
                break;
            case 6:
                hod hodVar2 = (hod) view;
                hodVar2.n(R.drawable.msg_topics, qo6.M0(2131752206, null), true);
                hodVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new iva(context, (de9) null);
        } else if (i == 1) {
            or5 or5Var = new or5(context);
            or5Var.setHeight(46);
            view = or5Var;
        } else if (i == 2) {
            view = new dp5(context, 0, 3, false);
        } else if (i == 4) {
            view = new hod(context);
        } else if (i != 5) {
            ap5 ap5Var = this.f;
            if (i == 6) {
                view = new hod(23, ap5Var.getResourceProvider(), this.c, false, true);
            } else {
                if (i == 7) {
                    an.F2(ap5Var.s);
                    yn9 yn9Var = new yn9(ap5Var.s);
                    yn9Var.q(false);
                    return yn9Var;
                }
                view = new fqd(context);
            }
        } else {
            view = new xod(context);
        }
        return new yn9(view);
    }
}
