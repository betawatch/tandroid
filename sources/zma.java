// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class zma implements Runnable {
    public final /* synthetic */ wj7 H;
    public final /* synthetic */ gy8 I;
    public final /* synthetic */ ArrayList J;
    public final /* synthetic */ ArrayList K;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ hh7 f;
    public final /* synthetic */ hh7 h;
    public final /* synthetic */ fx1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ hma w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ zma(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, hh7 hh7Var, hh7 hh7Var2, fx1 fx1Var, boolean z, int i, hma hmaVar, long j2, long j3, wj7 wj7Var, gy8 gy8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = hh7Var;
        this.h = hh7Var2;
        this.n = fx1Var;
        this.r = z;
        this.s = i;
        this.w = hmaVar;
        this.x = j2;
        this.y = j3;
        this.H = wj7Var;
        this.I = gy8Var;
        this.J = arrayList4;
        this.K = arrayList5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.b;
        if (isEmpty && arrayList2.isEmpty()) {
            return;
        }
        xoa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.H, this.I, this.w, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, null, this.r, false);
    }
}
