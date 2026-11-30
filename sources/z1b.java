// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z1b extends elc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final kqb e;
    public final long f;
    public p99 g;
    public sz4 h;
    public final ArrayList i = new ArrayList();

    public z1b(Context context, int i, boolean z, long j, int i2, kqb kqbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = kqbVar;
        this.f = j;
        i();
    }

    @Override // elc
    public final void b(View view, int i, int i2) {
        p99 p99Var = this.g;
        if (p99Var != null) {
            p99Var.M(view);
        }
    }

    @Override // elc
    public final View d(int i) {
        y1b y1bVar = new y1b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            y1bVar.setClipChildren(false);
            y1bVar.setClipToPadding(false);
            hcc hccVar = y1bVar.a;
            hccVar.setClipToPadding(false);
            hccVar.v1(gl.M(12.0f), gl.M(16.0f), false);
            hccVar.g3.r = false;
            hccVar.setCaptureSectionsDecoratorAllowed(true);
            hccVar.setOverScrollMode(0);
            sz4 sz4Var = this.h;
            if (sz4Var != null) {
                sz4Var.b(hccVar);
            }
        }
        return y1bVar;
    }

    @Override // elc
    public final int e() {
        return this.i.size();
    }

    @Override // elc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : sc6.M0(2131744567, null) : sc6.M0(2131744568, null) : sc6.M0(2131744569, null);
    }

    @Override // elc
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((tac) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            wza v = wza.v(i, this.c);
            arrayList.add(tac.D(0));
            if (v.K(1)) {
                arrayList.add(tac.D(1));
            }
            if (v.K(2)) {
                arrayList.add(tac.D(2));
                return;
            }
            return;
        }
        kt0 g = kt0.g(i);
        arrayList.add(tac.D(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(tac.D(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(tac.D(2));
    }
}
