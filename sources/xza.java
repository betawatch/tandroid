// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xza implements yjf {
    public final /* synthetic */ l0b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ yjf d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ wue f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ z77 i;
    public final /* synthetic */ g2c j;
    public final /* synthetic */ kqd k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ xza(l0b l0bVar, long j, boolean[] zArr, yjf yjfVar, Context context, wue wueVar, boolean z, String str, z77 z77Var, g2c g2cVar, kqd kqdVar, int i, long j2) {
        this.a = l0bVar;
        this.b = j;
        this.c = zArr;
        this.d = yjfVar;
        this.e = context;
        this.f = wueVar;
        this.g = z;
        this.h = str;
        this.i = z77Var;
        this.j = g2cVar;
        this.k = kqdVar;
        this.l = i;
        this.m = j2;
    }

    @Override // yjf
    public final void a(Object obj) {
        yjf yjfVar = (yjf) obj;
        l0b l0bVar = this.a;
        long j = l0bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        yjf yjfVar2 = this.d;
        z77 z77Var = this.i;
        g2c g2cVar = this.j;
        kqd kqdVar = this.k;
        int i = this.l;
        if (j >= j2) {
            l0bVar.Y(z77Var, g2cVar, kqdVar, new xya(l0bVar, i, yjfVar, zArr, yjfVar2));
            return;
        }
        boolean n5 = gg7.w1(l0bVar.a).n5();
        Context context = this.e;
        wue wueVar = this.f;
        if (n5) {
            boolean[] zArr2 = {false};
            c2b c2bVar = new c2b(context, wueVar, j2, this.g ? 9 : 0, this.h, new ey1(l0bVar, zArr2, z77Var, g2cVar, kqdVar, zArr, i, yjfVar2, yjfVar), this.m);
            c2bVar.setOnDismissListener(new sv0(l0bVar, yjfVar, zArr2, zArr, yjfVar2, (byte) 3));
            c2bVar.show();
            return;
        }
        if (yjfVar != null) {
            yjfVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && yjfVar2 != null) {
            yjfVar2.a("cancelled");
            zArr[0] = true;
        }
        l0b.d0(context, wueVar);
    }
}
