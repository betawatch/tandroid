// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x93 extends lqb implements lx4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x93(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                x93 x93Var = new x93((gab) obj2, wy2Var, (byte) 0);
                x93Var.b = obj;
                return x93Var;
            case 1:
                x93 x93Var2 = new x93((ds2) obj2, wy2Var, (byte) 1);
                x93Var2.b = obj;
                return x93Var2;
            case 2:
                x93 x93Var3 = new x93((xw4) obj2, wy2Var, (byte) 2);
                x93Var3.b = obj;
                return x93Var3;
            default:
                x93 x93Var4 = new x93((Set) obj2, wy2Var, (byte) 3);
                x93Var4.b = obj;
                return x93Var4;
        }
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        switch (b) {
            case 0:
                return ((x93) create((gab) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 1:
                ((x93) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8fVar);
                return a8fVar;
            case 2:
                ((x93) create((nr7) obj, (wy2) obj2)).invokeSuspend(a8fVar);
                return a8fVar;
            default:
                return ((x93) create((nr7) obj, (wy2) obj2)).invokeSuspend(a8fVar);
        }
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        a8f a8fVar = a8f.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                wzh.b(obj);
                gab gabVar = (gab) this.b;
                if ((gabVar instanceof l83) && gabVar.a <= ((gab) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                wzh.b(obj);
                jz2 c = ((rz2) this.b).c();
                ds2 ds2Var = (ds2) obj2;
                try {
                    fpe fpeVar = new fpe();
                    fpeVar.f = mth.c(mth.b(c), true, fpeVar);
                    try {
                        do {
                            unsafe = ny.a;
                            j = fpe.h;
                            intVolatile = unsafe.getIntVolatile(fpeVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    fpe.n(intVolatile);
                                    throw null;
                                }
                            }
                            ds2Var.invoke();
                            return a8fVar;
                        } while (!unsafe.compareAndSwapInt(fpeVar, j, intVolatile, 0));
                        ds2Var.invoke();
                        return a8fVar;
                    } finally {
                        fpeVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                wzh.b(obj);
                ((xw4) obj2).invoke((nr7) this.b);
                return a8fVar;
            default:
                wzh.b(obj);
                Set keySet = ((nr7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(pn2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((eu8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != xsa.a) {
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
