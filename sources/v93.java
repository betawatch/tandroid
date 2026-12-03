// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class v93 extends tlb implements zu4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v93(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                v93 v93Var = new v93((z5b) obj2, wy2Var, (byte) 0);
                v93Var.b = obj;
                return v93Var;
            case 1:
                v93 v93Var2 = new v93((wr2) obj2, wy2Var, (byte) 1);
                v93Var2.b = obj;
                return v93Var2;
            case 2:
                v93 v93Var3 = new v93((lu4) obj2, wy2Var, (byte) 2);
                v93Var3.b = obj;
                return v93Var3;
            default:
                v93 v93Var4 = new v93((Set) obj2, wy2Var, (byte) 3);
                v93Var4.b = obj;
                return v93Var4;
        }
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        switch (b) {
            case 0:
                return ((v93) create((z5b) obj, (wy2) obj2)).invokeSuspend(ffcVar);
            case 1:
                ((v93) create((rz2) obj, (wy2) obj2)).invokeSuspend(ffcVar);
                return ffcVar;
            case 2:
                ((v93) create((sn7) obj, (wy2) obj2)).invokeSuspend(ffcVar);
                return ffcVar;
            default:
                return ((v93) create((sn7) obj, (wy2) obj2)).invokeSuspend(ffcVar);
        }
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        ffc ffcVar = ffc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                j4f.b(obj);
                z5b z5bVar = (z5b) this.b;
                if ((z5bVar instanceof j83) && z5bVar.a <= ((z5b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                j4f.b(obj);
                jz2 c = ((rz2) this.b).c();
                wr2 wr2Var = (wr2) obj2;
                try {
                    cxb cxbVar = new cxb();
                    cxbVar.f = cxe.c(cxe.b(c), true, cxbVar);
                    try {
                        do {
                            unsafe = qx.a;
                            j = cxb.h;
                            intVolatile = unsafe.getIntVolatile(cxbVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    cxb.n(intVolatile);
                                    throw null;
                                }
                            }
                            wr2Var.invoke();
                            return ffcVar;
                        } while (!unsafe.compareAndSwapInt(cxbVar, j, intVolatile, 0));
                        wr2Var.invoke();
                        return ffcVar;
                    } finally {
                        cxbVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                j4f.b(obj);
                ((lu4) obj2).invoke((sn7) this.b);
                return ffcVar;
            default:
                j4f.b(obj);
                Set keySet = ((sn7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(ln2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ep8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != epa.a) {
                    if (!set.isEmpty()) {
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            if (!arrayList.contains((String) it2.next())) {
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
                z = true;
                return Boolean.valueOf(z);
        }
    }
}
