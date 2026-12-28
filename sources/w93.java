// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w93 extends dob implements kx4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w93(Object obj, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                w93 w93Var = new w93((n8b) obj2, uy2Var, (byte) 0);
                w93Var.b = obj;
                return w93Var;
            case 1:
                w93 w93Var2 = new w93((cs2) obj2, uy2Var, (byte) 1);
                w93Var2.b = obj;
                return w93Var2;
            case 2:
                w93 w93Var3 = new w93((ww4) obj2, uy2Var, (byte) 2);
                w93Var3.b = obj;
                return w93Var3;
            default:
                w93 w93Var4 = new w93((Set) obj2, uy2Var, (byte) 3);
                w93Var4.b = obj;
                return w93Var4;
        }
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        switch (b) {
            case 0:
                return ((w93) create((n8b) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 1:
                ((w93) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4fVar);
                return j4fVar;
            case 2:
                ((w93) create((iq7) obj, (uy2) obj2)).invokeSuspend(j4fVar);
                return j4fVar;
            default:
                return ((w93) create((iq7) obj, (uy2) obj2)).invokeSuspend(j4fVar);
        }
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        j4f j4fVar = j4f.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                gwh.b(obj);
                n8b n8bVar = (n8b) this.b;
                if ((n8bVar instanceof k83) && n8bVar.a <= ((n8b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                gwh.b(obj);
                hz2 c = ((pz2) this.b).c();
                cs2 cs2Var = (cs2) obj2;
                try {
                    hme hmeVar = new hme();
                    hmeVar.f = tph.c(tph.b(c), true, hmeVar);
                    try {
                        do {
                            unsafe = ny.a;
                            j = hme.h;
                            intVolatile = unsafe.getIntVolatile(hmeVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    hme.n(intVolatile);
                                    throw null;
                                }
                            }
                            cs2Var.invoke();
                            return j4fVar;
                        } while (!unsafe.compareAndSwapInt(hmeVar, j, intVolatile, 0));
                        cs2Var.invoke();
                        return j4fVar;
                    } finally {
                        hmeVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                gwh.b(obj);
                ((ww4) obj2).invoke((iq7) this.b);
                return j4fVar;
            default:
                gwh.b(obj);
                Set keySet = ((iq7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(on2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ms8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != era.a) {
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
