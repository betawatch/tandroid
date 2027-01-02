// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zbi extends i13 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zbi(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // i13
    public final Object b(Object obj) {
        switch (this.b) {
            case 0:
                k9i k9iVar = (k9i) obj;
                ih7 c = ih7.c();
                return new vai(c.b(), (dha) c.a(dha.class), new cai(ih7.c().b(), k9iVar), k9iVar.a);
            case 1:
                ih7 c2 = ih7.c();
                return new hei(c2.b(), (dha) c2.a(dha.class), new ydi(ih7.c().b(), (mdi) obj));
            case 2:
                ih7 c3 = ih7.c();
                return new bhi(c3.b(), (dha) c3.a(dha.class), new pgi(ih7.c().b(), (igi) obj));
            case 3:
                ih7 c4 = ih7.c();
                Context b = ih7.c().b();
                ArrayList arrayList = new ArrayList();
                ((ipi) obj).getClass();
                rhf rhfVar = new rhf();
                s61 s61Var = s61.e;
                pcf.b(b);
                pcf.a().c(s61Var);
                s61.d.contains(new g34("json"));
                arrayList.add(rhfVar);
                return new fqi(c4.b(), (dha) c4.a(dha.class));
            default:
                ih7 c5 = ih7.c();
                return new qri(c5.b(), (dha) c5.a(dha.class), new lri(ih7.c().b(), (eri) obj));
        }
    }
}
