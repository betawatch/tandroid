// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wf5 extends sb9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ yf5 f;

    public wf5(yf5 yf5Var, Context context) {
        this.f = yf5Var;
        this.c = context;
    }

    @Override // bc9
    public final void A(yc9 yc9Var) {
        if (yc9Var.f == 2) {
            ((bg5) yc9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.R;
    }

    @Override // bc9
    public final int b() {
        return this.e.size();
    }

    @Override // bc9
    public final int d(int i) {
        return ((vf5) this.e.get(i)).a;
    }

    @Override // bc9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new vf5(0, true));
        yf5 yf5Var = this.f;
        if (yf5Var.Q == 5) {
            arrayList.add(new vf5(6, true));
            arrayList.add(new vf5(ve6.M0(2131750540, null)));
        } else {
            arrayList.add(new vf5(4, true));
            arrayList.add(new vf5(ve6.M0(2131749201, null)));
        }
        if (yf5Var.U != null) {
            arrayList.add(new vf5(1, true));
            arrayList.add(new vf5(3, true));
            arrayList.add(new vf5(0, true));
        }
        if (yf5Var.L.size() > 0) {
            arrayList.add(new vf5(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < yf5Var.L.size(); i++) {
                arrayList.add(new vf5(2, true));
            }
            arrayList.add(new vf5(7, true));
        }
        super.f();
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        ArrayList arrayList = this.e;
        yf5 yf5Var = this.f;
        switch (i2) {
            case 1:
                mi5 mi5Var = (mi5) view;
                if (yf5Var.U != null && i == 1) {
                    mi5Var.setText(ve6.M0(2131753946, null));
                    break;
                } else {
                    mi5Var.setText(ve6.G(yf5Var.L.size(), "Members", new Object[0]));
                    break;
                }
            case 2:
                bg5 bg5Var = (bg5) view;
                bg5Var.d(yf5Var.getMessagesController().X1((Long) yf5Var.L.get(i - this.d)), null, null);
                bg5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((trb) view).b(yf5Var.U, false);
                break;
            case 4:
                vpb vpbVar = (vpb) view;
                int i3 = yf5Var.X;
                String M0 = i3 == 0 ? ve6.M0(2131747158, null) : ve6.c0(i3);
                String M02 = ve6.M0(2131753835, null);
                z = ((e) yf5Var).fragmentBeginToShow;
                vpbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((lqb) view).setText(((vf5) arrayList.get(i)).c);
                break;
            case 6:
                vpb vpbVar2 = (vpb) view;
                vpbVar2.n(R.drawable.msg_topics, ve6.M0(2131752239, null), true);
                vpbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new oha(context, (mm9) null);
        } else if (i == 1) {
            mi5 mi5Var = new mi5(context);
            mi5Var.setHeight(46);
            view = mi5Var;
        } else if (i == 2) {
            view = new bg5(context, 0, 3, false);
        } else if (i == 4) {
            view = new vpb(context);
        } else if (i == 5) {
            view = new lqb(context);
        } else if (i == 6) {
            view = new vpb(23, this.f.getResourceProvider(), context, false, true);
        } else if (i != 7) {
            view = new trb(context);
        } else {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        }
        return new db9(view);
    }
}
