// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class vib extends LinearLayout implements a38 {
    public final int a;
    public final fpe b;
    public final uib c;
    public final FrameLayout d;
    public final k3b e;
    public final long f;

    public vib(Context context, int i, boolean z, long j, int i2, krd krdVar, k3b k3bVar) {
        super(context);
        this.e = k3bVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        fpe fpeVar = k3bVar == null ? new fpe(context, null) : new ro9(context, krdVar, k3bVar);
        this.b = fpeVar;
        uib uibVar = new uib(context, i, z, j, i2, krdVar);
        this.c = uibVar;
        uibVar.g = k3bVar == null ? null : (ro9) fpeVar;
        fpeVar.setAdapter(uibVar);
        View k = fpeVar.k(k3bVar == null ? 3 : -2, true);
        View view = new View(context);
        qsd.h(ord.X6, krdVar, view);
        if (k3bVar == null) {
            this.d = null;
            addView(k, tzg.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(tzg.z(-1.0f), tzg.z(1.0f / an.p)));
            setBackgroundColor(ord.u0(ord.b5, krdVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
            frameLayout.addView(k, tzg.e(-1, 48, 48));
        }
        addView(fpeVar, tzg.o(-1, -1));
    }

    public final void a(boolean z) {
        fpe fpeVar = this.b;
        k3b k3bVar = this.e;
        uib uibVar = this.c;
        if (k3bVar == null) {
            uibVar.i();
            fpeVar.m(z);
            return;
        }
        ArrayList arrayList = uibVar.i;
        ArrayList arrayList2 = uibVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((lce) arrayList.get(i2)).A;
        }
        View currentView = fpeVar.getCurrentView();
        int i3 = currentView instanceof tib ? ((tib) currentView).d : 0;
        uibVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((lce) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            fpeVar.m(false);
            return;
        }
        fpeVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((lce) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        fpeVar.setPosition(i6);
        fpeVar.J();
        fpeVar.m(false);
        k3bVar.s();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == e38.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public oo9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof tib) {
            return ((tib) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public fpe getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        e38.f(this.a).b(this, this.f == 0 ? e38.F3 : e38.J3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        e38.f(this.a).n(this, this.f == 0 ? e38.F3 : e38.J3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(ea5 ea5Var) {
        if (ea5Var != null) {
            uib uibVar = this.c;
            if (uibVar.h != ea5Var) {
                uibVar.h = ea5Var;
                fpe fpeVar = this.b;
                ea5Var.c(fpeVar);
                for (View view : fpeVar.getViewPages()) {
                    if (view instanceof tib) {
                        ea5Var.b(((tib) view).a);
                    }
                }
            }
        }
    }
}
