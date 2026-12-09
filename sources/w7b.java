// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class w7b extends erc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final iwb e;
    public final long f;
    public kf9 g;
    public y35 h;
    public final ArrayList i = new ArrayList();

    public w7b(Context context, int i, boolean z, long j, int i2, iwb iwbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = iwbVar;
        this.f = j;
        i();
    }

    @Override // erc
    public final void b(View view, int i, int i2) {
        kf9 kf9Var = this.g;
        if (kf9Var != null) {
            kf9Var.L(view);
        }
    }

    @Override // erc
    public final View d(int i) {
        v7b v7bVar = new v7b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            v7bVar.setClipChildren(false);
            v7bVar.setClipToPadding(false);
            gic gicVar = v7bVar.a;
            gicVar.setClipToPadding(false);
            gicVar.z1(bm.M(12.0f), bm.M(16.0f), false);
            gicVar.h3.r = false;
            gicVar.setCaptureSectionsDecoratorAllowed(true);
            gicVar.setOverScrollMode(0);
            y35 y35Var = this.h;
            if (y35Var != null) {
                y35Var.b(gicVar);
            }
        }
        return v7bVar;
    }

    @Override // erc
    public final int e() {
        return this.i.size();
    }

    @Override // erc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : kh6.M0(2131744508, null) : kh6.M0(2131744509, null) : kh6.M0(2131744510, null);
    }

    @Override // erc
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((sgc) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            s5b v = s5b.v(i, this.c);
            arrayList.add(sgc.E(0));
            if (v.K(1)) {
                arrayList.add(sgc.E(1));
            }
            if (v.K(2)) {
                arrayList.add(sgc.E(2));
                return;
            }
            return;
        }
        tu0 g = tu0.g(i);
        arrayList.add(sgc.E(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(sgc.E(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(sgc.E(2));
    }
}
