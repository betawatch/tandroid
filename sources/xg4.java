// default package

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xg4 extends xv5 {
    public final /* synthetic */ byte e;
    public Object f;
    public final /* synthetic */ Object g;

    public xg4(yg4 yg4Var) {
        this.e = (byte) 0;
        this.g = yg4Var;
        this.f = new mw3((Object) this, (byte) 27);
    }

    public static btc v(z89 z89Var) {
        View view = z89Var.a;
        if (view instanceof b05) {
            return ((b05) view).getSavedGift();
        }
        return null;
    }

    @Override // xv5
    public final void a(RecyclerView recyclerView, z89 z89Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, z89Var);
                View view = z89Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(R.id.dragging, null);
                break;
            case 1:
                super.a(recyclerView, z89Var);
                View view2 = z89Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                if (view2 instanceof uh4) {
                    ((uh4) view2).setDragging(false);
                    break;
                }
                break;
            case 2:
                super.a(recyclerView, z89Var);
                z89Var.a.setPressed(false);
                break;
            default:
                super.a(recyclerView, z89Var);
                z89Var.a.setPressed(false);
                break;
        }
    }

    @Override // xv5
    public final int f(RecyclerView recyclerView, z89 z89Var) {
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                yg4 yg4Var = (yg4) obj;
                if (rd7.w1(yhf.w0).R3() && (!yg4Var.n || (z89Var.b() == 0 && ((ug4) yg4Var.h.get(0)).e && !yhf.h(yhf.w0).p()))) {
                    break;
                } else {
                    break;
                }
                break;
            case 1:
                if (z89Var.f == 2) {
                    break;
                } else {
                    break;
                }
            case 2:
                if (!u(v(z89Var))) {
                    break;
                } else {
                    break;
                }
            default:
                d89 adapter = recyclerView.getAdapter();
                wga wgaVar = adapter instanceof wga ? (wga) adapter : null;
                if (!l() || wgaVar == null || !wgaVar.M(z89Var.b())) {
                    break;
                } else {
                    ega egaVar = ((yga) obj).b0[0];
                    ifa ifaVar = egaVar != null ? egaVar.h : null;
                    this.f = ifaVar;
                    if (ifaVar != null) {
                        ifaVar.setItemAnimator(egaVar.d);
                    }
                    break;
                }
        }
        return xv5.m(0, 0);
    }

    @Override // xv5
    public final boolean k() {
        switch (this.e) {
            case 2:
                return ((uv8) this.g).h;
            default:
                return super.k();
        }
    }

    @Override // xv5
    public final boolean l() {
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                return ((yg4) obj).n;
            case 1:
                return true;
            case 2:
                return ((uv8) obj).h;
            default:
                yga ygaVar = (yga) obj;
                if (ygaVar.r1) {
                    return true;
                }
                efa efaVar = ygaVar.P;
                return efaVar != null && efaVar.f;
        }
    }

    @Override // xv5
    public final boolean o(RecyclerView recyclerView, z89 z89Var, z89 z89Var2) {
        xc7 xc7Var;
        xc7 xc7Var2;
        aw8 aw8Var;
        g3b g3bVar;
        ArrayList arrayList;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (rd7.w1(yhf.w0).R3() && ((z89Var.b() == 0 || z89Var2.b() == 0) && !yhf.h(yhf.w0).p())) {
                    break;
                } else {
                    st stVar = ((yg4) obj).M;
                    int b2 = z89Var.b();
                    int b3 = z89Var2.b();
                    yg4 yg4Var = (yg4) stVar.e;
                    ArrayList arrayList2 = yg4Var.h;
                    SparseIntArray sparseIntArray = yg4Var.p0;
                    int size = arrayList2.size();
                    if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                        ArrayList V0 = rd7.w1(yhf.w0).V0();
                        xc7 xc7Var3 = (xc7) V0.get(b2);
                        xc7 xc7Var4 = (xc7) V0.get(b3);
                        int i = xc7Var3.f;
                        xc7Var3.f = xc7Var4.f;
                        xc7Var4.f = i;
                        V0.set(b2, xc7Var4);
                        V0.set(b3, xc7Var3);
                        ug4 ug4Var = (ug4) arrayList2.get(b2);
                        ug4 ug4Var2 = (ug4) arrayList2.get(b3);
                        int i2 = ug4Var.a;
                        ug4Var.a = ug4Var2.a;
                        ug4Var2.a = i2;
                        int i3 = sparseIntArray.get(b2);
                        sparseIntArray.put(b2, sparseIntArray.get(b3));
                        sparseIntArray.put(b3, i3);
                        yg4Var.N.u(ug4Var2.a, ug4Var.a);
                        int i4 = yg4Var.O;
                        if (i4 == b2) {
                            yg4Var.O = b3;
                            yg4Var.P = ug4Var.a;
                        } else if (i4 == b3) {
                            yg4Var.O = b2;
                            yg4Var.P = ug4Var2.a;
                        }
                        int i5 = yg4Var.v0;
                        if (i5 == b2) {
                            yg4Var.v0 = b3;
                            yg4Var.w0 = ug4Var.a;
                        } else if (i5 == b3) {
                            yg4Var.v0 = b2;
                            yg4Var.w0 = ug4Var2.a;
                        }
                        arrayList2.set(b2, ug4Var2);
                        arrayList2.set(b3, ug4Var);
                        yg4Var.o();
                        yg4Var.H = true;
                        yg4Var.J.setItemAnimator(yg4Var.x0);
                        stVar.j(b2, b3);
                        break;
                    }
                }
                break;
            case 1:
                if (z89Var.f != z89Var2.f) {
                    break;
                } else {
                    z71 z71Var = ((FiltersSetupActivity) obj).b;
                    int b4 = z89Var.b();
                    int b5 = z89Var2.b();
                    FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) z71Var.f;
                    int i6 = filtersSetupActivity.r;
                    ArrayList arrayList3 = filtersSetupActivity.n;
                    if (b4 >= i6 && b5 >= i6) {
                        wh4 wh4Var = (wh4) arrayList3.get(b4);
                        wh4 wh4Var2 = (wh4) arrayList3.get(b5);
                        if (wh4Var != null && wh4Var2 != null && (xc7Var = wh4Var.d) != null && (xc7Var2 = wh4Var2.d) != null) {
                            int i7 = xc7Var.f;
                            xc7Var.f = xc7Var2.f;
                            xc7Var2.f = i7;
                            ArrayList arrayList4 = filtersSetupActivity.getMessagesController().L0;
                            try {
                                arrayList4.set(b4 - filtersSetupActivity.r, wh4Var2.d);
                                arrayList4.set(b5 - filtersSetupActivity.r, wh4Var.d);
                            } catch (Exception unused) {
                            }
                            filtersSetupActivity.e = true;
                            filtersSetupActivity.m0(true);
                            break;
                        }
                    }
                }
                break;
            case 2:
                cfa cfaVar = (cfa) this.f;
                uv8 uv8Var = (uv8) obj;
                za zaVar = uv8Var.f;
                if (uv8Var.e != null && uv8Var.h && u(v(z89Var)) && u(v(z89Var2))) {
                    int b6 = z89Var.b();
                    int b7 = z89Var2.b();
                    int indexOf = uv8Var.e.l.indexOf(v(z89Var));
                    int indexOf2 = uv8Var.e.l.indexOf(v(z89Var2));
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        boolean z = uv8Var.d;
                        eva evaVar = uv8Var.e;
                        if (z) {
                            evaVar.o(indexOf, indexOf2);
                            cfaVar.e.o(uv8Var.e.d);
                        } else {
                            if (evaVar.q == null) {
                                evaVar.q = evaVar.i();
                            }
                            evaVar.o(indexOf, indexOf2);
                        }
                        zaVar.j3.j(b6, b7);
                        zaVar.j3.T();
                        if (uv8Var.d) {
                            HashMap hashMap = xv8.d0;
                            cfaVar.f(true);
                        }
                        e eVar = cfaVar.a;
                        if ((eVar instanceof ProfileActivity) && (aw8Var = ((ProfileActivity) eVar).z0) != null) {
                            aw8Var.c();
                            break;
                        }
                    }
                }
                break;
            default:
                d89 adapter = recyclerView.getAdapter();
                wga wgaVar = adapter instanceof wga ? (wga) adapter : null;
                if (wgaVar == null || !wgaVar.M(z89Var.b()) || !wgaVar.M(z89Var2.b())) {
                    break;
                } else {
                    int b8 = z89Var.b();
                    int b9 = z89Var2.b();
                    ArrayList arrayList5 = wgaVar.H;
                    if (!wgaVar.h && (g3bVar = wgaVar.s) != null && b8 >= 0 && b8 < g3bVar.i.size() && b9 >= 0 && b9 < wgaVar.s.i.size()) {
                        if ((wgaVar.s instanceof a3b) || wgaVar.n > 0) {
                            arrayList = new ArrayList();
                            for (int i8 = 0; i8 < wgaVar.s.i.size(); i8++) {
                                arrayList.add(Integer.valueOf(((n57) wgaVar.s.i.get(i8)).j1()));
                            }
                        } else {
                            arrayList = new ArrayList(wgaVar.s.g);
                        }
                        if (!wgaVar.I) {
                            arrayList5.clear();
                            arrayList5.addAll(arrayList);
                            wgaVar.I = true;
                        }
                        n57 n57Var = (n57) wgaVar.s.i.get(b8);
                        arrayList.remove(Integer.valueOf(n57Var.j1()));
                        arrayList.add(Utilities.j(b9, arrayList.size(), 0), Integer.valueOf(n57Var.j1()));
                        wgaVar.s.C(arrayList, false);
                        wgaVar.j(b8, b9);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // xv5
    public final void p(RecyclerView recyclerView, z89 z89Var, z89 z89Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                break;
            default:
                super.p(recyclerView, z89Var, z89Var2, i, i2, i3);
                break;
        }
    }

    @Override // xv5
    public final void q(z89 z89Var, int i) {
        g3b g3bVar;
        ArrayList arrayList;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                mw3 mw3Var = (mw3) this.f;
                yg4 yg4Var = (yg4) obj;
                if (i != 0) {
                    yg4Var.J.P0(false);
                    z89Var.a.setPressed(true);
                    fwe.h(yg4Var.g0, yg4Var.a, z89Var.a);
                } else {
                    pm.r(mw3Var);
                    pm.i3(mw3Var, 320L);
                }
                if (z89Var != null) {
                    z89Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 1:
                sh4 sh4Var = (sh4) this.f;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.P0(false);
                    z89Var.a.setPressed(true);
                } else {
                    pm.r(sh4Var);
                    pm.i3(sh4Var, 320L);
                }
                if (z89Var != null) {
                    View view = z89Var.a;
                    view.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    if (view instanceof uh4) {
                        ((uh4) view).setDragging(i == 2);
                        break;
                    }
                }
                break;
            case 2:
                if (i != 0) {
                    za zaVar = ((uv8) obj).f;
                    if (zaVar != null) {
                        zaVar.P0(false);
                    }
                    if (z89Var != null) {
                        z89Var.a.setPressed(true);
                        break;
                    }
                }
                break;
            default:
                ifa ifaVar = (ifa) this.f;
                if (ifaVar != null && z89Var != null) {
                    ifaVar.j1(false);
                }
                ifa ifaVar2 = (ifa) this.f;
                if (i == 0) {
                    if (ifaVar2 != null && (ifaVar2.getAdapter() instanceof wga)) {
                        wga wgaVar = (wga) ((ifa) this.f).getAdapter();
                        ArrayList arrayList2 = wgaVar.H;
                        if (!wgaVar.h && (g3bVar = wgaVar.s) != null && wgaVar.I) {
                            if (wgaVar.y) {
                                wgaVar.I = false;
                            } else {
                                if ((g3bVar instanceof a3b) || wgaVar.n > 0) {
                                    arrayList = new ArrayList();
                                    for (int i2 = 0; i2 < wgaVar.s.i.size(); i2++) {
                                        arrayList.add(Integer.valueOf(((n57) wgaVar.s.i.get(i2)).j1()));
                                    }
                                } else {
                                    arrayList = g3bVar.g;
                                }
                                boolean z = arrayList2.size() != arrayList.size();
                                if (!z) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 < arrayList2.size()) {
                                            if (arrayList2.get(i3) != arrayList.get(i3)) {
                                                z = true;
                                            } else {
                                                i3++;
                                            }
                                        }
                                    }
                                }
                                if (z) {
                                    wgaVar.s.C(arrayList, true);
                                }
                                wgaVar.I = false;
                            }
                        }
                    }
                    ifa ifaVar3 = (ifa) this.f;
                    if (ifaVar3 != null) {
                        ifaVar3.setItemAnimator(null);
                        break;
                    }
                } else {
                    if (ifaVar2 != null) {
                        ifaVar2.P0(false);
                    }
                    if (z89Var != null) {
                        z89Var.a.setPressed(true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // xv5
    public final void r(z89 z89Var) {
        byte b = this.e;
    }

    public final boolean u(btc btcVar) {
        uv8 uv8Var = (uv8) this.g;
        if (!uv8Var.h) {
            return false;
        }
        if (uv8Var.e == ((cfa) this.f).d) {
            return btcVar != null && btcVar.pinned_to_top;
        }
        return true;
    }

    public xg4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new sh4(this, (byte) 2);
    }

    public xg4(yga ygaVar) {
        this.e = (byte) 3;
        this.g = ygaVar;
    }

    public xg4(uv8 uv8Var, cfa cfaVar) {
        this.e = (byte) 2;
        this.g = uv8Var;
        this.f = cfaVar;
    }

    private final void A(z89 z89Var) {
    }

    private final void x(z89 z89Var) {
    }

    private final void y(z89 z89Var) {
    }

    private final void z(z89 z89Var) {
    }

    private final void w(RecyclerView recyclerView, z89 z89Var, z89 z89Var2, int i, int i2, int i3) {
    }
}
