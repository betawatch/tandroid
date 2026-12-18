// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xb3 extends gyb implements l05 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb3(Object obj, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = obj;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                xb3 xb3Var = new xb3((aib) obj2, v03Var, (byte) 0);
                xb3Var.b = obj;
                return xb3Var;
            case 1:
                xb3 xb3Var2 = new xb3((wt2) obj2, v03Var, (byte) 1);
                xb3Var2.b = obj;
                return xb3Var2;
            case 2:
                xb3 xb3Var3 = new xb3((xz4) obj2, v03Var, (byte) 2);
                xb3Var3.b = obj;
                return xb3Var3;
            default:
                xb3 xb3Var4 = new xb3((Set) obj2, v03Var, (byte) 3);
                xb3Var4.b = obj;
                return xb3Var4;
        }
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        switch (b) {
            case 0:
                return ((xb3) create((aib) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 1:
                ((xb3) create((q13) obj, (v03) obj2)).invokeSuspend(fscVar);
                return fscVar;
            case 2:
                ((xb3) create((fw7) obj, (v03) obj2)).invokeSuspend(fscVar);
                return fscVar;
            default:
                return ((xb3) create((fw7) obj, (v03) obj2)).invokeSuspend(fscVar);
        }
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        fsc fscVar = fsc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                wjf.b(obj);
                aib aibVar = (aib) this.b;
                if ((aibVar instanceof la3) && aibVar.a <= ((aib) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                wjf.b(obj);
                i13 c = ((q13) this.b).c();
                wt2 wt2Var = (wt2) obj2;
                try {
                    w9c w9cVar = new w9c();
                    w9cVar.f = ddf.c(ddf.b(c), true, w9cVar);
                    try {
                        do {
                            unsafe = ey.a;
                            j = w9c.h;
                            intVolatile = unsafe.getIntVolatile(w9cVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    w9c.n(intVolatile);
                                    throw null;
                                }
                            }
                            wt2Var.invoke();
                            return fscVar;
                        } while (!unsafe.compareAndSwapInt(w9cVar, j, intVolatile, 0));
                        wt2Var.invoke();
                        return fscVar;
                    } finally {
                        w9cVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                wjf.b(obj);
                ((xz4) obj2).invoke((fw7) this.b);
                return fscVar;
            default:
                wjf.b(obj);
                Set keySet = ((fw7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(jp2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((nz8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != w0b.a) {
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
