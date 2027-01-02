// default package

import j$.util.function.Function$-CC;
import java.util.List;
import java.util.function.Function;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class zf1 implements Function {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final /* synthetic */ Function andThen(Function function) {
        byte b = this.a;
        return Function$-CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pg1 pg1Var = (pg1) obj2;
                Long l = (Long) obj;
                if (l.longValue() >= 0) {
                    return hif.l(pg1Var.getMessagesController().b2(l));
                }
                jlb O0 = pg1Var.getMessagesController().O0(Long.valueOf(-l.longValue()));
                if (O0 != null) {
                    return O0.title;
                }
                return null;
            default:
                pa0 pa0Var = (pa0) obj2;
                oy2 oy2Var = (oy2) obj;
                oa0 a = pa0Var.a();
                ra0 ra0Var = pa0Var.c;
                qa0 a2 = ra0Var.a();
                sa0 sa0Var = ra0Var.a;
                List list = sa0Var.a;
                ua0 ua0Var = sa0Var.b;
                jy2 jy2Var = sa0Var.c;
                va0 va0Var = sa0Var.e;
                List list2 = sa0Var.f;
                if (list2 != null) {
                    a2.a = new sa0(list, ua0Var, jy2Var, oy2Var, va0Var, list2);
                    a.d = a2.a();
                    return a.a();
                }
                StringBuilder sb = new StringBuilder();
                if (list2 == null) {
                    sb.append(" binaries");
                }
                fce.b(sr2.o("Missing required properties:", sb));
                return null;
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        byte b = this.a;
        return Function$-CC.$default$compose(this, function);
    }
}
