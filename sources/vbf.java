// default package

import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vbf implements pc6 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ n57 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ String f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ yba n;
    public final /* synthetic */ ar6 r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ fcf w;

    public vbf(fcf fcfVar, boolean[] zArr, boolean z, n57 n57Var, String str, int[] iArr, String str2, boolean z2, yba ybaVar, ar6 ar6Var, boolean z3) {
        this.w = fcfVar;
        this.a = zArr;
        this.b = z;
        this.c = n57Var;
        this.d = str;
        this.e = iArr;
        this.f = str2;
        this.h = z2;
        this.n = ybaVar;
        this.r = ar6Var;
        this.s = z3;
    }

    @Override // pc6
    public final void c(h1d h1dVar) {
        if (this.a[0]) {
            return;
        }
        this.n.run();
        fcf fcfVar = this.w;
        HashMap hashMap = fcfVar.N;
        String str = this.d;
        hashMap.remove(str);
        if (h1dVar != null && this.b) {
            fcfVar.O.add(str);
        }
        if (h1dVar != null) {
            fcfVar.a(this.c, this.s, h1dVar, -1, this.f, this.h, true);
        } else {
            this.r.run();
            jq7.e().k(jq7.Y4, 1, md6.M0(2131743297, null));
        }
    }

    @Override // pc6
    public final void e(rc6 rc6Var) {
        ug0 ug0Var;
        h1d h1dVar;
        int i;
        n57 n57Var = this.c;
        if (this.a[0] || !this.b) {
            return;
        }
        try {
            ug0Var = d3i.k(rc6Var, eve.i2, n57Var.q1());
        } catch (Exception e) {
            xc4.g(e, true);
            ug0Var = null;
        }
        fcf fcfVar = this.w;
        fcfVar.N.put(this.d, rc6Var);
        int[] iArr = this.e;
        if (ug0Var != null && iArr[0] == ug0Var.b && ug0Var.c <= iArr[1] && n57Var.k.translatedUntranslatedStart >= 0) {
            jq7.f(fcfVar.currentAccount).k(jq7.P1, n57Var);
            return;
        }
        iArr[0] = ug0Var == null ? -1 : ug0Var.b;
        iArr[1] = ug0Var != null ? ug0Var.c : -1;
        if (ug0Var == null) {
            h1d h1dVar2 = rc6Var.a;
            i = rc6Var.b;
            h1dVar = h1dVar2;
        } else {
            h1dVar = (h1d) ug0Var.d;
            i = ug0Var.a;
        }
        fcfVar.a(this.c, false, h1dVar, Math.max(0, i), this.f, this.h, false);
    }
}
