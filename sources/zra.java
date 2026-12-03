// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zra implements hv5 {
    public final yn7 a = new yn7();
    public final rfd b = new rfd((byte) 7);
    public final u59 c = new u59(new yra(2, null), 6);

    public zra(String str) {
    }

    @Override // hv5
    public final Object a(ma3 ma3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override // hv5
    public final Object b(wy2 wy2Var) {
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
    /* JADX WARN: Type inference failed for: r6v0, types: [zra] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [yn7] */
    @Override // hv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(lu4 lu4Var, wy2 wy2Var) {
        wra wraVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (wy2Var instanceof wra) {
                wraVar = (wra) wy2Var;
                int i2 = wraVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    wraVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = wraVar.c;
                    i = wraVar.e;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        j4f.b(obj3);
                        wraVar.a = lu4Var;
                        yn7 yn7Var = this.a;
                        wraVar.b = yn7Var;
                        wraVar.e = 1;
                        Object d = yn7Var.d(wraVar);
                        obj = yn7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                jnb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (wn7) wraVar.a;
                            j4f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = wraVar.b;
                        lu4Var = (lu4) wraVar.a;
                        j4f.b(obj3);
                        obj = obj5;
                    }
                    wraVar.a = obj;
                    wraVar.b = null;
                    wraVar.e = 2;
                    obj3 = lu4Var.invoke(wraVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            wraVar.a = obj;
            wraVar.b = null;
            wraVar.e = 2;
            obj3 = lu4Var.invoke(wraVar);
            obj2 = obj;
        } finally {
            ((yn7) this).f(null);
        }
        wraVar = new wra(this, wy2Var);
        Object obj32 = wraVar.c;
        i = wraVar.e;
        sz2 sz2Var2 = sz2.a;
    }

    @Override // hv5
    public final ep4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // hv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(zu4 zu4Var, wy2 wy2Var) {
        xra xraVar;
        int i;
        yn7 yn7Var;
        boolean z;
        Throwable th;
        if (wy2Var instanceof xra) {
            xraVar = (xra) wy2Var;
            int i2 = xraVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xraVar.e = i2 - TLObject.FLAG_31;
                Object obj = xraVar.c;
                i = xraVar.e;
                if (i != 0) {
                    j4f.b(obj);
                    yn7 yn7Var2 = this.a;
                    boolean e = yn7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        xraVar.a = yn7Var2;
                        xraVar.b = e;
                        xraVar.e = 1;
                        Object invoke = zu4Var.invoke(valueOf, xraVar);
                        Object obj2 = sz2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        yn7Var = yn7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        yn7Var = yn7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            yn7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = xraVar.b;
                    yn7Var = xraVar.a;
                    try {
                        j4f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    yn7Var.f(null);
                }
                return obj;
            }
        }
        xraVar = new xra(this, wy2Var);
        Object obj3 = xraVar.c;
        i = xraVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
