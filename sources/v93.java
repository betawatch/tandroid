// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class v93 extends ulb implements av4 {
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
                v93 v93Var = new v93((a6b) obj2, wy2Var, (byte) 0);
                v93Var.b = obj;
                return v93Var;
            case 1:
                v93 v93Var2 = new v93((wr2) obj2, wy2Var, (byte) 1);
                v93Var2.b = obj;
                return v93Var2;
            case 2:
                v93 v93Var3 = new v93((mu4) obj2, wy2Var, (byte) 2);
                v93Var3.b = obj;
                return v93Var3;
            default:
                v93 v93Var4 = new v93((Set) obj2, wy2Var, (byte) 3);
                v93Var4.b = obj;
                return v93Var4;
        }
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((v93) create((a6b) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 1:
                ((v93) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfcVar);
                return gfcVar;
            case 2:
                ((v93) create((tn7) obj, (wy2) obj2)).invokeSuspend(gfcVar);
                return gfcVar;
            default:
                return ((v93) create((tn7) obj, (wy2) obj2)).invokeSuspend(gfcVar);
        }
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        gfc gfcVar = gfc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                k4f.b(obj);
                a6b a6bVar = (a6b) this.b;
                if ((a6bVar instanceof j83) && a6bVar.a <= ((a6b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                k4f.b(obj);
                jz2 c = ((rz2) this.b).c();
                wr2 wr2Var = (wr2) obj2;
                try {
                    dxb dxbVar = new dxb();
                    dxbVar.f = dxe.c(dxe.b(c), true, dxbVar);
                    try {
                        do {
                            unsafe = qx.a;
                            j = dxb.h;
                            intVolatile = unsafe.getIntVolatile(dxbVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    dxb.n(intVolatile);
                                    throw null;
                                }
                            }
                            wr2Var.invoke();
                            return gfcVar;
                        } while (!unsafe.compareAndSwapInt(dxbVar, j, intVolatile, 0));
                        wr2Var.invoke();
                        return gfcVar;
                    } finally {
                        dxbVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                k4f.b(obj);
                ((mu4) obj2).invoke((tn7) this.b);
                return gfcVar;
            default:
                k4f.b(obj);
                Set keySet = ((tn7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(ln2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((fp8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != fpa.a) {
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
