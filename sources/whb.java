// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class whb extends LinearLayout implements m28 {
    public final int a;
    public final qne b;
    public final vhb c;
    public final FrameLayout d;
    public final l2b e;
    public final long f;

    public whb(Context context, int i, boolean z, long j, int i2, bqd bqdVar, l2b l2bVar) {
        super(context);
        this.e = l2bVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        qne qneVar = l2bVar == null ? new qne(context, null) : new sn9(context, bqdVar, l2bVar);
        this.b = qneVar;
        vhb vhbVar = new vhb(context, i, z, j, i2, bqdVar);
        this.c = vhbVar;
        vhbVar.g = l2bVar == null ? null : (sn9) qneVar;
        qneVar.setAdapter(vhbVar);
        View k = qneVar.k(l2bVar == null ? 3 : -2, true);
        View view = new View(context);
        hrd.h(fqd.X6, bqdVar, view);
        if (l2bVar == null) {
            this.d = null;
            addView(k, hyg.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(hyg.z(-1.0f), hyg.z(1.0f / an.p)));
            setBackgroundColor(fqd.u0(fqd.b5, bqdVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
            frameLayout.addView(k, hyg.e(-1, 48, 48));
        }
        addView(qneVar, hyg.o(-1, -1));
    }

    public final void a(boolean z) {
        qne qneVar = this.b;
        l2b l2bVar = this.e;
        vhb vhbVar = this.c;
        if (l2bVar == null) {
            vhbVar.i();
            qneVar.m(z);
            return;
        }
        ArrayList arrayList = vhbVar.i;
        ArrayList arrayList2 = vhbVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((zae) arrayList.get(i2)).A;
        }
        View currentView = qneVar.getCurrentView();
        int i3 = currentView instanceof uhb ? ((uhb) currentView).d : 0;
        vhbVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((zae) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            qneVar.m(false);
            return;
        }
        qneVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((zae) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        qneVar.setPosition(i6);
        qneVar.J();
        qneVar.m(false);
        l2bVar.s();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == q28.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public pn9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof uhb) {
            return ((uhb) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public qne getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        q28.f(this.a).b(this, this.f == 0 ? q28.F3 : q28.J3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        q28.f(this.a).n(this, this.f == 0 ? q28.F3 : q28.J3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(da5 da5Var) {
        if (da5Var != null) {
            vhb vhbVar = this.c;
            if (vhbVar.h != da5Var) {
                vhbVar.h = da5Var;
                qne qneVar = this.b;
                da5Var.c(qneVar);
                for (View view : qneVar.getViewPages()) {
                    if (view instanceof uhb) {
                        da5Var.b(((uhb) view).a);
                    }
                }
            }
        }
    }
}
