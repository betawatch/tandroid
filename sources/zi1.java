// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zi1 extends bh9 {
    public final /* synthetic */ byte c;
    public int d;
    public final Context e;
    public final Object f;
    public final /* synthetic */ Object h;

    public zi1(pj5 pj5Var, Context context) {
        this.c = (byte) 1;
        this.h = pj5Var;
        this.f = new ArrayList();
        this.e = context;
    }

    @Override // gh9
    public final void A(ci9 ci9Var) {
        switch (this.c) {
            case 1:
                if (ci9Var.f == 2) {
                    ((sj5) ci9Var.a).a.getImageReceiver().c();
                    break;
                }
                break;
        }
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                break;
            default:
                int i = ci9Var.f;
                if (i != 3 && i != 4) {
                    if (i != 6 || !((pj5) this.h).S) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // gh9
    public final int b() {
        switch (this.c) {
            case 0:
                l01 l01Var = mk7.w1(this.d).K3;
                if (l01Var == null) {
                    return 0;
                }
                return ((ArrayList) l01Var.d).size();
            default:
                return ((ArrayList) this.f).size();
        }
    }

    @Override // gh9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return ((nj5) ((ArrayList) this.f).get(i)).a;
            default:
                return super.d(i);
        }
    }

    @Override // gh9
    public final void f() {
        switch (this.c) {
            case 1:
                ArrayList arrayList = (ArrayList) this.f;
                arrayList.clear();
                arrayList.add(new nj5(7, true));
                arrayList.add(new nj5(0, true));
                pj5 pj5Var = (pj5) this.h;
                if (pj5Var.R == 5) {
                    arrayList.add(new nj5(6, true));
                    arrayList.add(new nj5(5, fj6.M0(2131750506, null)));
                } else {
                    arrayList.add(new nj5(4, true));
                    arrayList.add(new nj5(5, fj6.M0(2131749097, null)));
                }
                if (pj5Var.V != null) {
                    arrayList.add(new nj5(1, fj6.M0(2131753914, null)));
                    arrayList.add(new nj5(3, true));
                    arrayList.add(new nj5(0, true));
                }
                if (pj5Var.M.size() > 0) {
                    arrayList.add(new nj5(1, fj6.G(pj5Var.M.size(), "Members", new Object[0])));
                    this.d = arrayList.size();
                    for (int i = 0; i < pj5Var.M.size(); i++) {
                        arrayList.add(new nj5(2, true));
                    }
                }
                super.f();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.h;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                aj1 aj1Var = (aj1) ci9Var.a;
                ane.h(yle.X5, (ule) obj2, aj1Var);
                boolean z2 = i == ((bj1) obj).e;
                aj1Var.s = z2;
                aj1Var.w.g(z2, true);
                aj1Var.invalidate();
                l01 l01Var = mk7.w1(this.d).K3;
                if (l01Var != null) {
                    ArrayList arrayList = (ArrayList) l01Var.d;
                    if (i >= 0 && i < arrayList.size()) {
                        aj1Var.a((ck7) arrayList.get(i));
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj2;
                pj5 pj5Var = (pj5) obj;
                int i2 = ci9Var.f;
                View view = ci9Var.a;
                switch (i2) {
                    case 1:
                        ((bm5) view).setText(((nj5) arrayList2.get(i)).c);
                        break;
                    case 2:
                        sj5 sj5Var = (sj5) view;
                        sj5Var.d(pj5Var.getMessagesController().b2((Long) pj5Var.M.get(i - this.d)), null, null);
                        sj5Var.setDrawDivider(i != arrayList2.size() - 1);
                        break;
                    case 3:
                        ((nke) view).b(pj5Var.V, false);
                        break;
                    case 4:
                        pie pieVar = (pie) view;
                        int i3 = pj5Var.Y;
                        String M0 = i3 == 0 ? fj6.M0(2131746971, null) : fj6.c0(i3);
                        String M02 = fj6.M0(2131753804, null);
                        z = ((e) pj5Var).fragmentBeginToShow;
                        pieVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                        break;
                    case 5:
                        ((fje) view).setText(((nj5) arrayList2.get(i)).c);
                        break;
                    case 6:
                        pie pieVar2 = (pie) view;
                        pieVar2.n(R.drawable.msg_topics, fj6.M0(2131752206, null), true);
                        pieVar2.getCheckBox().setAlpha(0.75f);
                        break;
                }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        byte b = this.c;
        Context context = this.e;
        Object obj = this.h;
        switch (b) {
            case 0:
                return new mg9(new aj1((bj1) obj, (Activity) context));
            default:
                pj5 pj5Var = (pj5) obj;
                if (i == 0) {
                    view = new tma(context, (y69) null);
                } else if (i == 1) {
                    bm5 bm5Var = new bm5(context);
                    bm5Var.setHeight(46);
                    view = bm5Var;
                } else if (i == 2) {
                    view = new sj5(context, 0, 3, false);
                } else if (i == 4) {
                    view = new pie(context);
                } else if (i == 5) {
                    view = new fje(context);
                } else if (i == 6) {
                    view = new pie(23, pj5Var.getResourceProvider(), this.e, false, true);
                } else {
                    if (i == 7) {
                        nm.F2(pj5Var.s);
                        mg9 mg9Var = new mg9(pj5Var.s);
                        mg9Var.q(false);
                        return mg9Var;
                    }
                    view = new nke(context);
                }
                return new mg9(view);
        }
    }

    public zi1(bj1 bj1Var, Activity activity, ule uleVar, int i) {
        this.c = (byte) 0;
        this.h = bj1Var;
        this.e = activity;
        this.f = uleVar;
        this.d = i;
    }
}
