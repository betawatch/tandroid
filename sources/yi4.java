// default package

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yi4 extends ey5 {
    public final /* synthetic */ byte e = 1;
    public final Runnable f = new xx3(this, (byte) 29);
    public final /* synthetic */ Object g;

    public yi4(FiltersSetupActivity filtersSetupActivity) {
        this.g = filtersSetupActivity;
    }

    @Override // ey5
    public final void a(RecyclerView recyclerView, od9 od9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, od9Var);
                View view = od9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(R.id.dragging, null);
                break;
            default:
                super.a(recyclerView, od9Var);
                View view2 = od9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                if (view2 instanceof yj4) {
                    ((yj4) view2).setDragging(false);
                    break;
                }
                break;
        }
    }

    @Override // ey5
    public final int f(RecyclerView recyclerView, od9 od9Var) {
        switch (this.e) {
            case 0:
                zi4 zi4Var = (zi4) this.g;
                return (!yg7.s1(xgc.t0).L3() || (zi4Var.n && !(od9Var.b() == 0 && ((vi4) zi4Var.h.get(0)).e && !xgc.h(xgc.t0).p()))) ? ey5.m(12, 0) : ey5.m(0, 0);
            default:
                return od9Var.f != 2 ? ey5.m(0, 0) : ey5.m(3, 0);
        }
    }

    @Override // ey5
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((zi4) this.g).n;
            default:
                return true;
        }
    }

    @Override // ey5
    public final boolean o(RecyclerView recyclerView, od9 od9Var, od9 od9Var2) {
        eg7 eg7Var;
        eg7 eg7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (!yg7.s1(xgc.t0).L3() || ((od9Var.b() != 0 && od9Var2.b() != 0) || xgc.h(xgc.t0).p())) {
                    p30 p30Var = ((zi4) obj).J;
                    int b2 = od9Var.b();
                    int b3 = od9Var2.b();
                    zi4 zi4Var = (zi4) p30Var.e;
                    ArrayList arrayList = zi4Var.h;
                    SparseIntArray sparseIntArray = zi4Var.m0;
                    int size = arrayList.size();
                    if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                        ArrayList T0 = yg7.s1(xgc.t0).T0();
                        eg7 eg7Var3 = (eg7) T0.get(b2);
                        eg7 eg7Var4 = (eg7) T0.get(b3);
                        int i = eg7Var3.f;
                        eg7Var3.f = eg7Var4.f;
                        eg7Var4.f = i;
                        T0.set(b2, eg7Var4);
                        T0.set(b3, eg7Var3);
                        vi4 vi4Var = (vi4) arrayList.get(b2);
                        vi4 vi4Var2 = (vi4) arrayList.get(b3);
                        int i2 = vi4Var.a;
                        vi4Var.a = vi4Var2.a;
                        vi4Var2.a = i2;
                        int i3 = sparseIntArray.get(b2);
                        sparseIntArray.put(b2, sparseIntArray.get(b3));
                        sparseIntArray.put(b3, i3);
                        zi4Var.K.r(vi4Var2.a, vi4Var.a);
                        int i4 = zi4Var.L;
                        if (i4 == b2) {
                            zi4Var.L = b3;
                            zi4Var.M = vi4Var.a;
                        } else if (i4 == b3) {
                            zi4Var.L = b2;
                            zi4Var.M = vi4Var2.a;
                        }
                        int i5 = zi4Var.s0;
                        if (i5 == b2) {
                            zi4Var.s0 = b3;
                            zi4Var.t0 = vi4Var.a;
                        } else if (i5 == b3) {
                            zi4Var.s0 = b2;
                            zi4Var.t0 = vi4Var2.a;
                        }
                        arrayList.set(b2, vi4Var2);
                        arrayList.set(b3, vi4Var);
                        zi4Var.o();
                        zi4Var.E = true;
                        zi4Var.G.setItemAnimator(zi4Var.u0);
                        p30Var.j(b2, b3);
                    }
                    break;
                }
                break;
            default:
                if (od9Var.f == od9Var2.f) {
                    ck4 ck4Var = ((FiltersSetupActivity) obj).b;
                    int b4 = od9Var.b();
                    int b5 = od9Var2.b();
                    FiltersSetupActivity filtersSetupActivity = ck4Var.e;
                    int i6 = filtersSetupActivity.r;
                    ArrayList arrayList2 = filtersSetupActivity.n;
                    if (b4 >= i6 && b5 >= i6) {
                        ak4 ak4Var = (ak4) arrayList2.get(b4);
                        ak4 ak4Var2 = (ak4) arrayList2.get(b5);
                        if (ak4Var != null && ak4Var2 != null && (eg7Var = ak4Var.d) != null && (eg7Var2 = ak4Var2.d) != null) {
                            int i7 = eg7Var.f;
                            eg7Var.f = eg7Var2.f;
                            eg7Var2.f = i7;
                            ArrayList arrayList3 = filtersSetupActivity.getMessagesController().G0;
                            try {
                                arrayList3.set(b4 - filtersSetupActivity.r, ak4Var2.d);
                                arrayList3.set(b5 - filtersSetupActivity.r, ak4Var.d);
                            } catch (Exception unused) {
                            }
                            filtersSetupActivity.e = true;
                            filtersSetupActivity.g0(true);
                        }
                    }
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ey5
    public final void p(RecyclerView recyclerView, od9 od9Var, od9 od9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                break;
            default:
                super.p(recyclerView, od9Var, od9Var2, i, i2, i3);
                break;
        }
    }

    @Override // ey5
    public final void q(od9 od9Var, int i) {
        byte b = this.e;
        Object obj = this.g;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                xx3 xx3Var = (xx3) runnable;
                zi4 zi4Var = (zi4) obj;
                if (i != 0) {
                    zi4Var.G.M0(false);
                    od9Var.a.setPressed(true);
                    uub.h(zi4Var.d0, zi4Var.a, od9Var.a);
                } else {
                    ol.r(xx3Var);
                    ol.e3(xx3Var, 320L);
                }
                if (od9Var != null) {
                    od9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            default:
                xx3 xx3Var2 = (xx3) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.M0(false);
                    od9Var.a.setPressed(true);
                } else {
                    ol.r(xx3Var2);
                    ol.e3(xx3Var2, 320L);
                }
                if (od9Var != null) {
                    View view = od9Var.a;
                    view.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    if (view instanceof yj4) {
                        ((yj4) view).setDragging(i == 2);
                        break;
                    }
                }
                break;
        }
    }

    @Override // ey5
    public final void r(od9 od9Var) {
        byte b = this.e;
    }

    public yi4(zi4 zi4Var) {
        this.g = zi4Var;
    }

    private final void v(od9 od9Var) {
    }

    private final void w(od9 od9Var) {
    }

    private final void u(RecyclerView recyclerView, od9 od9Var, od9 od9Var2, int i, int i2, int i3) {
    }
}
