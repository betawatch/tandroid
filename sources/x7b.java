// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x7b extends LinearLayout implements zu7 {
    public final int a;
    public final mrc b;
    public final w7b c;
    public final FrameLayout d;
    public final cta e;
    public final long f;

    public x7b(Context context, int i, boolean z, long j, int i2, iwb iwbVar, cta ctaVar) {
        super(context);
        this.e = ctaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        mrc mrcVar = ctaVar == null ? new mrc(context, null) : new kf9(context, iwbVar, ctaVar);
        this.b = mrcVar;
        w7b w7bVar = new w7b(context, i, z, j, i2, iwbVar);
        this.c = w7bVar;
        w7bVar.g = ctaVar == null ? null : (kf9) mrcVar;
        mrcVar.setAdapter(w7bVar);
        View k = mrcVar.k(ctaVar == null ? 3 : -2, true);
        View view = new View(context);
        lxb.h(nwb.d7, iwbVar, view);
        if (ctaVar == null) {
            this.d = null;
            addView(k, k1f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(k1f.z(-1.0f), k1f.z(1.0f / bm.p)));
            setBackgroundColor(nwb.w0(nwb.h5, iwbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            frameLayout.addView(k, k1f.e(-1, 48, 48));
        }
        addView(mrcVar, k1f.o(-1, -1));
    }

    public final void a(boolean z) {
        mrc mrcVar = this.b;
        cta ctaVar = this.e;
        w7b w7bVar = this.c;
        if (ctaVar == null) {
            w7bVar.i();
            mrcVar.l(z);
            return;
        }
        ArrayList arrayList = w7bVar.i;
        ArrayList arrayList2 = w7bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((sgc) arrayList.get(i2)).A;
        }
        View currentView = mrcVar.getCurrentView();
        int i3 = currentView instanceof v7b ? ((v7b) currentView).d : 0;
        w7bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((sgc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            mrcVar.l(false);
            return;
        }
        mrcVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((sgc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        mrcVar.setPosition(i6);
        mrcVar.J();
        mrcVar.l(false);
        ctaVar.s();
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == dv7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public hf9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof v7b) {
            return ((v7b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public mrc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        dv7.f(this.a).b(this, this.f == 0 ? dv7.C3 : dv7.G3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        dv7.f(this.a).n(this, this.f == 0 ? dv7.C3 : dv7.G3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(y35 y35Var) {
        if (y35Var != null) {
            w7b w7bVar = this.c;
            if (w7bVar.h != y35Var) {
                w7bVar.h = y35Var;
                mrc mrcVar = this.b;
                y35Var.c(mrcVar);
                for (View view : mrcVar.getViewPages()) {
                    if (view instanceof v7b) {
                        y35Var.b(((v7b) view).a);
                    }
                }
            }
        }
    }
}
