// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xn3 extends h4b {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final up3 D;
    public final /* synthetic */ xp3 E;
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
    public ul3 z;

    public xn3(up3 up3Var, xp3 xp3Var) {
        this.E = xp3Var;
        this.m = false;
        this.D = up3Var;
    }

    public final void A() {
        if (k()) {
            return;
        }
        e();
    }

    public final void B(ArrayList arrayList, qo9 qo9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            cr3 cr3Var = (cr3) arrayList.get(size);
            if (C(cr3Var, qo9Var) && cr3Var.a == null && cr3Var.b == null) {
                arrayList.remove(cr3Var);
            }
        }
    }

    public final boolean C(cr3 cr3Var, qo9 qo9Var) {
        if (cr3Var.b == qo9Var) {
            cr3Var.b = null;
        } else {
            if (cr3Var.a != qo9Var) {
                return false;
            }
            cr3Var.a = null;
        }
        View view = qo9Var.a;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(qo9Var);
        return true;
    }

    public final void D() {
        this.B = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.C = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.z = null;
        this.A = false;
    }

    public final void E(qo9 qo9Var) {
        qo9Var.a.animate().setInterpolator(F);
        f(qo9Var);
    }

    @Override // zn9
    public final void f(qo9 qo9Var) {
        View view = qo9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((dr3) arrayList.get(size)).a == qo9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(qo9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, qo9Var);
        if (this.o.remove(qo9Var)) {
            if (view instanceof ul3) {
                ((ul3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(qo9Var);
        }
        if (this.p.remove(qo9Var)) {
            if (view instanceof ul3) {
                ((ul3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(qo9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, qo9Var);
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
                if (((dr3) arrayList5.get(size4)).a == qo9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(qo9Var);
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
            if (arrayList7.remove(qo9Var)) {
                if (view instanceof ul3) {
                    ((ul3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(qo9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(qo9Var);
        this.v.remove(qo9Var);
        this.y.remove(qo9Var);
        this.w.remove(qo9Var);
        A();
    }

    @Override // zn9
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            dr3 dr3Var = (dr3) arrayList.get(size);
            View view = dr3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(dr3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            qo9 qo9Var = (qo9) arrayList2.get(size2);
            View view2 = qo9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(qo9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            qo9 qo9Var2 = (qo9) arrayList3.get(size3);
            View view3 = qo9Var2.a;
            if (view3 instanceof ul3) {
                ((ul3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(qo9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            cr3 cr3Var = (cr3) arrayList4.get(size4);
            qo9 qo9Var3 = cr3Var.a;
            if (qo9Var3 != null) {
                C(cr3Var, qo9Var3);
            }
            qo9 qo9Var4 = cr3Var.b;
            if (qo9Var4 != null) {
                C(cr3Var, qo9Var4);
            }
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.t;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    dr3 dr3Var2 = (dr3) arrayList6.get(size6);
                    View view4 = dr3Var2.a.a;
                    view4.setTranslationY(0.0f);
                    view4.setTranslationX(0.0f);
                    v(dr3Var2.a);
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
                    qo9 qo9Var5 = (qo9) arrayList8.get(size8);
                    View view5 = qo9Var5.a;
                    if (view5 instanceof ul3) {
                        ((ul3) view5).setClipProgress(0.0f);
                    } else {
                        view5.setAlpha(1.0f);
                    }
                    u(qo9Var5);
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
                    cr3 cr3Var2 = (cr3) arrayList10.get(size10);
                    qo9 qo9Var6 = cr3Var2.a;
                    if (qo9Var6 != null) {
                        C(cr3Var2, qo9Var6);
                    }
                    qo9 qo9Var7 = cr3Var2.b;
                    if (qo9Var7 != null) {
                        C(cr3Var2, qo9Var7);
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

    @Override // zn9
    public final boolean k() {
        if (!this.p.isEmpty()) {
            return true;
        }
        ArrayList arrayList = this.r;
        return (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) ? false : true;
    }

    @Override // zn9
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
            qo9 qo9Var = (qo9) obj;
            View view = qo9Var.a;
            this.x.add(qo9Var);
            if (!(view instanceof ul3) || this.A) {
                arrayList = arrayList2;
                i = size;
                j = j2;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new br3(this, qo9Var, animate, view)).start();
            } else {
                ul3 ul3Var = (ul3) view;
                ul3 ul3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == ul3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = ul3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = ul3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    ul3Var.setElevation(-1.0f);
                    ul3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(ul3Var, sp.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new ar3(this, qo9Var, ul3Var, b));
                    duration.start();
                    j = j2;
                } else {
                    i = size;
                    j = j2;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(ul3Var, (Property<ul3, Float>) View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new ar3(this, qo9Var, ul3Var, (byte) 1));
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
            new Runnable(this) { // from class: yq3
                public final /* synthetic */ xn3 b;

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
                                xn3 xn3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList7.clear();
                                    xn3Var.t.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    dr3 dr3Var = (dr3) obj2;
                                    qo9 qo9Var2 = dr3Var.a;
                                    int i5 = dr3Var.b;
                                    int i6 = dr3Var.c;
                                    int i7 = dr3Var.d;
                                    int i8 = dr3Var.e;
                                    View view2 = qo9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        xn3Var.C = i6 - i8;
                                    } else {
                                        xn3Var.B = i10;
                                    }
                                    ul3 ul3Var3 = xn3Var.z;
                                    if (ul3Var3 != null) {
                                        if (xn3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = ul3Var3.getMeasuredHeight();
                                            int i11 = xn3Var.B;
                                            xn3Var.C = measuredHeight3 - i11;
                                            xn3Var.z.setTopClip(i11);
                                            xn3Var.z.setBottomClip(xn3Var.C);
                                        } else if (xn3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = ul3Var3.getMeasuredHeight() - xn3Var.C;
                                            xn3Var.B = measuredHeight4;
                                            xn3Var.z.setTopClip(measuredHeight4);
                                            xn3Var.z.setBottomClip(xn3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    xn3Var.w.add(qo9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new gh3(xn3Var, qo9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                xn3 xn3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList7.clear();
                                    xn3Var2.u.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    cr3 cr3Var = (cr3) obj3;
                                    ArrayList arrayList8 = xn3Var2.y;
                                    qo9 qo9Var3 = cr3Var.a;
                                    qo9 qo9Var4 = cr3Var.b;
                                    if (qo9Var3 != null && qo9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = qo9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(qo9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(cr3Var.a);
                                        arrayList8.add(cr3Var.b);
                                        animatorSet.addListener(new x32(xn3Var2, cr3Var, qo9Var3, animatorSet, (byte) 2));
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
            new Runnable(this) { // from class: yq3
                public final /* synthetic */ xn3 b;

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
                                xn3 xn3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList72.clear();
                                    xn3Var.t.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    dr3 dr3Var = (dr3) obj2;
                                    qo9 qo9Var2 = dr3Var.a;
                                    int i5 = dr3Var.b;
                                    int i6 = dr3Var.c;
                                    int i7 = dr3Var.d;
                                    int i8 = dr3Var.e;
                                    View view2 = qo9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        xn3Var.C = i6 - i8;
                                    } else {
                                        xn3Var.B = i10;
                                    }
                                    ul3 ul3Var3 = xn3Var.z;
                                    if (ul3Var3 != null) {
                                        if (xn3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = ul3Var3.getMeasuredHeight();
                                            int i11 = xn3Var.B;
                                            xn3Var.C = measuredHeight3 - i11;
                                            xn3Var.z.setTopClip(i11);
                                            xn3Var.z.setBottomClip(xn3Var.C);
                                        } else if (xn3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = ul3Var3.getMeasuredHeight() - xn3Var.C;
                                            xn3Var.B = measuredHeight4;
                                            xn3Var.z.setTopClip(measuredHeight4);
                                            xn3Var.z.setBottomClip(xn3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    xn3Var.w.add(qo9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new gh3(xn3Var, qo9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                xn3 xn3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList72.clear();
                                    xn3Var2.u.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    cr3 cr3Var = (cr3) obj3;
                                    ArrayList arrayList8 = xn3Var2.y;
                                    qo9 qo9Var3 = cr3Var.a;
                                    qo9 qo9Var4 = cr3Var.b;
                                    if (qo9Var3 != null && qo9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = qo9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(qo9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(cr3Var.a);
                                        arrayList8.add(cr3Var.b);
                                        animatorSet.addListener(new x32(xn3Var2, cr3Var, qo9Var3, animatorSet, (byte) 2));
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
            new Runnable(arrayList8, j3) { // from class: zq3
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
                        xn3 xn3Var = xn3.this;
                        if (i4 >= size2) {
                            arrayList9.clear();
                            xn3Var.s.remove(arrayList9);
                            return;
                        }
                        Object obj2 = arrayList9.get(i4);
                        i4++;
                        qo9 qo9Var2 = (qo9) obj2;
                        View view2 = qo9Var2.a;
                        xn3Var.v.add(qo9Var2);
                        ViewPropertyAnimator animate2 = view2.animate();
                        animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new br3(xn3Var, qo9Var2, view2, animate2)).start();
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override // h4b
    public final void p(qo9 qo9Var) {
        E(qo9Var);
        View view = qo9Var.a;
        if (!(view instanceof ul3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(qo9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((qo9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((qo9) arrayList.get(i)).a instanceof ul3) {
                    ((ul3) ((qo9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override // h4b
    public final boolean q(qo9 qo9Var, qo9 qo9Var2, bh9 bh9Var, int i, int i2, int i3, int i4) {
        View view = qo9Var.a;
        if (!(view instanceof ul3)) {
            return false;
        }
        E(qo9Var);
        E(qo9Var2);
        View view2 = qo9Var2.a;
        view.setAlpha(1.0f);
        view2.setAlpha(0.0f);
        view2.setTranslationX(0.0f);
        cr3 cr3Var = new cr3();
        cr3Var.a = qo9Var;
        cr3Var.b = qo9Var2;
        cr3Var.c = i;
        cr3Var.d = i2;
        cr3Var.e = i3;
        cr3Var.f = i4;
        this.r.add(cr3Var);
        return true;
    }

    @Override // h4b
    public final boolean r(qo9 qo9Var, bh9 bh9Var, int i, int i2, int i3, int i4) {
        View view = qo9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = qo9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(qo9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r1);
        } else if (i5 == 0) {
            v(qo9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        if (view2 instanceof ul3) {
            ((ul3) view2).setMoving(true);
        } else if (view2 instanceof iq3) {
            ((iq3) view2).a = true;
        }
        dr3 dr3Var = new dr3();
        dr3Var.a = qo9Var;
        dr3Var.b = translationX;
        dr3Var.c = translationY;
        dr3Var.d = i3;
        dr3Var.e = i4;
        this.q.add(dr3Var);
        return true;
    }

    @Override // h4b
    public final void s(qo9 qo9Var, bh9 bh9Var) {
        E(qo9Var);
        this.o.add(qo9Var);
        if (this.A) {
            return;
        }
        ul3 ul3Var = null;
        int i = 0;
        while (true) {
            up3 up3Var = this.D;
            if (i >= up3Var.getChildCount()) {
                break;
            }
            View childAt = up3Var.getChildAt(i);
            if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof ul3)) {
                ul3Var = (ul3) childAt;
            }
            i++;
        }
        if (qo9Var.a == ul3Var) {
            this.z = ul3Var;
        }
    }

    @Override // h4b
    public final void y() {
        xp3 xp3Var = this.E;
        if (xp3Var.c.K0() == 0) {
            View m = xp3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (xp3Var.w == 2) {
                xp3Var.w = (byte) 1;
            }
            co3 co3Var = xp3Var.n;
            if (co3Var != null) {
                co3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((qo9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
