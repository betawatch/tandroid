// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wh8 extends ul8 {
    public final /* synthetic */ ci8 a;

    public wh8(ci8 ci8Var) {
        this.a = ci8Var;
    }

    @Override // ul8, am8
    public final int D(int i, bpc bpcVar) {
        int c0;
        boolean z;
        ci8 ci8Var = this.a;
        ArrayList arrayList = ci8Var.f;
        ArrayList arrayList2 = ci8Var.c;
        lu6 lu6Var = ci8Var.K;
        if (lu6Var != null) {
            if (i >= 0 && i < lu6Var.e.size()) {
                wu6 wu6Var = (wu6) lu6Var.e.get(i);
                c0 = ci8Var.c0(-1, wu6Var);
                if (c0 == -1) {
                    wu6Var.s = bpcVar;
                    c0 = arrayList2.indexOf(Integer.valueOf(wu6Var.C));
                    z = true;
                } else {
                    wu6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            av6 av6Var = (av6) arrayList.get(i);
            c0 = ci8Var.c0(-1, av6Var);
            if (c0 == -1) {
                av6Var.s = bpcVar;
                c0 = arrayList2.indexOf(av6Var.B);
                z = true;
            } else {
                av6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = ci8Var.L.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = ci8Var.L.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ((wg8) childAt).d(ci8Var.e ? c0 : -1, z, false);
            } else {
                i2++;
            }
        }
        ci8Var.o0(z ? 1 : 2);
        ci8Var.t0.h();
        return c0;
    }

    @Override // ul8, am8
    public final void F() {
        ci8 ci8Var = this.a;
        int childCount = ci8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ci8Var.L.getChildAt(i);
            if (childAt instanceof wg8) {
                ((wg8) childAt).k(true);
            }
        }
    }

    @Override // ul8, am8
    public final int G() {
        return this.a.b.size();
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        ci8 ci8Var = this.a;
        ArrayList arrayList = ci8Var.f;
        lu6 lu6Var = ci8Var.K;
        if (ci8Var.b.isEmpty()) {
            if (lu6Var != null) {
                if (i < 0 || i >= lu6Var.e.size()) {
                    return;
                }
                wu6 wu6Var = (wu6) lu6Var.e.get(i);
                wu6Var.s = bpcVar;
                ci8Var.c0(-1, wu6Var);
            } else {
                if (i < 0 || i >= arrayList.size()) {
                    return;
                }
                av6 av6Var = (av6) arrayList.get(i);
                av6Var.s = bpcVar;
                ci8Var.c0(-1, av6Var);
            }
        }
        ci8Var.k0(i2, z);
    }

    @Override // ul8, am8
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ci8 ci8Var = this.a;
        wg8 e0 = ci8Var.e0(i);
        if (e0 == null) {
            return null;
        }
        mf0 imageView = e0.getImageView();
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        bm8 bm8Var = new bm8();
        bm8Var.b = iArr[0];
        bm8Var.c = iArr[1];
        bm8Var.d = ci8Var.L;
        ImageReceiver imageReceiver = imageView.getImageReceiver();
        bm8Var.a = imageReceiver;
        bm8Var.e = imageReceiver.p();
        bm8Var.k = e0.getScale();
        e0.k(false);
        return bm8Var;
    }

    @Override // ul8, am8
    public final int R(Object obj) {
        ci8 ci8Var = this.a;
        ArrayList arrayList = ci8Var.c;
        HashMap hashMap = ci8Var.b;
        Object valueOf = obj instanceof wu6 ? Integer.valueOf(((wu6) obj).C) : obj instanceof av6 ? ((av6) obj).B : null;
        if (valueOf == null || !hashMap.containsKey(valueOf)) {
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (ci8Var.e) {
            ci8Var.n0();
        }
        return indexOf;
    }

    @Override // ul8, am8
    public final void X(int i) {
        ci8 ci8Var = this.a;
        lu6 lu6Var = ci8Var.K;
        wg8 e0 = ci8Var.e0(i);
        if (e0 != null) {
            if (lu6Var == null) {
                e0.h((av6) ci8Var.f.get(i));
                return;
            }
            mf0 imageView = e0.getImageView();
            imageView.r();
            wu6 wu6Var = (wu6) lu6Var.e.get(i);
            String str = wu6Var.c;
            int i2 = wu6Var.C;
            if (str != null) {
                imageView.p(str, null, gyb.L4);
                return;
            }
            if (wu6Var.I == null) {
                imageView.setImageDrawable(gyb.L4);
                return;
            }
            imageView.s(wu6Var.J, wu6Var.K, true);
            if (!wu6Var.b || wu6Var.d()) {
                StringBuilder l = ss9.l(i2, "thumb://", ":");
                l.append(wu6Var.I);
                imageView.p(l.toString(), null, gyb.L4);
            } else {
                StringBuilder l2 = ss9.l(i2, "vthumb://", ":");
                l2.append(wu6Var.I);
                imageView.p(l2.toString(), null, gyb.L4);
            }
        }
    }

    @Override // ul8, am8
    public final void b0(int i) {
        ci8 ci8Var = this.a;
        int childCount = ci8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ci8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                wg8 wg8Var = (wg8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                lu6 lu6Var = ci8Var.K;
                if (lu6Var == null ? !(intValue < 0 || intValue >= ci8Var.f.size()) : !(intValue < 0 || intValue >= lu6Var.e.size())) {
                    if (intValue == i) {
                        wg8Var.k(true);
                        return;
                    }
                }
            }
        }
    }

    @Override // ul8, am8
    public final ArrayList d() {
        return this.a.c;
    }

    @Override // ul8, am8
    public final yt5 k(int i) {
        wg8 e0 = this.a.e0(i);
        if (e0 != null) {
            return e0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // ul8, am8
    public final boolean t() {
        ci8 ci8Var = this.a;
        ci8Var.t0.l(0, true, true);
        ci8Var.finishFragment();
        return true;
    }

    @Override // ul8, am8
    public final HashMap u() {
        return this.a.b;
    }

    @Override // ul8, am8
    public final boolean w(int i) {
        ci8 ci8Var = this.a;
        ArrayList arrayList = ci8Var.f;
        HashMap hashMap = ci8Var.b;
        lu6 lu6Var = ci8Var.K;
        return lu6Var != null ? i >= 0 && i < lu6Var.e.size() && hashMap.containsKey(Integer.valueOf(((wu6) lu6Var.e.get(i)).C)) : i >= 0 && i < arrayList.size() && hashMap.containsKey(((av6) arrayList.get(i)).B);
    }

    @Override // ul8, am8
    public final boolean y() {
        return this.a.F;
    }
}
