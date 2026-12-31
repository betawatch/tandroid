// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class y5g implements Runnable {
    public final /* synthetic */ gg7 a;
    public final /* synthetic */ s8d[] b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ ConnectionsManager f;
    public final /* synthetic */ j52 h;
    public final /* synthetic */ String n;

    public /* synthetic */ y5g(gg7 gg7Var, s8d[] s8dVarArr, double d, double d2, int[] iArr, ConnectionsManager connectionsManager, j52 j52Var, String str) {
        this.a = gg7Var;
        this.b = s8dVarArr;
        this.c = d;
        this.d = d2;
        this.e = iArr;
        this.f = connectionsManager;
        this.h = j52Var;
        this.n = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sae saeVar = new sae();
        saeVar.bot = this.a.u1(this.b[0]);
        saeVar.query = "";
        saeVar.offset = "";
        b2c b2cVar = new b2c((byte) 0);
        saeVar.geo_point = b2cVar;
        final double d = this.c;
        b2cVar.lat = d;
        final double d2 = this.d;
        b2cVar._long = d2;
        saeVar.peer = new p4c();
        final int[] iArr = this.e;
        final j52 j52Var = this.h;
        final String str = this.n;
        iArr[0] = this.f.sendRequest(saeVar, new RequestDelegate() { // from class: x5g
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, jxb jxbVar) {
                final int[] iArr2 = iArr;
                final j52 j52Var2 = j52Var;
                final double d3 = d;
                final double d4 = d2;
                final String str2 = str;
                pm.h3(new Runnable() { // from class: w5g
                    @Override // java.lang.Runnable
                    public final void run() {
                        iArr2[0] = 0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof kld;
                        j52 j52Var3 = j52Var2;
                        if (z) {
                            kld kldVar = (kld) tLObject2;
                            if (!kldVar.results.isEmpty()) {
                                pmb pmbVar = kldVar.results.get(0);
                                String str3 = pmbVar.title;
                                try {
                                    float parseFloat = Float.parseFloat(pmbVar.description);
                                    a6g a6gVar = new a6g();
                                    a6gVar.a = d3;
                                    a6gVar.b = d4;
                                    a6gVar.c = str3;
                                    a6gVar.d = parseFloat;
                                    xei.a = str2;
                                    xei.b = a6gVar;
                                    j52Var3.a(a6gVar);
                                    return;
                                } catch (Exception unused) {
                                    j52Var3.a(null);
                                    return;
                                }
                            }
                        }
                        j52Var3.a(null);
                    }
                });
            }
        });
    }
}
