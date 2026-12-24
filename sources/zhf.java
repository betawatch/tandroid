// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zhf extends t43 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zhf(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // t43
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                jff jffVar = (jff) obj;
                eo7 c = eo7.c();
                return new vgf(c.b(), (pua) c.a(pua.class), new bgf(eo7.c().b(), jffVar), jffVar.a);
            case 1:
                eo7 c2 = eo7.c();
                return new hkf(c2.b(), (pua) c2.a(pua.class), new yjf(eo7.c().b(), (mjf) obj));
            case 2:
                eo7 c3 = eo7.c();
                return new cnf(c3.b(), (pua) c3.a(pua.class), new qmf(eo7.c().b(), (jmf) obj));
            case 3:
                eo7 c4 = eo7.c();
                Context b = eo7.c().b();
                ArrayList arrayList = new ArrayList();
                ((mvf) obj).getClass();
                wrd wrdVar = new wrd();
                z61 z61Var = z61.e;
                iic.b(b);
                iic.a().c(z61Var);
                z61.d.contains(new m64("json"));
                arrayList.add(wrdVar);
                return new jwf(c4.b(), (pua) c4.a(pua.class));
            default:
                eo7 c5 = eo7.c();
                return new uxf(c5.b(), (pua) c5.a(pua.class), new pxf(eo7.c().b(), (ixf) obj));
        }
    }
}
