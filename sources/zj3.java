// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zj3 extends iua {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final wl3 D;
    public final /* synthetic */ zl3 E;
    public final ArrayList o = new ArrayList();
    public final ArrayList p = new ArrayList();
    public final ArrayList q = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final ArrayList u = new ArrayList();
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public xh3 z;

    public zj3(wl3 wl3Var, zl3 zl3Var) {
        this.E = zl3Var;
        this.m = false;
        this.D = wl3Var;
    }

    public final void A() {
        if (k()) {
            return;
        }
        e();
    }

    public final void B(ArrayList arrayList, zf9 zf9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            en3 en3Var = (en3) arrayList.get(size);
            if (C(en3Var, zf9Var) && en3Var.a == null && en3Var.b == null) {
                arrayList.remove(en3Var);
            }
        }
    }

    public final boolean C(en3 en3Var, zf9 zf9Var) {
        if (en3Var.b == zf9Var) {
            en3Var.b = null;
        } else {
            if (en3Var.a != zf9Var) {
                return false;
            }
            en3Var.a = null;
        }
        View view = zf9Var.a;
        View view2 = zf9Var.a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        d(zf9Var);
        return true;
    }

    public final void D() {
        this.B = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.C = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.z = null;
        this.A = false;
    }

    public final void E(zf9 zf9Var) {
        zf9Var.a.animate().setInterpolator(F);
        f(zf9Var);
    }

    @Override // if9
    public final void f(zf9 zf9Var) {
        View view = zf9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((fn3) arrayList.get(size)).a == zf9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(zf9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, zf9Var);
        if (this.o.remove(zf9Var)) {
            if (view instanceof xh3) {
                ((xh3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(zf9Var);
        }
        if (this.p.remove(zf9Var)) {
            if (view instanceof xh3) {
                ((xh3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(zf9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, zf9Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.t;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((fn3) arrayList5.get(size4)).a == zf9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(zf9Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.s;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(zf9Var)) {
                if (view instanceof xh3) {
                    ((xh3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(zf9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(zf9Var);
        this.v.remove(zf9Var);
        this.y.remove(zf9Var);
        this.w.remove(zf9Var);
        A();
    }

    @Override // if9
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            fn3 fn3Var = (fn3) arrayList.get(size);
            View view = fn3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(fn3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            zf9 zf9Var = (zf9) arrayList2.get(size2);
            View view2 = zf9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(zf9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            zf9 zf9Var2 = (zf9) arrayList3.get(size3);
            View view3 = zf9Var2.a;
            if (view3 instanceof xh3) {
                ((xh3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(zf9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            en3 en3Var = (en3) arrayList4.get(size4);
            zf9 zf9Var3 = en3Var.a;
            if (zf9Var3 != null) {
                C(en3Var, zf9Var3);
            }
            zf9 zf9Var4 = en3Var.b;
            if (zf9Var4 != null) {
                C(en3Var, zf9Var4);
            }
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.t;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    fn3 fn3Var2 = (fn3) arrayList6.get(size6);
                    View view4 = fn3Var2.a.a;
                    view4.setTranslationY(0.0f);
                    view4.setTranslationX(0.0f);
                    v(fn3Var2.a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.s;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    zf9 zf9Var5 = (zf9) arrayList8.get(size8);
                    View view5 = zf9Var5.a;
                    if (view5 instanceof xh3) {
                        ((xh3) view5).setClipProgress(0.0f);
                    } else {
                        view5.setAlpha(1.0f);
                    }
                    u(zf9Var5);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.u;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    en3 en3Var2 = (en3) arrayList10.get(size10);
                    zf9 zf9Var6 = en3Var2.a;
                    if (zf9Var6 != null) {
                        C(en3Var2, zf9Var6);
                    }
                    zf9 zf9Var7 = en3Var2.b;
                    if (zf9Var7 != null) {
                        C(en3Var2, zf9Var7);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            z(this.x);
            z(this.w);
            z(this.v);
            z(this.y);
            e();
        }
    }

    @Override // if9
    public final boolean k() {
        if (!this.p.isEmpty()) {
            return true;
        }
        ArrayList arrayList = this.r;
        return (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) ? false : true;
    }

    @Override // if9
    public final void m() {
        ArrayList arrayList;
        int i;
        long j;
        ArrayList arrayList2 = this.o;
        boolean isEmpty = arrayList2.isEmpty();
        ArrayList arrayList3 = this.q;
        boolean isEmpty2 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.r;
        boolean isEmpty3 = arrayList4.isEmpty();
        ArrayList arrayList5 = this.p;
        boolean isEmpty4 = arrayList5.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        long j2 = (!this.A || isEmpty) ? 0L : 180L;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            byte b = 0;
            zf9 zf9Var = (zf9) obj;
            View view = zf9Var.a;
            this.x.add(zf9Var);
            if (!(view instanceof xh3) || this.A) {
                arrayList = arrayList2;
                i = size;
                j = j2;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new dn3(this, zf9Var, animate, view)).start();
            } else {
                xh3 xh3Var = (xh3) view;
                xh3 xh3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == xh3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = xh3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = xh3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    xh3Var.setElevation(-1.0f);
                    xh3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(xh3Var, so.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new cn3(this, zf9Var, xh3Var, b));
                    duration.start();
                    j = j2;
                } else {
                    i = size;
                    j = j2;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(xh3Var, (Property<xh3, Float>) View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new cn3(this, zf9Var, xh3Var, (byte) 1));
                    duration2.start();
                }
            }
            arrayList2 = arrayList;
            size = i;
            j2 = j;
        }
        final long j3 = j2;
        arrayList2.clear();
        if (!isEmpty2) {
            final ArrayList arrayList6 = new ArrayList(arrayList3);
            this.t.add(arrayList6);
            arrayList3.clear();
            final byte b2 = 0;
            new Runnable(this) { // from class: an3
                public final /* synthetic */ zj3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    long j4 = 180;
                    ArrayList arrayList7 = arrayList6;
                    switch (b3) {
                        case 0:
                            int size2 = arrayList7.size();
                            int i4 = 0;
                            while (true) {
                                zj3 zj3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList7.clear();
                                    zj3Var.t.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    fn3 fn3Var = (fn3) obj2;
                                    zf9 zf9Var2 = fn3Var.a;
                                    int i5 = fn3Var.b;
                                    int i6 = fn3Var.c;
                                    int i7 = fn3Var.d;
                                    int i8 = fn3Var.e;
                                    View view2 = zf9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        zj3Var.C = i6 - i8;
                                    } else {
                                        zj3Var.B = i10;
                                    }
                                    xh3 xh3Var3 = zj3Var.z;
                                    if (xh3Var3 != null) {
                                        if (zj3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = xh3Var3.getMeasuredHeight();
                                            int i11 = zj3Var.B;
                                            zj3Var.C = measuredHeight3 - i11;
                                            zj3Var.z.setTopClip(i11);
                                            zj3Var.z.setBottomClip(zj3Var.C);
                                        } else if (zj3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = xh3Var3.getMeasuredHeight() - zj3Var.C;
                                            zj3Var.B = measuredHeight4;
                                            zj3Var.z.setTopClip(measuredHeight4);
                                            zj3Var.z.setBottomClip(zj3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    zj3Var.w.add(zf9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new de3(zj3Var, zf9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                zj3 zj3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList7.clear();
                                    zj3Var2.u.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    en3 en3Var = (en3) obj3;
                                    ArrayList arrayList8 = zj3Var2.y;
                                    zf9 zf9Var3 = en3Var.a;
                                    zf9 zf9Var4 = en3Var.b;
                                    if (zf9Var3 != null && zf9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = zf9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(zf9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(en3Var.a);
                                        arrayList8.add(en3Var.b);
                                        animatorSet.addListener(new g22(zj3Var2, en3Var, zf9Var3, animatorSet, (byte) 2));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                }
                            }
                            break;
                    }
                }
            }.run();
        }
        if (!isEmpty3) {
            final ArrayList arrayList7 = new ArrayList(arrayList4);
            this.u.add(arrayList7);
            arrayList4.clear();
            final byte b3 = 1;
            new Runnable(this) { // from class: an3
                public final /* synthetic */ zj3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b3;
                    long j4 = 180;
                    ArrayList arrayList72 = arrayList7;
                    switch (b32) {
                        case 0:
                            int size2 = arrayList72.size();
                            int i4 = 0;
                            while (true) {
                                zj3 zj3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList72.clear();
                                    zj3Var.t.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    fn3 fn3Var = (fn3) obj2;
                                    zf9 zf9Var2 = fn3Var.a;
                                    int i5 = fn3Var.b;
                                    int i6 = fn3Var.c;
                                    int i7 = fn3Var.d;
                                    int i8 = fn3Var.e;
                                    View view2 = zf9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        zj3Var.C = i6 - i8;
                                    } else {
                                        zj3Var.B = i10;
                                    }
                                    xh3 xh3Var3 = zj3Var.z;
                                    if (xh3Var3 != null) {
                                        if (zj3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = xh3Var3.getMeasuredHeight();
                                            int i11 = zj3Var.B;
                                            zj3Var.C = measuredHeight3 - i11;
                                            zj3Var.z.setTopClip(i11);
                                            zj3Var.z.setBottomClip(zj3Var.C);
                                        } else if (zj3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = xh3Var3.getMeasuredHeight() - zj3Var.C;
                                            zj3Var.B = measuredHeight4;
                                            zj3Var.z.setTopClip(measuredHeight4);
                                            zj3Var.z.setBottomClip(zj3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    zj3Var.w.add(zf9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new de3(zj3Var, zf9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                zj3 zj3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList72.clear();
                                    zj3Var2.u.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    en3 en3Var = (en3) obj3;
                                    ArrayList arrayList8 = zj3Var2.y;
                                    zf9 zf9Var3 = en3Var.a;
                                    zf9 zf9Var4 = en3Var.b;
                                    if (zf9Var3 != null && zf9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = zf9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(zf9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(en3Var.a);
                                        arrayList8.add(en3Var.b);
                                        animatorSet.addListener(new g22(zj3Var2, en3Var, zf9Var3, animatorSet, (byte) 2));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                }
                            }
                            break;
                    }
                }
            }.run();
        }
        if (!isEmpty4) {
            final ArrayList arrayList8 = new ArrayList(arrayList5);
            this.s.add(arrayList8);
            arrayList5.clear();
            new Runnable(arrayList8, j3) { // from class: bn3
                public final /* synthetic */ ArrayList b;
                public final /* synthetic */ short c;

                /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
                {
                    this.c = (int) j3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    long j4 = this.c;
                    ArrayList arrayList9 = this.b;
                    int size2 = arrayList9.size();
                    int i4 = 0;
                    while (true) {
                        zj3 zj3Var = zj3.this;
                        if (i4 >= size2) {
                            arrayList9.clear();
                            zj3Var.s.remove(arrayList9);
                            return;
                        }
                        Object obj2 = arrayList9.get(i4);
                        i4++;
                        zf9 zf9Var2 = (zf9) obj2;
                        View view2 = zf9Var2.a;
                        zj3Var.v.add(zf9Var2);
                        ViewPropertyAnimator animate2 = view2.animate();
                        animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new dn3(zj3Var, zf9Var2, view2, animate2)).start();
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override // iua
    public final void p(zf9 zf9Var) {
        E(zf9Var);
        View view = zf9Var.a;
        if (!(view instanceof xh3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(zf9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((zf9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((zf9) arrayList.get(i)).a instanceof xh3) {
                    ((xh3) ((zf9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override // iua
    public final boolean q(zf9 zf9Var, zf9 zf9Var2, k89 k89Var, int i, int i2, int i3, int i4) {
        View view = zf9Var.a;
        if (!(view instanceof xh3)) {
            return false;
        }
        E(zf9Var);
        E(zf9Var2);
        View view2 = zf9Var2.a;
        view.setAlpha(1.0f);
        view2.setAlpha(0.0f);
        view2.setTranslationX(0.0f);
        en3 en3Var = new en3();
        en3Var.a = zf9Var;
        en3Var.b = zf9Var2;
        en3Var.c = i;
        en3Var.d = i2;
        en3Var.e = i3;
        en3Var.f = i4;
        this.r.add(en3Var);
        return true;
    }

    @Override // iua
    public final boolean r(zf9 zf9Var, k89 k89Var, int i, int i2, int i3, int i4) {
        View view = zf9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = zf9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(zf9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r1);
        } else if (i5 == 0) {
            v(zf9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        if (view2 instanceof xh3) {
            ((xh3) view2).setMoving(true);
        } else if (view2 instanceof km3) {
            ((km3) view2).a = true;
        }
        fn3 fn3Var = new fn3();
        fn3Var.a = zf9Var;
        fn3Var.b = translationX;
        fn3Var.c = translationY;
        fn3Var.d = i3;
        fn3Var.e = i4;
        this.q.add(fn3Var);
        return true;
    }

    @Override // iua
    public final void s(zf9 zf9Var, k89 k89Var) {
        E(zf9Var);
        this.o.add(zf9Var);
        if (this.A) {
            return;
        }
        xh3 xh3Var = null;
        int i = 0;
        while (true) {
            wl3 wl3Var = this.D;
            if (i >= wl3Var.getChildCount()) {
                break;
            }
            View childAt = wl3Var.getChildAt(i);
            if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof xh3)) {
                xh3Var = (xh3) childAt;
            }
            i++;
        }
        if (zf9Var.a == xh3Var) {
            this.z = xh3Var;
        }
    }

    @Override // iua
    public final void y() {
        zl3 zl3Var = this.E;
        if (zl3Var.c.K0() == 0) {
            View m = zl3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (zl3Var.w == 2) {
                zl3Var.w = (byte) 1;
            }
            ek3 ek3Var = zl3Var.n;
            if (ek3Var != null) {
                ek3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((zf9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
