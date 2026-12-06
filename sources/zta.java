// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zta implements wv5 {
    public final qo7 a = new qo7();
    public final mhd b = new mhd((byte) 7);
    public final he9 c = new he9(new yta(2, null), 5);

    public zta(String str) {
    }

    @Override // wv5
    public final Object a(ra3 ra3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override // wv5
    public final Object b(bz2 bz2Var) {
        return new Integer(((AtomicInteger) this.b.a).get());
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r8 != r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (r8 != r5) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r6v0, types: [zta] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [qo7] */
    @Override // wv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(av4 av4Var, bz2 bz2Var) {
        wta wtaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (bz2Var instanceof wta) {
                wtaVar = (wta) bz2Var;
                int i2 = wtaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    wtaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = wtaVar.c;
                    i = wtaVar.e;
                    xz2 xz2Var = xz2.a;
                    if (i != 0) {
                        i6f.b(obj3);
                        wtaVar.a = av4Var;
                        qo7 qo7Var = this.a;
                        wtaVar.b = qo7Var;
                        wtaVar.e = 1;
                        Object d = qo7Var.d(wtaVar);
                        obj = qo7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                fpb.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (oo7) wtaVar.a;
                            i6f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = wtaVar.b;
                        av4Var = (av4) wtaVar.a;
                        i6f.b(obj3);
                        obj = obj5;
                    }
                    wtaVar.a = obj;
                    wtaVar.b = null;
                    wtaVar.e = 2;
                    obj3 = av4Var.invoke(wtaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            wtaVar.a = obj;
            wtaVar.b = null;
            wtaVar.e = 2;
            obj3 = av4Var.invoke(wtaVar);
            obj2 = obj;
        } finally {
            ((qo7) this).f(null);
        }
        wtaVar = new wta(this, bz2Var);
        Object obj32 = wtaVar.c;
        i = wtaVar.e;
        xz2 xz2Var2 = xz2.a;
    }

    @Override // wv5
    public final qp4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // wv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ov4 ov4Var, bz2 bz2Var) {
        xta xtaVar;
        int i;
        qo7 qo7Var;
        boolean z;
        Throwable th;
        if (bz2Var instanceof xta) {
            xtaVar = (xta) bz2Var;
            int i2 = xtaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xtaVar.e = i2 - TLObject.FLAG_31;
                Object obj = xtaVar.c;
                i = xtaVar.e;
                if (i != 0) {
                    i6f.b(obj);
                    qo7 qo7Var2 = this.a;
                    boolean e = qo7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        xtaVar.a = qo7Var2;
                        xtaVar.b = e;
                        xtaVar.e = 1;
                        Object invoke = ov4Var.invoke(valueOf, xtaVar);
                        Object obj2 = xz2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        qo7Var = qo7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        qo7Var = qo7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            qo7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = xtaVar.b;
                    qo7Var = xtaVar.a;
                    try {
                        i6f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    qo7Var.f(null);
                }
                return obj;
            }
        }
        xtaVar = new xta(this, bz2Var);
        Object obj3 = xtaVar.c;
        i = xtaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
