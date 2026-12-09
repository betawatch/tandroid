// default package

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class z17 implements h87 {
    public final /* synthetic */ byte a;
    public int b;
    public boolean c;
    public boolean d;
    public final Object e;
    public final Object f;
    public Object h;
    public Object n;
    public Object r;
    public final Object s;
    public Object w;

    public z17(e55 e55Var, b27 b27Var, t17 t17Var, int i, b27 b27Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.w = null;
        this.c = false;
        this.d = false;
        this.s = new WeakReference(e55Var);
        this.h = b27Var;
        this.e = t17Var;
        this.b = i;
        this.f = e55Var.d;
        this.n = b27Var2;
        this.r = arrayList != null ? new ArrayList(arrayList) : null;
        e55Var.a.postDelayed(new y17(this, (byte) 1), 15000L);
    }

    @Override // h87
    public final boolean a() {
        return false;
    }

    @Override // h87
    public final void b(gua guaVar, t7 t7Var) {
        boolean z = guaVar != null;
        if (this.c != z) {
            this.c = z;
            View view = (View) this.r;
            if (z) {
                this.b = view.getVisibility();
                ((View) this.r).setVisibility(4);
            } else if (view.getVisibility() == 4) {
                ((View) this.r).setVisibility(this.b);
            }
        }
    }

    @Override // h87
    public final boolean c(t7 t7Var, RectF rectF) {
        rectF.set(0.0f, 0.0f, ((View) this.r).getWidth(), ((View) this.r).getHeight());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                t17 t17Var = (t17) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (t17Var != null) {
                        t17Var.h(0);
                        t17Var.d();
                        break;
                    }
                }
                break;
            default:
                ValueAnimator valueAnimator = (ValueAnimator) this.h;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                hf9 hf9Var = (hf9) obj;
                hf9Var.setVerticalScrollBarEnabled(true);
                hf9Var.W1 = false;
                mf9 adapter = hf9Var.getAdapter();
                if (adapter instanceof je9) {
                    ((je9) adapter).E();
                }
                this.h = null;
                int childCount = hf9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = hf9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof cq5) {
                        ((cq5) childAt).b(false, false);
                    }
                }
                break;
        }
    }

    @Override // h87
    public final boolean e() {
        return false;
    }

    @Override // h87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // h87
    public final boolean g() {
        return true;
    }

    @Override // h87
    public final int getButtonsGlassBackgroundColor() {
        wm0 wm0Var = (wm0) this.n;
        return wm0Var.a(wm0Var.e);
    }

    @Override // h87
    public final im0 getButtonsGlassColorProvider() {
        return (wm0) this.n;
    }

    @Override // h87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // h87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // h87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // h87
    public final im0 getMenuGlassColorProvider() {
        return (wm0) this.n;
    }

    @Override // h87
    public final View getMenuHostView() {
        return (View) this.r;
    }

    @Override // h87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // h87
    public final iwb getMenuResourcesProvider() {
        return (iwb) this.h;
    }

    @Override // h87
    public final int getMenuRise() {
        return 0;
    }

    @Override // h87
    public final View getMenuView() {
        return (View) this.r;
    }

    @Override // h87
    public final gua getOpenMenuOverlay() {
        if (this.c) {
            return (gua) this.e;
        }
        return null;
    }

    @Override // h87
    public final boolean h() {
        return false;
    }

    @Override // h87
    public final boolean i() {
        int[] iArr = (int[]) this.s;
        Rect rect = (Rect) this.w;
        View view = (View) this.r;
        if (view == null || this.d) {
            return false;
        }
        view.getLocationOnScreen(iArr);
        ((View) this.r).getWindowVisibleDisplayFrame(rect);
        return (((View) this.r).getHeight() / 2) + iArr[1] > (rect.height() > 0 ? rect.centerY() : bm.q.y / 2);
    }

    @Override // h87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // h87
    public final qm0 k(gua guaVar) {
        qm0 c = ((nh0) this.f).e.c(guaVar, null, false);
        c.q((wm0) this.n);
        js8.r(c, bm.M(21.0f), 6.0f);
        return c;
    }

    @Override // h87
    public final boolean l() {
        return false;
    }

    public final void m() {
        gb1 gb1Var;
        b27 b27Var = (b27) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.s;
        d27.b();
        if (this.c || this.d) {
            return;
        }
        e55 e55Var = (e55) weakReference.get();
        if (e55Var == null || e55Var.g != this || ((gb1Var = (gb1) this.w) != null && gb1Var.isCancelled())) {
            d();
            return;
        }
        this.c = true;
        e55Var.g = null;
        e55 e55Var2 = (e55) weakReference.get();
        if (e55Var2 != null) {
            HashMap hashMap = e55Var2.b;
            if (e55Var2.d == b27Var) {
                Message obtainMessage = e55Var2.a.obtainMessage(dv7.l4, b27Var);
                obtainMessage.arg1 = i;
                obtainMessage.sendToTarget();
                t17 t17Var = e55Var2.e;
                if (t17Var != null) {
                    t17Var.h(i);
                    e55Var2.e.d();
                }
                if (!hashMap.isEmpty()) {
                    for (t17 t17Var2 : hashMap.values()) {
                        t17Var2.h(i);
                        t17Var2.d();
                    }
                    hashMap.clear();
                }
                e55Var2.e = null;
            }
        }
        e55 e55Var3 = (e55) weakReference.get();
        if (e55Var3 != null) {
            b27 b27Var2 = (b27) this.h;
            e55Var3.d = b27Var2;
            e55Var3.e = (t17) this.e;
            b27 b27Var3 = (b27) this.n;
            b55 b55Var = e55Var3.a;
            if (b27Var3 == null) {
                Message obtainMessage2 = b55Var.obtainMessage(dv7.k4, new n58(b27Var, b27Var2));
                obtainMessage2.arg1 = i;
                obtainMessage2.sendToTarget();
            } else {
                Message obtainMessage3 = b55Var.obtainMessage(dv7.m4, new n58(b27Var3, b27Var2));
                obtainMessage3.arg1 = i;
                obtainMessage3.sendToTarget();
            }
            e55Var3.b.clear();
            e55Var3.g();
            e55Var3.l();
            ArrayList arrayList = (ArrayList) this.r;
            if (arrayList != null) {
                e55Var3.d.n(arrayList);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(int i, int i2, boolean z, boolean z2) {
        mf9 mf9Var;
        long j;
        HashMap hashMap = (HashMap) this.w;
        SparseArray sparseArray = (SparseArray) this.s;
        ra6 ra6Var = (ra6) this.f;
        hf9 hf9Var = (hf9) this.e;
        if (hf9Var.W1) {
            return;
        }
        if (hf9Var.getItemAnimator() != null) {
            if (z2) {
                rf9 itemAnimator = hf9Var.getItemAnimator();
                he9 he9Var = new he9(this, i, i2, z);
                if (itemAnimator.k()) {
                    itemAnimator.b.add(he9Var);
                    return;
                }
                n(i, i2, z, false);
            } else if (hf9Var.getItemAnimator().k()) {
                return;
            }
        }
        if (this.b == -1) {
            ra6Var.h1(i, i2, z);
            return;
        }
        int childCount = hf9Var.getChildCount();
        if (childCount == 0 || hf9Var.getVisibility() != 0 || !xi7.e1().getBoolean("view_animations", true)) {
            ra6Var.h1(i, i2, z);
            return;
        }
        boolean z3 = this.b == 0;
        hf9Var.setScrollEnabled(false);
        ArrayList arrayList = new ArrayList();
        sparseArray.clear();
        mf9 adapter = hf9Var.getAdapter();
        hashMap.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = hf9Var.getChildAt(i3);
            arrayList.add(childAt);
            ra6Var.getClass();
            sparseArray.put(tf9.G(childAt), childAt);
            if (adapter == null || !(adapter.b || this.c)) {
                mf9Var = adapter;
            } else {
                if (this.c) {
                    int b = ((uf9) childAt.getLayoutParams()).a.b();
                    if (b < 0) {
                        mf9Var = adapter;
                        i3++;
                        adapter = mf9Var;
                    } else {
                        mf9Var = adapter;
                        j = adapter.c(b);
                    }
                } else {
                    mf9Var = adapter;
                    j = ((uf9) childAt.getLayoutParams()).a.e;
                }
                hashMap.put(Long.valueOf(j), childAt);
            }
            if (childAt instanceof cq5) {
                ((cq5) childAt).b(true, true);
            }
            i3++;
            adapter = mf9Var;
        }
        mf9 mf9Var2 = adapter;
        hf9Var.G0();
        hf9Var.s0();
        ka kaVar = hf9Var.d;
        kaVar.l((ArrayList) kaVar.d);
        kaVar.l((ArrayList) kaVar.e);
        kaVar.b = 0;
        mj2 mj2Var = hf9Var.b;
        mf9 mf9Var3 = hf9Var.x;
        mj2Var.e(mf9Var3, mf9Var3);
        hf9Var.v0.f = true;
        hf9Var.e.k0();
        mj2Var.m();
        je9 je9Var = mf9Var2 instanceof je9 ? (je9) mf9Var2 : null;
        ra6Var.h1(i, i2, z);
        if (mf9Var2 != null) {
            mf9Var2.f();
        }
        hf9Var.G0();
        hf9Var.setVerticalScrollBarEnabled(false);
        t6f t6fVar = (t6f) this.r;
        if (t6fVar != null) {
            t6fVar.c();
        }
        hf9Var.W1 = true;
        if (je9Var != null) {
            je9Var.c = true;
            je9Var.d = false;
            je9Var.e.clear();
            je9Var.f.clear();
        }
        hf9Var.addOnLayoutChangeListener(new ie9(this, mf9Var2, arrayList, z3, je9Var));
    }

    public void o(int i) {
        this.b = i;
    }

    @Override // h87
    public final void setMenuGlassFrostedProgress(float f) {
        t45 t45Var = ((nh0) this.f).f;
        if (t45Var != null) {
            t45Var.j(f);
        }
    }

    public z17(hf9 hf9Var, ra6 ra6Var) {
        this.a = (byte) 1;
        this.s = new SparseArray();
        this.w = new HashMap();
        this.e = hf9Var;
        this.f = ra6Var;
    }

    public z17(gua guaVar, nh0 nh0Var, iwb iwbVar) {
        this.a = (byte) 2;
        this.b = 0;
        this.s = new int[2];
        this.w = new Rect();
        this.e = guaVar;
        this.f = nh0Var;
        this.h = iwbVar;
        this.n = v2e.l(iwbVar);
    }
}
