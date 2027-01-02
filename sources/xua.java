// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xua implements xjf {
    public final /* synthetic */ nva a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ qjf e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ ave g;
    public final /* synthetic */ hnb h;
    public final /* synthetic */ String i;

    public /* synthetic */ xua(nva nvaVar, long j, int i, boolean[] zArr, qjf qjfVar, Context context, ave aveVar, hnb hnbVar, String str) {
        this.a = nvaVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = qjfVar;
        this.f = context;
        this.g = aveVar;
        this.h = hnbVar;
        this.i = str;
    }

    @Override // xjf
    public final void a(Object obj) {
        xjf xjfVar = (xjf) obj;
        nva nvaVar = this.a;
        long j = nvaVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        qjf qjfVar = this.e;
        hnb hnbVar = this.h;
        String str = this.i;
        if (j >= j2) {
            nvaVar.Z(str, hnbVar, new vta(xjfVar, zArr, qjfVar));
            return;
        }
        boolean n5 = rd7.w1(this.c).n5();
        Context context = this.f;
        ave aveVar = this.g;
        if (n5) {
            boolean[] zArr2 = {false};
            dxa dxaVar = new dxa(context, aveVar, j2, 1, hnbVar.title, new lb7((Object) nvaVar, (Object) zArr2, (Object) str, (Object) hnbVar, (Object) zArr, (Object) qjfVar, (Object) xjfVar, (byte) 19), 0L);
            dxaVar.setOnDismissListener(new ov0(nvaVar, xjfVar, zArr2, zArr, qjfVar, (byte) 3));
            dxaVar.show();
            return;
        }
        if (xjfVar != null) {
            xjfVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            qjfVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        nva.d0(context, aveVar);
    }
}
