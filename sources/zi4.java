// default package

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zi4 extends gy5 {
    public final /* synthetic */ byte e = 0;
    public final Runnable f = new yx3(this, (byte) 24);
    public final /* synthetic */ Object g;

    public zi4(FiltersSetupActivity filtersSetupActivity) {
        this.g = filtersSetupActivity;
    }

    @Override // gy5
    public final void a(RecyclerView recyclerView, pd9 pd9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, pd9Var);
                View view = pd9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(R.id.dragging, null);
                break;
            default:
                super.a(recyclerView, pd9Var);
                View view2 = pd9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                if (view2 instanceof zj4) {
                    ((zj4) view2).setDragging(false);
                    break;
                }
                break;
        }
    }

    @Override // gy5
    public final int f(RecyclerView recyclerView, pd9 pd9Var) {
        switch (this.e) {
            case 0:
                aj4 aj4Var = (aj4) this.g;
                return (!ah7.s1(ygc.t0).N3() || (aj4Var.n && !(pd9Var.b() == 0 && ((wi4) aj4Var.h.get(0)).e && !ygc.h(ygc.t0).p()))) ? gy5.m(12, 0) : gy5.m(0, 0);
            default:
                return pd9Var.f != 2 ? gy5.m(0, 0) : gy5.m(3, 0);
        }
    }

    @Override // gy5
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((aj4) this.g).n;
            default:
                return true;
        }
    }

    @Override // gy5
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        gg7 gg7Var;
        gg7 gg7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (!ah7.s1(ygc.t0).N3() || ((pd9Var.b() != 0 && pd9Var2.b() != 0) || ygc.h(ygc.t0).p())) {
                    q30 q30Var = ((aj4) obj).J;
                    int b2 = pd9Var.b();
                    int b3 = pd9Var2.b();
                    aj4 aj4Var = (aj4) q30Var.e;
                    ArrayList arrayList = aj4Var.h;
                    SparseIntArray sparseIntArray = aj4Var.m0;
                    int size = arrayList.size();
                    if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                        ArrayList T0 = ah7.s1(ygc.t0).T0();
                        gg7 gg7Var3 = (gg7) T0.get(b2);
                        gg7 gg7Var4 = (gg7) T0.get(b3);
                        int i = gg7Var3.f;
                        gg7Var3.f = gg7Var4.f;
                        gg7Var4.f = i;
                        T0.set(b2, gg7Var4);
                        T0.set(b3, gg7Var3);
                        wi4 wi4Var = (wi4) arrayList.get(b2);
                        wi4 wi4Var2 = (wi4) arrayList.get(b3);
                        int i2 = wi4Var.a;
                        wi4Var.a = wi4Var2.a;
                        wi4Var2.a = i2;
                        int i3 = sparseIntArray.get(b2);
                        sparseIntArray.put(b2, sparseIntArray.get(b3));
                        sparseIntArray.put(b3, i3);
                        aj4Var.K.r(wi4Var2.a, wi4Var.a);
                        int i4 = aj4Var.L;
                        if (i4 == b2) {
                            aj4Var.L = b3;
                            aj4Var.M = wi4Var.a;
                        } else if (i4 == b3) {
                            aj4Var.L = b2;
                            aj4Var.M = wi4Var2.a;
                        }
                        int i5 = aj4Var.s0;
                        if (i5 == b2) {
                            aj4Var.s0 = b3;
                            aj4Var.t0 = wi4Var.a;
                        } else if (i5 == b3) {
                            aj4Var.s0 = b2;
                            aj4Var.t0 = wi4Var2.a;
                        }
                        arrayList.set(b2, wi4Var2);
                        arrayList.set(b3, wi4Var);
                        aj4Var.o();
                        aj4Var.E = true;
                        aj4Var.G.setItemAnimator(aj4Var.u0);
                        q30Var.j(b2, b3);
                    }
                    break;
                }
                break;
            default:
                if (pd9Var.f == pd9Var2.f) {
                    dk4 dk4Var = ((FiltersSetupActivity) obj).b;
                    int b4 = pd9Var.b();
                    int b5 = pd9Var2.b();
                    FiltersSetupActivity filtersSetupActivity = dk4Var.e;
                    int i6 = filtersSetupActivity.r;
                    ArrayList arrayList2 = filtersSetupActivity.n;
                    if (b4 >= i6 && b5 >= i6) {
                        bk4 bk4Var = (bk4) arrayList2.get(b4);
                        bk4 bk4Var2 = (bk4) arrayList2.get(b5);
                        if (bk4Var != null && bk4Var2 != null && (gg7Var = bk4Var.d) != null && (gg7Var2 = bk4Var2.d) != null) {
                            int i7 = gg7Var.f;
                            gg7Var.f = gg7Var2.f;
                            gg7Var2.f = i7;
                            ArrayList arrayList3 = filtersSetupActivity.getMessagesController().I0;
                            try {
                                arrayList3.set(b4 - filtersSetupActivity.r, bk4Var2.d);
                                arrayList3.set(b5 - filtersSetupActivity.r, bk4Var.d);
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

    @Override // gy5
    public final void p(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                break;
            default:
                super.p(recyclerView, pd9Var, pd9Var2, i, i2, i3);
                break;
        }
    }

    @Override // gy5
    public final void q(pd9 pd9Var, int i) {
        byte b = this.e;
        Object obj = this.g;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                yx3 yx3Var = (yx3) runnable;
                aj4 aj4Var = (aj4) obj;
                if (i != 0) {
                    aj4Var.G.M0(false);
                    pd9Var.a.setPressed(true);
                    uub.h(aj4Var.d0, aj4Var.a, pd9Var.a);
                } else {
                    pl.r(yx3Var);
                    pl.f3(yx3Var, 320L);
                }
                if (pd9Var != null) {
                    pd9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            default:
                yx3 yx3Var2 = (yx3) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.M0(false);
                    pd9Var.a.setPressed(true);
                } else {
                    pl.r(yx3Var2);
                    pl.f3(yx3Var2, 320L);
                }
                if (pd9Var != null) {
                    View view = pd9Var.a;
                    view.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    if (view instanceof zj4) {
                        ((zj4) view).setDragging(i == 2);
                        break;
                    }
                }
                break;
        }
    }

    @Override // gy5
    public final void r(pd9 pd9Var) {
        byte b = this.e;
    }

    public zi4(aj4 aj4Var) {
        this.g = aj4Var;
    }

    private final void v(pd9 pd9Var) {
    }

    private final void w(pd9 pd9Var) {
    }

    private final void u(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2, int i, int i2, int i3) {
    }
}
