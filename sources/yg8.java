// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yg8 extends xk8 {
    public final /* synthetic */ eh8 a;

    public yg8(eh8 eh8Var) {
        this.a = eh8Var;
    }

    @Override // xk8, dl8
    public final int D(int i, gnc gncVar) {
        int b0;
        boolean z;
        eh8 eh8Var = this.a;
        ArrayList arrayList = eh8Var.f;
        ArrayList arrayList2 = eh8Var.c;
        xt6 xt6Var = eh8Var.K;
        if (xt6Var != null) {
            if (i >= 0 && i < xt6Var.e.size()) {
                hu6 hu6Var = (hu6) xt6Var.e.get(i);
                b0 = eh8Var.b0(-1, hu6Var);
                if (b0 == -1) {
                    hu6Var.s = gncVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(hu6Var.C));
                    z = true;
                } else {
                    hu6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            lu6 lu6Var = (lu6) arrayList.get(i);
            b0 = eh8Var.b0(-1, lu6Var);
            if (b0 == -1) {
                lu6Var.s = gncVar;
                b0 = arrayList2.indexOf(lu6Var.B);
                z = true;
            } else {
                lu6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = eh8Var.L.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = eh8Var.L.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((xf8) childAt).c(eh8Var.e ? b0 : -1, z, false);
            } else {
                i2++;
            }
        }
        eh8Var.n0(z ? 1 : 2);
        eh8Var.t0.g();
        return b0;
    }

    @Override // xk8, dl8
    public final void F() {
        eh8 eh8Var = this.a;
        int childCount = eh8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = eh8Var.L.getChildAt(i);
            if (childAt instanceof xf8) {
                ((xf8) childAt).h(true);
            }
        }
    }

    @Override // xk8, dl8
    public final int G() {
        return this.a.b.size();
    }

    @Override // xk8, dl8
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        eh8 eh8Var = this.a;
        ArrayList arrayList = eh8Var.f;
        xt6 xt6Var = eh8Var.K;
        if (eh8Var.b.isEmpty()) {
            if (xt6Var != null) {
                if (i < 0 || i >= xt6Var.e.size()) {
                    return;
                }
                hu6 hu6Var = (hu6) xt6Var.e.get(i);
                hu6Var.s = gncVar;
                eh8Var.b0(-1, hu6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                lu6 lu6Var = (lu6) arrayList.get(i);
                lu6Var.s = gncVar;
                eh8Var.b0(-1, lu6Var);
            }
        }
        eh8Var.j0(i2, z);
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        eh8 eh8Var = this.a;
        xf8 d0 = eh8Var.d0(i);
        if (d0 == null) {
            return null;
        }
        lf0 imageView = d0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        el8 el8Var = new el8();
        el8Var.b = iArr[0];
        el8Var.c = iArr[1];
        el8Var.d = eh8Var.L;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        el8Var.a = imageReceiver;
        el8Var.e = imageReceiver.p();
        el8Var.k = d0.getScale();
        d0.h(false);
        return el8Var;
    }

    @Override // xk8, dl8
    public final int R(Object obj) {
        eh8 eh8Var = this.a;
        ArrayList arrayList = eh8Var.c;
        HashMap hashMap = eh8Var.b;
        Object valueOf = obj instanceof hu6 ? Integer.valueOf(((hu6) obj).C) : obj instanceof lu6 ? ((lu6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (eh8Var.e) {
            eh8Var.m0();
        }
        return indexOf;
    }

    @Override // xk8, dl8
    public final void X(int i) {
        eh8 eh8Var = this.a;
        xt6 xt6Var = eh8Var.K;
        xf8 d0 = eh8Var.d0(i);
        if (d0 != null) {
            if (xt6Var == null) {
                d0.f((lu6) eh8Var.f.get(i));
                return;
            }
            lf0 imageView = d0.getImageView();
            imageView.r();
            hu6 hu6Var = (hu6) xt6Var.e.get(i);
            String str = hu6Var.c;
            int i2 = hu6Var.C;
            if (str != null) {
                imageView.p(str, null, nwb.R4);
                return;
            }
            if (hu6Var.I == null) {
                imageView.setImageDrawable(nwb.R4);
                return;
            }
            imageView.s(hu6Var.J, hu6Var.K, true);
            if (!hu6Var.b || hu6Var.d()) {
                StringBuilder m = op9.m(i2, "thumb://", ":");
                m.append(hu6Var.I);
                imageView.p(m.toString(), null, nwb.R4);
            } else {
                StringBuilder m2 = op9.m(i2, "vthumb://", ":");
                m2.append(hu6Var.I);
                imageView.p(m2.toString(), null, nwb.R4);
            }
        }
    }

    @Override // xk8, dl8
    public final void b0(int i) {
        eh8 eh8Var = this.a;
        int childCount = eh8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = eh8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                xf8 xf8Var = (xf8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                xt6 xt6Var = eh8Var.K;
                if (xt6Var == null ? !(intValue < 0 || intValue >= eh8Var.f.size()) : !(intValue < 0 || intValue >= xt6Var.e.size())) {
                    if (intValue == i) {
                        xf8Var.h(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // xk8, dl8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // xk8, dl8
    public final zs5 k(int i) {
        xf8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // xk8, dl8
    public final boolean t() {
        eh8 eh8Var = this.a;
        eh8Var.t0.z(0, true, true);
        eh8Var.finishFragment();
        return true;
    }

    @Override // xk8, dl8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // xk8, dl8
    public final boolean w(int i) {
        eh8 eh8Var = this.a;
        ArrayList arrayList = eh8Var.f;
        HashMap hashMap = eh8Var.b;
        xt6 xt6Var = eh8Var.K;
        return xt6Var != null ? i >= 0 && i < xt6Var.e.size() && hashMap.containsKey(Integer.valueOf(((hu6) xt6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((lu6) arrayList.get(i)).B);
    }

    @Override // xk8, dl8
    public final boolean y() {
        return this.a.F;
    }
}
