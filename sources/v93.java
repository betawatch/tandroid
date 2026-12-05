// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class v93 extends hnb implements jv4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v93(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                v93 v93Var = new v93((o7b) obj2, wy2Var, (byte) 0);
                v93Var.b = obj;
                return v93Var;
            case 1:
                v93 v93Var2 = new v93((xr2) obj2, wy2Var, (byte) 1);
                v93Var2.b = obj;
                return v93Var2;
            case 2:
                v93 v93Var3 = new v93((vu4) obj2, wy2Var, (byte) 2);
                v93Var3.b = obj;
                return v93Var3;
            default:
                v93 v93Var4 = new v93((Set) obj2, wy2Var, (byte) 3);
                v93Var4.b = obj;
                return v93Var4;
        }
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        switch (b) {
            case 0:
                return ((v93) create((o7b) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            case 1:
                ((v93) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgcVar);
                return vgcVar;
            case 2:
                ((v93) create((eo7) obj, (wy2) obj2)).invokeSuspend(vgcVar);
                return vgcVar;
            default:
                return ((v93) create((eo7) obj, (wy2) obj2)).invokeSuspend(vgcVar);
        }
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        vgc vgcVar = vgc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                e6f.b(obj);
                o7b o7bVar = (o7b) this.b;
                if ((o7bVar instanceof j83) && o7bVar.a <= ((o7b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                e6f.b(obj);
                jz2 c = ((rz2) this.b).c();
                xr2 xr2Var = (xr2) obj2;
                try {
                    tyb tybVar = new tyb();
                    tybVar.f = tye.c(tye.b(c), true, tybVar);
                    try {
                        do {
                            unsafe = rx.a;
                            j = tyb.h;
                            intVolatile = unsafe.getIntVolatile(tybVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    tyb.n(intVolatile);
                                    throw null;
                                }
                            }
                            xr2Var.invoke();
                            return vgcVar;
                        } while (!unsafe.compareAndSwapInt(tybVar, j, intVolatile, 0));
                        xr2Var.invoke();
                        return vgcVar;
                    } finally {
                        tybVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                e6f.b(obj);
                ((vu4) obj2).invoke((eo7) this.b);
                return vgcVar;
            default:
                e6f.b(obj);
                Set keySet = ((eo7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(ln2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((oq8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != mqa.a) {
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
