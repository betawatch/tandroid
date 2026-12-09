// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class v8b implements wp4, gw4, xp4 {
    public static final /* synthetic */ long e = cy.a.objectFieldOffset(v8b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public w8b[] a;
    public int b;
    public int c;
    public int d;

    public v8b(Object obj) {
        this._state$volatile = obj;
    }

    @Override // gw4
    public final wp4 C(int i, g21 g21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || g21Var != g21.b) && !((i == 0 || i == -3) && g21Var == g21.a)) ? new uj1(this, g54.a, i, g21Var, (byte) 1) : this;
    }

    public final void a(w8b w8bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            w8bVar.getClass();
            w8bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = qpd.a;
        }
        d(null, obj);
    }

    @Override // xp4
    public final Object c(Object obj, gz2 gz2Var) {
        b(obj);
        return whc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        w8b[] w8bVarArr;
        sv2 sv2Var;
        synchronized (this) {
            Unsafe unsafe = cy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !hx5.a(objectVolatile, obj)) {
                return false;
            }
            if (hx5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) != 0) {
                this.d = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.d = i3;
            w8b[] w8bVarArr2 = this.a;
            while (true) {
                if (w8bVarArr2 != null) {
                    for (w8b w8bVar : w8bVarArr2) {
                        if (w8bVar != null) {
                            AtomicReference atomicReference = w8bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (sv2Var = ird.b)) {
                                    sv2 sv2Var2 = ird.a;
                                    if (obj3 != sv2Var2) {
                                        while (!atomicReference.compareAndSet(obj3, sv2Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((gc1) obj3).resumeWith(whc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, sv2Var)) {
                                        if (atomicReference.get() != obj3) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.d;
                    if (i == i3) {
                        this.d = i3 + 1;
                        return true;
                    }
                    w8bVarArr = this.a;
                }
                w8bVarArr2 = w8bVarArr;
                i3 = i;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cd, code lost:
    
        if (r13.equals(r15) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x012c, code lost:
    
        if (r9 == r1) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        if (r15 != r1) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b2 A[Catch: all -> 0x0135, TRY_ENTER, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0034, B:15:0x00b2, B:17:0x00bc, B:19:0x00c2, B:20:0x00c6, B:23:0x00c9, B:25:0x00e9, B:27:0x00f8, B:28:0x0114, B:30:0x011a, B:33:0x0120, B:34:0x0123, B:42:0x00cf, B:45:0x00d6, B:49:0x012f, B:50:0x0134, B:54:0x0049), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f8 A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0034, B:15:0x00b2, B:17:0x00bc, B:19:0x00c2, B:20:0x00c6, B:23:0x00c9, B:25:0x00e9, B:27:0x00f8, B:28:0x0114, B:30:0x011a, B:33:0x0120, B:34:0x0123, B:42:0x00cf, B:45:0x00d6, B:49:0x012f, B:50:0x0134, B:54:0x0049), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012f A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0034, B:15:0x00b2, B:17:0x00bc, B:19:0x00c2, B:20:0x00c6, B:23:0x00c9, B:25:0x00e9, B:27:0x00f8, B:28:0x0114, B:30:0x011a, B:33:0x0120, B:34:0x0123, B:42:0x00cf, B:45:0x00d6, B:49:0x012f, B:50:0x0134, B:54:0x0049), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [w8b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [w8b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [w8b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [w8b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [w8b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [v8b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // wp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(xp4 xp4Var, gz2 gz2Var) {
        u8b u8bVar;
        ?? r2;
        w8b w8bVar;
        AtomicReference atomicReference;
        v8b v8bVar;
        xp4 xp4Var2;
        v06 v06Var;
        Object obj;
        Object andSet;
        try {
            if (gz2Var instanceof u8b) {
                u8bVar = (u8b) gz2Var;
                int i = u8bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    u8bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = u8bVar.f;
                    c03 c03Var = c03.a;
                    r2 = u8bVar.n;
                    if (r2 != 0) {
                        f7f.b(obj2);
                        synchronized (this) {
                            w8b[] w8bVarArr = this.a;
                            if (w8bVarArr == null) {
                                w8bVarArr = new w8b[2];
                                this.a = w8bVarArr;
                            } else if (this.b >= w8bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(w8bVarArr, w8bVarArr.length << 1);
                                this.a = (w8b[]) copyOf;
                                w8bVarArr = (w8b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                w8bVar = w8bVarArr[i2];
                                if (w8bVar == null) {
                                    w8bVar = new w8b();
                                    w8bVarArr[i2] = w8bVar;
                                }
                                i2++;
                                if (i2 >= w8bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = w8bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(ird.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = w8bVar;
                    } else if (r2 == 1) {
                        r2 = u8bVar.c;
                        xp4Var = u8bVar.b;
                        this = u8bVar.a;
                        try {
                            f7f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = u8bVar.e;
                        v06Var = u8bVar.d;
                        w8b w8bVar2 = u8bVar.c;
                        xp4Var2 = u8bVar.b;
                        v8bVar = u8bVar.a;
                        f7f.b(obj2);
                        r2 = w8bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        sv2 sv2Var = ird.a;
                        andSet = atomicReference2.getAndSet(sv2Var);
                        andSet.getClass();
                        if (andSet != ird.b) {
                        }
                        if (v8bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = u8bVar.e;
                        v06Var = u8bVar.d;
                        r2 = u8bVar.c;
                        xp4Var2 = u8bVar.b;
                        v8bVar = u8bVar.a;
                        f7f.b(obj2);
                        if (v8bVar != null) {
                            Object objectVolatile = cy.a.getObjectVolatile(v8bVar, e);
                            if (v06Var != null && !v06Var.isActive()) {
                                throw v06Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == qpd.a ? null : objectVolatile;
                            u8bVar.a = v8bVar;
                            u8bVar.b = xp4Var2;
                            u8bVar.c = r2;
                            u8bVar.d = v06Var;
                            u8bVar.e = objectVolatile;
                            u8bVar.n = 2;
                            if (xp4Var2.c(obj3, u8bVar) != c03Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                sv2 sv2Var2 = ird.a;
                                andSet = atomicReference22.getAndSet(sv2Var2);
                                andSet.getClass();
                                if (andSet != ird.b) {
                                    u8bVar.a = v8bVar;
                                    u8bVar.b = xp4Var2;
                                    u8bVar.c = r2;
                                    u8bVar.d = v06Var;
                                    u8bVar.e = obj;
                                    u8bVar.n = 3;
                                    whc whcVar = whc.a;
                                    gc1 gc1Var = new gc1(1, ize.a(u8bVar));
                                    gc1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(sv2Var2, gc1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != sv2Var2) {
                                            gc1Var.resumeWith(whcVar);
                                            break;
                                        }
                                    }
                                    Object q = gc1Var.q();
                                    if (q == c03.a) {
                                    }
                                }
                                if (v8bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return c03Var;
                        }
                    }
                    v8bVar = this;
                    xp4Var2 = xp4Var;
                    v06Var = (v06) u8bVar.getContext().get(dl5.c);
                    obj = null;
                    if (v8bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            v8bVar = this;
            xp4Var2 = xp4Var;
            v06Var = (v06) u8bVar.getContext().get(dl5.c);
            obj = null;
            if (v8bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        u8bVar = new u8b(this, gz2Var);
        Object obj22 = u8bVar.f;
        c03 c03Var2 = c03.a;
        r2 = u8bVar.n;
    }
}
