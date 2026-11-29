// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class x6f extends k33 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x6f(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // k33
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                h4f h4fVar = (h4f) obj;
                ni7 c = ni7.c();
                return new s5f(c.b(), (fma) c.a(fma.class), new z4f(ni7.c().b(), h4fVar), h4fVar.a);
            case 1:
                ni7 c2 = ni7.c();
                return new f9f(c2.b(), (fma) c2.a(fma.class), new w8f(ni7.c().b(), (k8f) obj));
            case 2:
                ni7 c3 = ni7.c();
                return new zbf(c3.b(), (fma) c3.a(fma.class), new nbf(ni7.c().b(), (hbf) obj));
            case 3:
                ni7 c4 = ni7.c();
                Context b = ni7.c().b();
                ArrayList arrayList = new ArrayList();
                ((jkf) obj).getClass();
                tgd tgdVar = new tgd();
                q61 q61Var = q61.e;
                i8c.b(b);
                i8c.a().c(q61Var);
                q61.d.contains(new s44("json"));
                arrayList.add(tgdVar);
                return new glf(c4.b(), (fma) c4.a(fma.class));
            default:
                ni7 c5 = ni7.c();
                return new rmf(c5.b(), (fma) c5.a(fma.class), new mmf(ni7.c().b(), (fmf) obj));
        }
    }
}
