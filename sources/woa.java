// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class woa implements ns5 {
    public final hl7 a = new hl7();
    public final wbd b = new wbd((byte) 7);
    public final t29 c = new t29(new voa(2, null), 6);

    public woa(String str) {
    }

    @Override // ns5
    public final Object a(w83 w83Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // ns5
    public final Object b(ix2 ix2Var) {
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
    /* JADX WARN: Type inference failed for: r6v0, types: [woa] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [hl7] */
    @Override // ns5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(rs4 rs4Var, ix2 ix2Var) {
        toa toaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (ix2Var instanceof toa) {
                toaVar = (toa) ix2Var;
                int i2 = toaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    toaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = toaVar.c;
                    i = toaVar.e;
                    ey2 ey2Var = ey2.a;
                    if (i != 0) {
                        k0f.b(obj3);
                        toaVar.a = rs4Var;
                        hl7 hl7Var = this.a;
                        toaVar.b = hl7Var;
                        toaVar.e = 1;
                        Object d = hl7Var.d(toaVar);
                        obj = hl7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                wtb.i("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (fl7) toaVar.a;
                            k0f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = toaVar.b;
                        rs4Var = (rs4) toaVar.a;
                        k0f.b(obj3);
                        obj = obj5;
                    }
                    toaVar.a = obj;
                    toaVar.b = null;
                    toaVar.e = 2;
                    obj3 = rs4Var.invoke(toaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            toaVar.a = obj;
            toaVar.b = null;
            toaVar.e = 2;
            obj3 = rs4Var.invoke(toaVar);
            obj2 = obj;
        } finally {
            ((hl7) this).f(null);
        }
        toaVar = new toa(this, ix2Var);
        Object obj32 = toaVar.c;
        i = toaVar.e;
        ey2 ey2Var2 = ey2.a;
    }

    @Override // ns5
    public final jn4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // ns5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ft4 ft4Var, ix2 ix2Var) {
        uoa uoaVar;
        int i;
        hl7 hl7Var;
        boolean z;
        Throwable th;
        if (ix2Var instanceof uoa) {
            uoaVar = (uoa) ix2Var;
            int i2 = uoaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                uoaVar.e = i2 - TLObject.FLAG_31;
                Object obj = uoaVar.c;
                i = uoaVar.e;
                if (i != 0) {
                    k0f.b(obj);
                    hl7 hl7Var2 = this.a;
                    boolean e = hl7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        uoaVar.a = hl7Var2;
                        uoaVar.b = e;
                        uoaVar.e = 1;
                        Object invoke = ft4Var.invoke(valueOf, uoaVar);
                        Object obj2 = ey2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        hl7Var = hl7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        hl7Var = hl7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            hl7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = uoaVar.b;
                    hl7Var = uoaVar.a;
                    try {
                        k0f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    hl7Var.f(null);
                }
                return obj;
            }
        }
        uoaVar = new uoa(this, ix2Var);
        Object obj3 = uoaVar.c;
        i = uoaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
