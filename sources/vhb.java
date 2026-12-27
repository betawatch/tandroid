// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vhb extends ine {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final bqd e;
    public final long f;
    public sn9 g;
    public da5 h;
    public final ArrayList i = new ArrayList();

    public vhb(Context context, int i, boolean z, long j, int i2, bqd bqdVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = bqdVar;
        this.f = j;
        i();
    }

    @Override // ine
    public final void b(View view, int i, int i2) {
        sn9 sn9Var = this.g;
        if (sn9Var != null) {
            sn9Var.L(view);
        }
    }

    @Override // ine
    public final View d(int i) {
        uhb uhbVar = new uhb(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            uhbVar.setClipChildren(false);
            uhbVar.setClipToPadding(false);
            qce qceVar = uhbVar.a;
            qceVar.setClipToPadding(false);
            qceVar.A1(an.M(12.0f), an.M(16.0f), false);
            qceVar.j3.r = false;
            qceVar.setCaptureSectionsDecoratorAllowed(true);
            qceVar.setOverScrollMode(0);
            da5 da5Var = this.h;
            if (da5Var != null) {
                da5Var.b(qceVar);
            }
        }
        return uhbVar;
    }

    @Override // ine
    public final int e() {
        return this.i.size();
    }

    @Override // ine
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : oo6.M0(2131744371, null) : oo6.M0(2131744372, null) : oo6.M0(2131744373, null);
    }

    @Override // ine
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((zae) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            tfb v = tfb.v(i, this.c);
            arrayList.add(zae.F(0));
            if (v.K(1)) {
                arrayList.add(zae.F(1));
            }
            if (v.K(2)) {
                arrayList.add(zae.F(2));
                return;
            }
            return;
        }
        bw0 g = bw0.g(i);
        arrayList.add(zae.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(zae.F(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(zae.F(2));
    }
}
