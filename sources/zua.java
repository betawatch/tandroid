// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class zua implements xjf {
    public final /* synthetic */ nva a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ xjf d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ ave f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ n57 i;
    public final /* synthetic */ n0c j;
    public final /* synthetic */ pqd k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ zua(nva nvaVar, long j, boolean[] zArr, xjf xjfVar, Context context, ave aveVar, boolean z, String str, n57 n57Var, n0c n0cVar, pqd pqdVar, int i, long j2) {
        this.a = nvaVar;
        this.b = j;
        this.c = zArr;
        this.d = xjfVar;
        this.e = context;
        this.f = aveVar;
        this.g = z;
        this.h = str;
        this.i = n57Var;
        this.j = n0cVar;
        this.k = pqdVar;
        this.l = i;
        this.m = j2;
    }

    @Override // xjf
    public final void a(Object obj) {
        xjf xjfVar = (xjf) obj;
        nva nvaVar = this.a;
        long j = nvaVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        xjf xjfVar2 = this.d;
        n57 n57Var = this.i;
        n0c n0cVar = this.j;
        pqd pqdVar = this.k;
        int i = this.l;
        if (j >= j2) {
            nvaVar.Y(n57Var, n0cVar, pqdVar, new xta(nvaVar, i, xjfVar, zArr, xjfVar2));
            return;
        }
        boolean n5 = rd7.w1(nvaVar.a).n5();
        Context context = this.e;
        ave aveVar = this.f;
        if (n5) {
            boolean[] zArr2 = {false};
            dxa dxaVar = new dxa(context, aveVar, j2, this.g ? 9 : 0, this.h, new rx1(nvaVar, zArr2, n57Var, n0cVar, pqdVar, zArr, i, xjfVar2, xjfVar), this.m);
            dxaVar.setOnDismissListener(new ov0(nvaVar, xjfVar, zArr2, zArr, xjfVar2, (byte) 2));
            dxaVar.show();
            return;
        }
        if (xjfVar != null) {
            xjfVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && xjfVar2 != null) {
            xjfVar2.a("cancelled");
            zArr[0] = true;
        }
        nva.d0(context, aveVar);
    }
}
