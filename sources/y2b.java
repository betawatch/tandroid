// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class y2b implements jn4, st4, kn4 {
    public static final /* synthetic */ long e = ex.a.objectFieldOffset(y2b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public z2b[] a;
    public int b;
    public int c;
    public int d;

    public y2b(Object obj) {
        this._state$volatile = obj;
    }

    @Override // st4
    public final jn4 D(int i, y01 y01Var) {
        return ((((i < 0 || i >= 2) && i != -2) || y01Var != y01.b) && !((i == 0 || i == -3) && y01Var == y01.a)) ? new li1(this, d34.a, i, y01Var, (byte) 1) : this;
    }

    public final void a(z2b z2bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            z2bVar.getClass();
            z2bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = pid.a;
        }
        d(null, obj);
    }

    @Override // kn4
    public final Object c(Object obj, ix2 ix2Var) {
        b(obj);
        return xbc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        z2b[] z2bVarArr;
        px5 px5Var;
        synchronized (this) {
            Unsafe unsafe = ex.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !us5.a(objectVolatile, obj)) {
                return false;
            }
            if (us5.a(objectVolatile, obj2)) {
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
            z2b[] z2bVarArr2 = this.a;
            while (true) {
                if (z2bVarArr2 != null) {
                    for (z2b z2bVar : z2bVarArr2) {
                        if (z2bVar != null) {
                            AtomicReference atomicReference = z2bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (px5Var = tkd.b)) {
                                    px5 px5Var2 = tkd.a;
                                    if (obj3 != px5Var2) {
                                        while (!atomicReference.compareAndSet(obj3, px5Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((xa1) obj3).resumeWith(xbc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, px5Var)) {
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
                    z2bVarArr = this.a;
                }
                z2bVarArr2 = z2bVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [z2b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [z2b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [z2b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [z2b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [z2b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [y2b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // jn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(kn4 kn4Var, ix2 ix2Var) {
        x2b x2bVar;
        ?? r2;
        z2b z2bVar;
        AtomicReference atomicReference;
        y2b y2bVar;
        kn4 kn4Var2;
        fw5 fw5Var;
        Object obj;
        Object andSet;
        try {
            if (ix2Var instanceof x2b) {
                x2bVar = (x2b) ix2Var;
                int i = x2bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    x2bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = x2bVar.f;
                    ey2 ey2Var = ey2.a;
                    r2 = x2bVar.n;
                    if (r2 != 0) {
                        k0f.b(obj2);
                        synchronized (this) {
                            z2b[] z2bVarArr = this.a;
                            if (z2bVarArr == null) {
                                z2bVarArr = new z2b[2];
                                this.a = z2bVarArr;
                            } else if (this.b >= z2bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(z2bVarArr, z2bVarArr.length << 1);
                                this.a = (z2b[]) copyOf;
                                z2bVarArr = (z2b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                z2bVar = z2bVarArr[i2];
                                if (z2bVar == null) {
                                    z2bVar = new z2b();
                                    z2bVarArr[i2] = z2bVar;
                                }
                                i2++;
                                if (i2 >= z2bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = z2bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(tkd.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = z2bVar;
                    } else if (r2 == 1) {
                        r2 = x2bVar.c;
                        kn4Var = x2bVar.b;
                        this = x2bVar.a;
                        try {
                            k0f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = x2bVar.e;
                        fw5Var = x2bVar.d;
                        z2b z2bVar2 = x2bVar.c;
                        kn4Var2 = x2bVar.b;
                        y2bVar = x2bVar.a;
                        k0f.b(obj2);
                        r2 = z2bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        px5 px5Var = tkd.a;
                        andSet = atomicReference2.getAndSet(px5Var);
                        andSet.getClass();
                        if (andSet != tkd.b) {
                        }
                        if (y2bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = x2bVar.e;
                        fw5Var = x2bVar.d;
                        r2 = x2bVar.c;
                        kn4Var2 = x2bVar.b;
                        y2bVar = x2bVar.a;
                        k0f.b(obj2);
                        if (y2bVar != null) {
                            Object objectVolatile = ex.a.getObjectVolatile(y2bVar, e);
                            if (fw5Var != null && !fw5Var.isActive()) {
                                throw fw5Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == pid.a ? null : objectVolatile;
                            x2bVar.a = y2bVar;
                            x2bVar.b = kn4Var2;
                            x2bVar.c = r2;
                            x2bVar.d = fw5Var;
                            x2bVar.e = objectVolatile;
                            x2bVar.n = 2;
                            if (kn4Var2.c(obj3, x2bVar) != ey2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                px5 px5Var2 = tkd.a;
                                andSet = atomicReference22.getAndSet(px5Var2);
                                andSet.getClass();
                                if (andSet != tkd.b) {
                                    x2bVar.a = y2bVar;
                                    x2bVar.b = kn4Var2;
                                    x2bVar.c = r2;
                                    x2bVar.d = fw5Var;
                                    x2bVar.e = obj;
                                    x2bVar.n = 3;
                                    xbc xbcVar = xbc.a;
                                    xa1 xa1Var = new xa1(1, use.a(x2bVar));
                                    xa1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(px5Var2, xa1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != px5Var2) {
                                            xa1Var.resumeWith(xbcVar);
                                            break;
                                        }
                                    }
                                    Object q = xa1Var.q();
                                    if (q == ey2.a) {
                                    }
                                }
                                if (y2bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return ey2Var;
                        }
                    }
                    y2bVar = this;
                    kn4Var2 = kn4Var;
                    fw5Var = (fw5) x2bVar.getContext().get(og5.c);
                    obj = null;
                    if (y2bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            y2bVar = this;
            kn4Var2 = kn4Var;
            fw5Var = (fw5) x2bVar.getContext().get(og5.c);
            obj = null;
            if (y2bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        x2bVar = new x2b(this, ix2Var);
        Object obj22 = x2bVar.f;
        ey2 ey2Var2 = ey2.a;
        r2 = x2bVar.n;
    }
}
