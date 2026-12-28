// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yi1 extends jf9 {
    public final /* synthetic */ byte c;
    public int d;
    public final Context e;
    public final Object f;
    public final /* synthetic */ Object h;

    public yi1(nj5 nj5Var, Context context) {
        this.c = (byte) 1;
        this.h = nj5Var;
        this.f = new ArrayList();
        this.e = context;
    }

    @Override // of9
    public final void A(kg9 kg9Var) {
        switch (this.c) {
            case 1:
                if (kg9Var.f == 2) {
                    ((qj5) kg9Var.a).a.getImageReceiver().c();
                    break;
                }
                break;
        }
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                break;
            default:
                int i = kg9Var.f;
                if (i != 3 && i != 4) {
                    if (i != 6 || !((nj5) this.h).S) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // of9
    public final int b() {
        switch (this.c) {
            case 0:
                l01 l01Var = gj7.w1(this.d).K3;
                if (l01Var == null) {
                    return 0;
                }
                return ((ArrayList) l01Var.d).size();
            default:
                return ((ArrayList) this.f).size();
        }
    }

    @Override // of9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return ((lj5) ((ArrayList) this.f).get(i)).a;
            default:
                return super.d(i);
        }
    }

    @Override // of9
    public final void f() {
        switch (this.c) {
            case 1:
                ArrayList arrayList = (ArrayList) this.f;
                arrayList.clear();
                arrayList.add(new lj5(7, true));
                arrayList.add(new lj5(0, true));
                nj5 nj5Var = (nj5) this.h;
                if (nj5Var.R == 5) {
                    arrayList.add(new lj5(6, true));
                    arrayList.add(new lj5(5, ki6.M0(2131750506, null)));
                } else {
                    arrayList.add(new lj5(4, true));
                    arrayList.add(new lj5(5, ki6.M0(2131749097, null)));
                }
                if (nj5Var.V != null) {
                    arrayList.add(new lj5(1, ki6.M0(2131753914, null)));
                    arrayList.add(new lj5(3, true));
                    arrayList.add(new lj5(0, true));
                }
                if (nj5Var.M.size() > 0) {
                    arrayList.add(new lj5(1, ki6.G(nj5Var.M.size(), "Members", new Object[0])));
                    this.d = arrayList.size();
                    for (int i = 0; i < nj5Var.M.size(); i++) {
                        arrayList.add(new lj5(2, true));
                    }
                }
                super.f();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.h;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                zi1 zi1Var = (zi1) kg9Var.a;
                cke.h(aje.X5, (wie) obj2, zi1Var);
                boolean z2 = i == ((aj1) obj).e;
                zi1Var.s = z2;
                zi1Var.w.g(z2, true);
                zi1Var.invalidate();
                l01 l01Var = gj7.w1(this.d).K3;
                if (l01Var != null) {
                    ArrayList arrayList = (ArrayList) l01Var.d;
                    if (i >= 0 && i < arrayList.size()) {
                        zi1Var.a((xi7) arrayList.get(i));
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj2;
                nj5 nj5Var = (nj5) obj;
                int i2 = kg9Var.f;
                View view = kg9Var.a;
                switch (i2) {
                    case 1:
                        ((zl5) view).setText(((lj5) arrayList2.get(i)).c);
                        break;
                    case 2:
                        qj5 qj5Var = (qj5) view;
                        qj5Var.d(nj5Var.getMessagesController().b2((Long) nj5Var.M.get(i - this.d)), null, null);
                        qj5Var.setDrawDivider(i != arrayList2.size() - 1);
                        break;
                    case 3:
                        ((rhe) view).b(nj5Var.V, false);
                        break;
                    case 4:
                        tfe tfeVar = (tfe) view;
                        int i3 = nj5Var.Y;
                        String M0 = i3 == 0 ? ki6.M0(2131747004, null) : ki6.c0(i3);
                        String M02 = ki6.M0(2131753804, null);
                        z = ((e) nj5Var).fragmentBeginToShow;
                        tfeVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                        break;
                    case 5:
                        ((jge) view).setText(((lj5) arrayList2.get(i)).c);
                        break;
                    case 6:
                        tfe tfeVar2 = (tfe) view;
                        tfeVar2.n(R.drawable.msg_topics, ki6.M0(2131752206, null), true);
                        tfeVar2.getCheckBox().setAlpha(0.75f);
                        break;
                }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        byte b = this.c;
        Context context = this.e;
        Object obj = this.h;
        switch (b) {
            case 0:
                return new ue9(new zi1((aj1) obj, (Activity) context));
            default:
                nj5 nj5Var = (nj5) obj;
                if (i == 0) {
                    view = new yka(context, (g59) null);
                } else if (i == 1) {
                    zl5 zl5Var = new zl5(context);
                    zl5Var.setHeight(46);
                    view = zl5Var;
                } else if (i == 2) {
                    view = new qj5(context, 0, 3, false);
                } else if (i == 4) {
                    view = new tfe(context);
                } else if (i == 5) {
                    view = new jge(context);
                } else if (i == 6) {
                    view = new tfe(23, nj5Var.getResourceProvider(), this.e, false, true);
                } else {
                    if (i == 7) {
                        nm.F2(nj5Var.s);
                        ue9 ue9Var = new ue9(nj5Var.s);
                        ue9Var.q(false);
                        return ue9Var;
                    }
                    view = new rhe(context);
                }
                return new ue9(view);
        }
    }

    public yi1(aj1 aj1Var, Activity activity, wie wieVar, int i) {
        this.c = (byte) 0;
        this.h = aj1Var;
        this.e = activity;
        this.f = wieVar;
        this.d = i;
    }
}
