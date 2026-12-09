// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wua implements ax5 {
    public final xp7 a = new xp7();
    public final fid b = new fid((byte) 6);
    public final n19 c = new n19(new vua(2, null), 8);

    public wua(String str) {
    }

    @Override // ax5
    public final Object a(wa3 wa3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // ax5
    public final Object b(gz2 gz2Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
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
    /* JADX WARN: Type inference failed for: r6v0, types: [wua] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [xp7] */
    @Override // ax5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fv4 fv4Var, gz2 gz2Var) {
        tua tuaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (gz2Var instanceof tua) {
                tuaVar = (tua) gz2Var;
                int i2 = tuaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    tuaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = tuaVar.c;
                    i = tuaVar.e;
                    c03 c03Var = c03.a;
                    if (i != 0) {
                        f7f.b(obj3);
                        tuaVar.a = fv4Var;
                        xp7 xp7Var = this.a;
                        tuaVar.b = xp7Var;
                        tuaVar.e = 1;
                        Object d = xp7Var.d(tuaVar);
                        obj = xp7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                bqb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (vp7) tuaVar.a;
                            f7f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = tuaVar.b;
                        fv4Var = (fv4) tuaVar.a;
                        f7f.b(obj3);
                        obj = obj5;
                    }
                    tuaVar.a = obj;
                    tuaVar.b = null;
                    tuaVar.e = 2;
                    obj3 = fv4Var.invoke(tuaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            tuaVar.a = obj;
            tuaVar.b = null;
            tuaVar.e = 2;
            obj3 = fv4Var.invoke(tuaVar);
            obj2 = obj;
        } finally {
            ((xp7) this).f(null);
        }
        tuaVar = new tua(this, gz2Var);
        Object obj32 = tuaVar.c;
        i = tuaVar.e;
        c03 c03Var2 = c03.a;
    }

    @Override // ax5
    public final wp4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // ax5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(tv4 tv4Var, gz2 gz2Var) {
        uua uuaVar;
        int i;
        xp7 xp7Var;
        boolean z;
        Throwable th;
        if (gz2Var instanceof uua) {
            uuaVar = (uua) gz2Var;
            int i2 = uuaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                uuaVar.e = i2 - TLObject.FLAG_31;
                Object obj = uuaVar.c;
                i = uuaVar.e;
                if (i != 0) {
                    f7f.b(obj);
                    xp7 xp7Var2 = this.a;
                    boolean e = xp7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        uuaVar.a = xp7Var2;
                        uuaVar.b = e;
                        uuaVar.e = 1;
                        Object invoke = tv4Var.invoke(valueOf, uuaVar);
                        Object obj2 = c03.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        xp7Var = xp7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        xp7Var = xp7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            xp7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = uuaVar.b;
                    xp7Var = uuaVar.a;
                    try {
                        f7f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    xp7Var.f(null);
                }
                return obj;
            }
        }
        uuaVar = new uua(this, gz2Var);
        Object obj3 = uuaVar.c;
        i = uuaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
