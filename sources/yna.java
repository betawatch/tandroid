// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class yna implements Runnable {
    public final /* synthetic */ kk7 H;
    public final /* synthetic */ gz8 I;
    public final /* synthetic */ ArrayList J;
    public final /* synthetic */ ArrayList K;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ vh7 f;
    public final /* synthetic */ vh7 h;
    public final /* synthetic */ gx1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ hna w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ yna(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, vh7 vh7Var, vh7 vh7Var2, gx1 gx1Var, boolean z, int i, hna hnaVar, long j2, long j3, kk7 kk7Var, gz8 gz8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = vh7Var;
        this.h = vh7Var2;
        this.n = gx1Var;
        this.r = z;
        this.s = i;
        this.w = hnaVar;
        this.x = j2;
        this.y = j3;
        this.H = kk7Var;
        this.I = gz8Var;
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
        wpa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.H, this.I, this.w, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, null, this.r, false);
    }
}
