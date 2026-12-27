// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yn3 extends g5b {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final vp3 D;
    public final /* synthetic */ yp3 E;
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
    public vl3 z;

    public yn3(vp3 vp3Var, yp3 yp3Var) {
        this.E = yp3Var;
        this.m = false;
        this.D = vp3Var;
    }

    public final void A() {
        if (k()) {
            return;
        }
        e();
    }

    public final void B(ArrayList arrayList, pp9 pp9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            dr3 dr3Var = (dr3) arrayList.get(size);
            if (C(dr3Var, pp9Var) && dr3Var.a == null && dr3Var.b == null) {
                arrayList.remove(dr3Var);
            }
        }
    }

    public final boolean C(dr3 dr3Var, pp9 pp9Var) {
        if (dr3Var.b == pp9Var) {
            dr3Var.b = null;
        } else {
            if (dr3Var.a != pp9Var) {
                return false;
            }
            dr3Var.a = null;
        }
        View view = pp9Var.a;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(pp9Var);
        return true;
    }

    public final void D() {
        this.B = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.C = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.z = null;
        this.A = false;
    }

    public final void E(pp9 pp9Var) {
        pp9Var.a.animate().setInterpolator(F);
        f(pp9Var);
    }

    @Override // yo9
    public final void f(pp9 pp9Var) {
        View view = pp9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((er3) arrayList.get(size)).a == pp9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(pp9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, pp9Var);
        if (this.o.remove(pp9Var)) {
            if (view instanceof vl3) {
                ((vl3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(pp9Var);
        }
        if (this.p.remove(pp9Var)) {
            if (view instanceof vl3) {
                ((vl3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(pp9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, pp9Var);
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
                if (((er3) arrayList5.get(size4)).a == pp9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(pp9Var);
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
            if (arrayList7.remove(pp9Var)) {
                if (view instanceof vl3) {
                    ((vl3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(pp9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(pp9Var);
        this.v.remove(pp9Var);
        this.y.remove(pp9Var);
        this.w.remove(pp9Var);
        A();
    }

    @Override // yo9
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            er3 er3Var = (er3) arrayList.get(size);
            View view = er3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(er3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            pp9 pp9Var = (pp9) arrayList2.get(size2);
            View view2 = pp9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(pp9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            pp9 pp9Var2 = (pp9) arrayList3.get(size3);
            View view3 = pp9Var2.a;
            if (view3 instanceof vl3) {
                ((vl3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(pp9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            dr3 dr3Var = (dr3) arrayList4.get(size4);
            pp9 pp9Var3 = dr3Var.a;
            if (pp9Var3 != null) {
                C(dr3Var, pp9Var3);
            }
            pp9 pp9Var4 = dr3Var.b;
            if (pp9Var4 != null) {
                C(dr3Var, pp9Var4);
            }
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.t;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    er3 er3Var2 = (er3) arrayList6.get(size6);
                    View view4 = er3Var2.a.a;
                    view4.setTranslationY(0.0f);
                    view4.setTranslationX(0.0f);
                    v(er3Var2.a);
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
                    pp9 pp9Var5 = (pp9) arrayList8.get(size8);
                    View view5 = pp9Var5.a;
                    if (view5 instanceof vl3) {
                        ((vl3) view5).setClipProgress(0.0f);
                    } else {
                        view5.setAlpha(1.0f);
                    }
                    u(pp9Var5);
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
                    dr3 dr3Var2 = (dr3) arrayList10.get(size10);
                    pp9 pp9Var6 = dr3Var2.a;
                    if (pp9Var6 != null) {
                        C(dr3Var2, pp9Var6);
                    }
                    pp9 pp9Var7 = dr3Var2.b;
                    if (pp9Var7 != null) {
                        C(dr3Var2, pp9Var7);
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

    @Override // yo9
    public final boolean k() {
        if (!this.p.isEmpty()) {
            return true;
        }
        ArrayList arrayList = this.r;
        return (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) ? false : true;
    }

    @Override // yo9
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
            pp9 pp9Var = (pp9) obj;
            View view = pp9Var.a;
            this.x.add(pp9Var);
            if (!(view instanceof vl3) || this.A) {
                arrayList = arrayList2;
                i = size;
                j = j2;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new cr3(this, pp9Var, animate, view)).start();
            } else {
                vl3 vl3Var = (vl3) view;
                vl3 vl3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == vl3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = vl3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = vl3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    vl3Var.setElevation(-1.0f);
                    vl3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(vl3Var, sp.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new br3(this, pp9Var, vl3Var, b));
                    duration.start();
                    j = j2;
                } else {
                    i = size;
                    j = j2;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(vl3Var, (Property<vl3, Float>) View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new br3(this, pp9Var, vl3Var, (byte) 1));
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
            new Runnable(this) { // from class: zq3
                public final /* synthetic */ yn3 b;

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
                                yn3 yn3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList7.clear();
                                    yn3Var.t.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    er3 er3Var = (er3) obj2;
                                    pp9 pp9Var2 = er3Var.a;
                                    int i5 = er3Var.b;
                                    int i6 = er3Var.c;
                                    int i7 = er3Var.d;
                                    int i8 = er3Var.e;
                                    View view2 = pp9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        yn3Var.C = i6 - i8;
                                    } else {
                                        yn3Var.B = i10;
                                    }
                                    vl3 vl3Var3 = yn3Var.z;
                                    if (vl3Var3 != null) {
                                        if (yn3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = vl3Var3.getMeasuredHeight();
                                            int i11 = yn3Var.B;
                                            yn3Var.C = measuredHeight3 - i11;
                                            yn3Var.z.setTopClip(i11);
                                            yn3Var.z.setBottomClip(yn3Var.C);
                                        } else if (yn3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = vl3Var3.getMeasuredHeight() - yn3Var.C;
                                            yn3Var.B = measuredHeight4;
                                            yn3Var.z.setTopClip(measuredHeight4);
                                            yn3Var.z.setBottomClip(yn3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    yn3Var.w.add(pp9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new hh3(yn3Var, pp9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                yn3 yn3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList7.clear();
                                    yn3Var2.u.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    dr3 dr3Var = (dr3) obj3;
                                    ArrayList arrayList8 = yn3Var2.y;
                                    pp9 pp9Var3 = dr3Var.a;
                                    pp9 pp9Var4 = dr3Var.b;
                                    if (pp9Var3 != null && pp9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = pp9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(pp9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(dr3Var.a);
                                        arrayList8.add(dr3Var.b);
                                        animatorSet.addListener(new y32(yn3Var2, dr3Var, pp9Var3, animatorSet, (byte) 2));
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
            new Runnable(this) { // from class: zq3
                public final /* synthetic */ yn3 b;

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
                                yn3 yn3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList72.clear();
                                    yn3Var.t.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    er3 er3Var = (er3) obj2;
                                    pp9 pp9Var2 = er3Var.a;
                                    int i5 = er3Var.b;
                                    int i6 = er3Var.c;
                                    int i7 = er3Var.d;
                                    int i8 = er3Var.e;
                                    View view2 = pp9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        yn3Var.C = i6 - i8;
                                    } else {
                                        yn3Var.B = i10;
                                    }
                                    vl3 vl3Var3 = yn3Var.z;
                                    if (vl3Var3 != null) {
                                        if (yn3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = vl3Var3.getMeasuredHeight();
                                            int i11 = yn3Var.B;
                                            yn3Var.C = measuredHeight3 - i11;
                                            yn3Var.z.setTopClip(i11);
                                            yn3Var.z.setBottomClip(yn3Var.C);
                                        } else if (yn3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = vl3Var3.getMeasuredHeight() - yn3Var.C;
                                            yn3Var.B = measuredHeight4;
                                            yn3Var.z.setTopClip(measuredHeight4);
                                            yn3Var.z.setBottomClip(yn3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    yn3Var.w.add(pp9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new hh3(yn3Var, pp9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                yn3 yn3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList72.clear();
                                    yn3Var2.u.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    dr3 dr3Var = (dr3) obj3;
                                    ArrayList arrayList8 = yn3Var2.y;
                                    pp9 pp9Var3 = dr3Var.a;
                                    pp9 pp9Var4 = dr3Var.b;
                                    if (pp9Var3 != null && pp9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = pp9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(pp9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(dr3Var.a);
                                        arrayList8.add(dr3Var.b);
                                        animatorSet.addListener(new y32(yn3Var2, dr3Var, pp9Var3, animatorSet, (byte) 2));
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
            new Runnable(arrayList8, j3) { // from class: ar3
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
                        yn3 yn3Var = yn3.this;
                        if (i4 >= size2) {
                            arrayList9.clear();
                            yn3Var.s.remove(arrayList9);
                            return;
                        }
                        Object obj2 = arrayList9.get(i4);
                        i4++;
                        pp9 pp9Var2 = (pp9) obj2;
                        View view2 = pp9Var2.a;
                        yn3Var.v.add(pp9Var2);
                        ViewPropertyAnimator animate2 = view2.animate();
                        animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new cr3(yn3Var, pp9Var2, view2, animate2)).start();
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override // g5b
    public final void p(pp9 pp9Var) {
        E(pp9Var);
        View view = pp9Var.a;
        if (!(view instanceof vl3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(pp9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((pp9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((pp9) arrayList.get(i)).a instanceof vl3) {
                    ((vl3) ((pp9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override // g5b
    public final boolean q(pp9 pp9Var, pp9 pp9Var2, ai9 ai9Var, int i, int i2, int i3, int i4) {
        View view = pp9Var.a;
        if (!(view instanceof vl3)) {
            return false;
        }
        E(pp9Var);
        E(pp9Var2);
        View view2 = pp9Var2.a;
        view.setAlpha(1.0f);
        view2.setAlpha(0.0f);
        view2.setTranslationX(0.0f);
        dr3 dr3Var = new dr3();
        dr3Var.a = pp9Var;
        dr3Var.b = pp9Var2;
        dr3Var.c = i;
        dr3Var.d = i2;
        dr3Var.e = i3;
        dr3Var.f = i4;
        this.r.add(dr3Var);
        return true;
    }

    @Override // g5b
    public final boolean r(pp9 pp9Var, ai9 ai9Var, int i, int i2, int i3, int i4) {
        View view = pp9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = pp9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(pp9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r1);
        } else if (i5 == 0) {
            v(pp9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        if (view2 instanceof vl3) {
            ((vl3) view2).setMoving(true);
        } else if (view2 instanceof jq3) {
            ((jq3) view2).a = true;
        }
        er3 er3Var = new er3();
        er3Var.a = pp9Var;
        er3Var.b = translationX;
        er3Var.c = translationY;
        er3Var.d = i3;
        er3Var.e = i4;
        this.q.add(er3Var);
        return true;
    }

    @Override // g5b
    public final void s(pp9 pp9Var, ai9 ai9Var) {
        E(pp9Var);
        this.o.add(pp9Var);
        if (this.A) {
            return;
        }
        vl3 vl3Var = null;
        int i = 0;
        while (true) {
            vp3 vp3Var = this.D;
            if (i >= vp3Var.getChildCount()) {
                break;
            }
            View childAt = vp3Var.getChildAt(i);
            if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof vl3)) {
                vl3Var = (vl3) childAt;
            }
            i++;
        }
        if (pp9Var.a == vl3Var) {
            this.z = vl3Var;
        }
    }

    @Override // g5b
    public final void y() {
        yp3 yp3Var = this.E;
        if (yp3Var.c.K0() == 0) {
            View m = yp3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (yp3Var.w == 2) {
                yp3Var.w = (byte) 1;
            }
            do3 do3Var = yp3Var.n;
            if (do3Var != null) {
                do3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((pp9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
