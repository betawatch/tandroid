// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class z7b implements qp4, bw4, rp4 {
    public static final /* synthetic */ long e = wx.a.objectFieldOffset(z7b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public a8b[] a;
    public int b;
    public int c;
    public int d;

    public z7b(Object obj) {
        this._state$volatile = obj;
    }

    @Override // bw4
    public final qp4 D(int i, b21 b21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || b21Var != b21.b) && !((i == 0 || i == -3) && b21Var == b21.a)) ? new qj1(this, c54.a, i, b21Var, (byte) 1) : this;
    }

    public final void a(a8b a8bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            a8bVar.getClass();
            a8bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = xod.a;
        }
        d(null, obj);
    }

    @Override // rp4
    public final Object c(Object obj, bz2 bz2Var) {
        b(obj);
        return chc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        a8b[] a8bVarArr;
        xu5 xu5Var;
        synchronized (this) {
            Unsafe unsafe = wx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !dw5.a(objectVolatile, obj)) {
                return false;
            }
            if (dw5.a(objectVolatile, obj2)) {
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
            a8b[] a8bVarArr2 = this.a;
            while (true) {
                if (a8bVarArr2 != null) {
                    for (a8b a8bVar : a8bVarArr2) {
                        if (a8bVar != null) {
                            AtomicReference atomicReference = a8bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (xu5Var = pqd.b)) {
                                    xu5 xu5Var2 = pqd.a;
                                    if (obj3 != xu5Var2) {
                                        while (!atomicReference.compareAndSet(obj3, xu5Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((bc1) obj3).resumeWith(chc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, xu5Var)) {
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
                    a8bVarArr = this.a;
                }
                a8bVarArr2 = a8bVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [a8b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [a8b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [a8b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [a8b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [a8b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [z7b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // qp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(rp4 rp4Var, bz2 bz2Var) {
        y7b y7bVar;
        ?? r2;
        a8b a8bVar;
        AtomicReference atomicReference;
        z7b z7bVar;
        rp4 rp4Var2;
        rz5 rz5Var;
        Object obj;
        Object andSet;
        try {
            if (bz2Var instanceof y7b) {
                y7bVar = (y7b) bz2Var;
                int i = y7bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    y7bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = y7bVar.f;
                    xz2 xz2Var = xz2.a;
                    r2 = y7bVar.n;
                    if (r2 != 0) {
                        i6f.b(obj2);
                        synchronized (this) {
                            a8b[] a8bVarArr = this.a;
                            if (a8bVarArr == null) {
                                a8bVarArr = new a8b[2];
                                this.a = a8bVarArr;
                            } else if (this.b >= a8bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(a8bVarArr, a8bVarArr.length << 1);
                                this.a = (a8b[]) copyOf;
                                a8bVarArr = (a8b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                a8bVar = a8bVarArr[i2];
                                if (a8bVar == null) {
                                    a8bVar = new a8b();
                                    a8bVarArr[i2] = a8bVar;
                                }
                                i2++;
                                if (i2 >= a8bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = a8bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(pqd.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = a8bVar;
                    } else if (r2 == 1) {
                        r2 = y7bVar.c;
                        rp4Var = y7bVar.b;
                        this = y7bVar.a;
                        try {
                            i6f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = y7bVar.e;
                        rz5Var = y7bVar.d;
                        a8b a8bVar2 = y7bVar.c;
                        rp4Var2 = y7bVar.b;
                        z7bVar = y7bVar.a;
                        i6f.b(obj2);
                        r2 = a8bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        xu5 xu5Var = pqd.a;
                        andSet = atomicReference2.getAndSet(xu5Var);
                        andSet.getClass();
                        if (andSet != pqd.b) {
                        }
                        if (z7bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = y7bVar.e;
                        rz5Var = y7bVar.d;
                        r2 = y7bVar.c;
                        rp4Var2 = y7bVar.b;
                        z7bVar = y7bVar.a;
                        i6f.b(obj2);
                        if (z7bVar != null) {
                            Object objectVolatile = wx.a.getObjectVolatile(z7bVar, e);
                            if (rz5Var != null && !rz5Var.isActive()) {
                                throw rz5Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == xod.a ? null : objectVolatile;
                            y7bVar.a = z7bVar;
                            y7bVar.b = rp4Var2;
                            y7bVar.c = r2;
                            y7bVar.d = rz5Var;
                            y7bVar.e = objectVolatile;
                            y7bVar.n = 2;
                            if (rp4Var2.c(obj3, y7bVar) != xz2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                xu5 xu5Var2 = pqd.a;
                                andSet = atomicReference22.getAndSet(xu5Var2);
                                andSet.getClass();
                                if (andSet != pqd.b) {
                                    y7bVar.a = z7bVar;
                                    y7bVar.b = rp4Var2;
                                    y7bVar.c = r2;
                                    y7bVar.d = rz5Var;
                                    y7bVar.e = obj;
                                    y7bVar.n = 3;
                                    chc chcVar = chc.a;
                                    bc1 bc1Var = new bc1(1, lye.a(y7bVar));
                                    bc1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(xu5Var2, bc1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != xu5Var2) {
                                            bc1Var.resumeWith(chcVar);
                                            break;
                                        }
                                    }
                                    Object q = bc1Var.q();
                                    if (q == xz2.a) {
                                    }
                                }
                                if (z7bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return xz2Var;
                        }
                    }
                    z7bVar = this;
                    rp4Var2 = rp4Var;
                    rz5Var = (rz5) y7bVar.getContext().get(zj5.c);
                    obj = null;
                    if (z7bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            z7bVar = this;
            rp4Var2 = rp4Var;
            rz5Var = (rz5) y7bVar.getContext().get(zj5.c);
            obj = null;
            if (z7bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        y7bVar = new y7b(this, bz2Var);
        Object obj22 = y7bVar.f;
        xz2 xz2Var2 = xz2.a;
        r2 = y7bVar.n;
    }
}
