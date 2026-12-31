// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class wza implements yjf {
    public final /* synthetic */ l0b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ rjf e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ wue g;
    public final /* synthetic */ bsb h;
    public final /* synthetic */ String i;

    public /* synthetic */ wza(l0b l0bVar, long j, int i, boolean[] zArr, rjf rjfVar, Context context, wue wueVar, bsb bsbVar, String str) {
        this.a = l0bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = rjfVar;
        this.f = context;
        this.g = wueVar;
        this.h = bsbVar;
        this.i = str;
    }

    @Override // yjf
    public final void a(Object obj) {
        yjf yjfVar = (yjf) obj;
        l0b l0bVar = this.a;
        long j = l0bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        rjf rjfVar = this.e;
        bsb bsbVar = this.h;
        String str = this.i;
        if (j >= j2) {
            l0bVar.Z(str, bsbVar, new pya(yjfVar, zArr, rjfVar));
            return;
        }
        boolean n5 = gg7.w1(this.c).n5();
        Context context = this.f;
        wue wueVar = this.g;
        if (n5) {
            boolean[] zArr2 = {false};
            c2b c2bVar = new c2b(context, wueVar, j2, 1, bsbVar.title, new yd7((Object) l0bVar, (Object) zArr2, (Object) str, (Object) bsbVar, (Object) zArr, (Object) rjfVar, (Object) yjfVar, (byte) 19), 0L);
            c2bVar.setOnDismissListener(new sv0(l0bVar, yjfVar, zArr2, zArr, rjfVar, (byte) 2));
            c2bVar.show();
            return;
        }
        if (yjfVar != null) {
            yjfVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            rjfVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        l0b.d0(context, wueVar);
    }
}
