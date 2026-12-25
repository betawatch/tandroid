// default package

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zo4 extends g76 {
    public final /* synthetic */ byte e = 0;
    public final Runnable f = new yo4(this, (byte) 0);
    public final /* synthetic */ Object g;

    public zo4(FiltersSetupActivity filtersSetupActivity) {
        this.g = filtersSetupActivity;
    }

    @Override // g76
    public final void a(RecyclerView recyclerView, vo9 vo9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, vo9Var);
                View view = vo9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(R.id.dragging, null);
                break;
            default:
                super.a(recyclerView, vo9Var);
                View view2 = vo9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                if (view2 instanceof aq4) {
                    ((aq4) view2).setDragging(false);
                    break;
                }
                break;
        }
    }

    @Override // g76
    public final int f(RecyclerView recyclerView, vo9 vo9Var) {
        switch (this.e) {
            case 0:
                ap4 ap4Var = (ap4) this.g;
                return (!cq7.w1(yuc.w0).S3() || (ap4Var.n && !(vo9Var.b() == 0 && ((vo4) ap4Var.h.get(0)).e && !yuc.h(yuc.w0).p()))) ? g76.m(12, 0) : g76.m(0, 0);
            default:
                return vo9Var.f != 2 ? g76.m(0, 0) : g76.m(3, 0);
        }
    }

    @Override // g76
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((ap4) this.g).n;
            default:
                return true;
        }
    }

    @Override // g76
    public final boolean o(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2) {
        ip7 ip7Var;
        ip7 ip7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (!cq7.w1(yuc.w0).S3() || ((vo9Var.b() != 0 && vo9Var2.b() != 0) || yuc.h(yuc.w0).p())) {
                    ra2 ra2Var = ((ap4) obj).M;
                    int b2 = vo9Var.b();
                    int b3 = vo9Var2.b();
                    ap4 ap4Var = (ap4) ra2Var.e;
                    ArrayList arrayList = ap4Var.h;
                    SparseIntArray sparseIntArray = ap4Var.p0;
                    int size = arrayList.size();
                    if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                        ArrayList V0 = cq7.w1(yuc.w0).V0();
                        ip7 ip7Var3 = (ip7) V0.get(b2);
                        ip7 ip7Var4 = (ip7) V0.get(b3);
                        int i = ip7Var3.f;
                        ip7Var3.f = ip7Var4.f;
                        ip7Var4.f = i;
                        V0.set(b2, ip7Var4);
                        V0.set(b3, ip7Var3);
                        vo4 vo4Var = (vo4) arrayList.get(b2);
                        vo4 vo4Var2 = (vo4) arrayList.get(b3);
                        int i2 = vo4Var.a;
                        vo4Var.a = vo4Var2.a;
                        vo4Var2.a = i2;
                        int i3 = sparseIntArray.get(b2);
                        sparseIntArray.put(b2, sparseIntArray.get(b3));
                        sparseIntArray.put(b3, i3);
                        ap4Var.N.m(vo4Var2.a, vo4Var.a);
                        int i4 = ap4Var.O;
                        if (i4 == b2) {
                            ap4Var.O = b3;
                            ap4Var.P = vo4Var.a;
                        } else if (i4 == b3) {
                            ap4Var.O = b2;
                            ap4Var.P = vo4Var2.a;
                        }
                        int i5 = ap4Var.v0;
                        if (i5 == b2) {
                            ap4Var.v0 = b3;
                            ap4Var.w0 = vo4Var.a;
                        } else if (i5 == b3) {
                            ap4Var.v0 = b2;
                            ap4Var.w0 = vo4Var2.a;
                        }
                        arrayList.set(b2, vo4Var2);
                        arrayList.set(b3, vo4Var);
                        ap4Var.o();
                        ap4Var.H = true;
                        ap4Var.J.setItemAnimator(ap4Var.x0);
                        ra2Var.j(b2, b3);
                    }
                    break;
                }
                break;
            default:
                if (vo9Var.f == vo9Var2.f) {
                    eq4 eq4Var = ((FiltersSetupActivity) obj).b;
                    int b4 = vo9Var.b();
                    int b5 = vo9Var2.b();
                    FiltersSetupActivity filtersSetupActivity = eq4Var.e;
                    int i6 = filtersSetupActivity.r;
                    ArrayList arrayList2 = filtersSetupActivity.n;
                    if (b4 >= i6 && b5 >= i6) {
                        cq4 cq4Var = (cq4) arrayList2.get(b4);
                        cq4 cq4Var2 = (cq4) arrayList2.get(b5);
                        if (cq4Var != null && cq4Var2 != null && (ip7Var = cq4Var.d) != null && (ip7Var2 = cq4Var2.d) != null) {
                            int i7 = ip7Var.f;
                            ip7Var.f = ip7Var2.f;
                            ip7Var2.f = i7;
                            ArrayList arrayList3 = filtersSetupActivity.getMessagesController().L0;
                            try {
                                arrayList3.set(b4 - filtersSetupActivity.r, cq4Var2.d);
                                arrayList3.set(b5 - filtersSetupActivity.r, cq4Var.d);
                            } catch (Exception unused) {
                            }
                            filtersSetupActivity.e = true;
                            filtersSetupActivity.n0(true);
                        }
                    }
                    break;
                }
                break;
        }
        return true;
    }

    @Override // g76
    public final void p(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                break;
            default:
                super.p(recyclerView, vo9Var, vo9Var2, i, i2, i3);
                break;
        }
    }

    @Override // g76
    public final void q(vo9 vo9Var, int i) {
        byte b = this.e;
        Object obj = this.g;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                yo4 yo4Var = (yo4) runnable;
                ap4 ap4Var = (ap4) obj;
                if (i != 0) {
                    ap4Var.J.P0(false);
                    vo9Var.a.setPressed(true);
                    f8c.h(ap4Var.g0, ap4Var.a, vo9Var.a);
                } else {
                    cn.r(yo4Var);
                    cn.h3(yo4Var, 320L);
                }
                if (vo9Var != null) {
                    vo9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            default:
                yo4 yo4Var2 = (yo4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.P0(false);
                    vo9Var.a.setPressed(true);
                } else {
                    cn.r(yo4Var2);
                    cn.h3(yo4Var2, 320L);
                }
                if (vo9Var != null) {
                    View view = vo9Var.a;
                    view.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    if (view instanceof aq4) {
                        ((aq4) view).setDragging(i == 2);
                        break;
                    }
                }
                break;
        }
    }

    @Override // g76
    public final void r(vo9 vo9Var) {
        byte b = this.e;
    }

    public zo4(ap4 ap4Var) {
        this.g = ap4Var;
    }

    private final void v(vo9 vo9Var) {
    }

    private final void w(vo9 vo9Var) {
    }

    private final void u(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2, int i, int i2, int i3) {
    }
}
