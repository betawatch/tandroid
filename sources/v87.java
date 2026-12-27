// default package

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class v87 {
    public final /* synthetic */ byte a;
    public int b;
    public boolean c;
    public boolean d;
    public final Object e;
    public final Object f;
    public Object g;
    public Object h;
    public Object i;
    public final Object j;
    public Object k;

    public v87(ob5 ob5Var, x87 x87Var, p87 p87Var, int i, x87 x87Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(ob5Var);
        this.g = x87Var;
        this.e = p87Var;
        this.b = i;
        this.f = ob5Var.d;
        this.h = x87Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        ob5Var.a.postDelayed(new u87(this, (byte) 1), 15000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                p87 p87Var = (p87) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (p87Var != null) {
                        p87Var.h(0);
                        p87Var.d();
                        break;
                    }
                }
                break;
            default:
                pn9 pn9Var = (pn9) obj;
                ValueAnimator valueAnimator = (ValueAnimator) this.g;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                } else if (!pn9Var.Z1) {
                }
                pn9Var.setVerticalScrollBarEnabled(true);
                pn9Var.Z1 = false;
                un9 adapter = pn9Var.getAdapter();
                if (adapter instanceof sm9) {
                    ((sm9) adapter).E();
                }
                this.g = null;
                int childCount = pn9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = pn9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof pw5) {
                        ((pw5) childAt).b(false, false);
                    }
                }
                break;
        }
    }

    public final void b() {
        sc1 sc1Var;
        x87 x87Var = (x87) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        z87.b();
        if (this.c || this.d) {
            return;
        }
        ob5 ob5Var = (ob5) weakReference.get();
        if (ob5Var == null || ob5Var.g != this || ((sc1Var = (sc1) this.k) != null && sc1Var.isCancelled())) {
            a();
            return;
        }
        this.c = true;
        ob5Var.g = null;
        ob5 ob5Var2 = (ob5) weakReference.get();
        if (ob5Var2 != null) {
            HashMap hashMap = ob5Var2.b;
            if (ob5Var2.d == x87Var) {
                Message obtainMessage = ob5Var2.a.obtainMessage(q28.l4, x87Var);
                obtainMessage.arg1 = i;
                obtainMessage.sendToTarget();
                p87 p87Var = ob5Var2.e;
                if (p87Var != null) {
                    p87Var.h(i);
                    ob5Var2.e.d();
                }
                if (!hashMap.isEmpty()) {
                    for (p87 p87Var2 : hashMap.values()) {
                        p87Var2.h(i);
                        p87Var2.d();
                    }
                    hashMap.clear();
                }
                ob5Var2.e = null;
            }
        }
        ob5 ob5Var3 = (ob5) weakReference.get();
        if (ob5Var3 != null) {
            x87 x87Var2 = (x87) this.g;
            ob5Var3.d = x87Var2;
            ob5Var3.e = (p87) this.e;
            x87 x87Var3 = (x87) this.h;
            lb5 lb5Var = ob5Var3.a;
            if (x87Var3 == null) {
                Message obtainMessage2 = lb5Var.obtainMessage(q28.k4, new hd8(x87Var, x87Var2));
                obtainMessage2.arg1 = i;
                obtainMessage2.sendToTarget();
            } else {
                Message obtainMessage3 = lb5Var.obtainMessage(q28.m4, new hd8(x87Var3, x87Var2));
                obtainMessage3.arg1 = i;
                obtainMessage3.sendToTarget();
            }
            ob5Var3.b.clear();
            ob5Var3.g();
            ob5Var3.l();
            ArrayList arrayList = (ArrayList) this.i;
            if (arrayList != null) {
                ob5Var3.d.n(arrayList);
            }
        }
    }

    public final void c(int i, int i2, boolean z) {
        d(i, i2, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(int i, int i2, boolean z, boolean z2) {
        un9 un9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        vh6 vh6Var = (vh6) this.f;
        pn9 pn9Var = (pn9) this.e;
        if (pn9Var.Z1) {
            return;
        }
        if (pn9Var.getItemAnimator() != null) {
            if (z2) {
                zn9 itemAnimator = pn9Var.getItemAnimator();
                qm9 qm9Var = new qm9(this, i, i2, z);
                if (itemAnimator.k()) {
                    itemAnimator.b.add(qm9Var);
                    return;
                }
                d(i, i2, z, false);
            } else if (pn9Var.getItemAnimator().k()) {
                return;
            }
        }
        if (this.b == -1) {
            vh6Var.h1(i, i2, z);
            return;
        }
        int childCount = pn9Var.getChildCount();
        if (childCount == 0 || pn9Var.getVisibility() != 0 || !wp7.g1().getBoolean("view_animations", true)) {
            vh6Var.h1(i, i2, z);
            return;
        }
        boolean z3 = this.b == 0;
        pn9Var.setScrollEnabled(false);
        ArrayList arrayList = new ArrayList();
        sparseArray.clear();
        un9 adapter = pn9Var.getAdapter();
        hashMap.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = pn9Var.getChildAt(i3);
            arrayList.add(childAt);
            vh6Var.getClass();
            sparseArray.put(bo9.G(childAt), childAt);
            if (adapter == null || !(adapter.b || this.c)) {
                un9Var = adapter;
            } else {
                if (this.c) {
                    int b = ((co9) childAt.getLayoutParams()).a.b();
                    if (b < 0) {
                        un9Var = adapter;
                        i3++;
                        adapter = un9Var;
                    } else {
                        un9Var = adapter;
                        j = adapter.c(b);
                    }
                } else {
                    un9Var = adapter;
                    j = ((co9) childAt.getLayoutParams()).a.e;
                }
                hashMap.put(Long.valueOf(j), childAt);
            }
            if (childAt instanceof pw5) {
                ((pw5) childAt).b(true, true);
            }
            i3++;
            adapter = un9Var;
        }
        un9 un9Var2 = adapter;
        pn9Var.I0();
        pn9Var.u0();
        la laVar = pn9Var.d;
        laVar.l((ArrayList) laVar.d);
        laVar.l((ArrayList) laVar.e);
        laVar.b = 0;
        ul2 ul2Var = pn9Var.b;
        un9 un9Var3 = pn9Var.x;
        ul2Var.e(un9Var3, un9Var3);
        pn9Var.y0.f = true;
        pn9Var.e.j0();
        ul2Var.m();
        sm9 sm9Var = un9Var2 instanceof sm9 ? (sm9) un9Var2 : null;
        vh6Var.h1(i, i2, z);
        if (un9Var2 != null) {
            un9Var2.f();
        }
        pn9Var.I0();
        pn9Var.setVerticalScrollBarEnabled(false);
        w3h w3hVar = (w3h) this.i;
        if (w3hVar != null) {
            w3hVar.c();
        }
        pn9Var.Z1 = true;
        if (sm9Var != null) {
            sm9Var.c = true;
            sm9Var.d = false;
            sm9Var.e.clear();
            sm9Var.f.clear();
        }
        pn9Var.addOnLayoutChangeListener(new rm9(this, un9Var2, arrayList, z3, sm9Var));
    }

    public void e(int i) {
        this.b = i;
    }

    public v87(pn9 pn9Var, vh6 vh6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = pn9Var;
        this.f = vh6Var;
    }
}
