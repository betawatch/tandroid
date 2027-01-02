// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v4a implements Runnable {
    public final /* synthetic */ s77 H;
    public final /* synthetic */ w80 I;
    public final /* synthetic */ ArrayList J;
    public final /* synthetic */ ArrayList K;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ l5 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ n57 f;
    public final /* synthetic */ n57 h;
    public final /* synthetic */ bu1 n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ j4a w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ v4a(ArrayList arrayList, ArrayList arrayList2, l5 l5Var, ArrayList arrayList3, long j, n57 n57Var, n57 n57Var2, bu1 bu1Var, boolean z, int i, j4a j4aVar, long j2, long j3, s77 s77Var, w80 w80Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = l5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = n57Var;
        this.h = n57Var2;
        this.n = bu1Var;
        this.r = z;
        this.s = i;
        this.w = j4aVar;
        this.x = j2;
        this.y = j3;
        this.H = s77Var;
        this.I = w80Var;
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
        u6a.U(this.s, this.e, 0L, this.x, this.y, this.c, this.I, this.n, null, this.f, this.h, null, this.H, this.w, null, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, this.r, false);
    }
}
