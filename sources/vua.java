// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vua {
    public final ncc a;
    public final tc3 b;
    public final AtomicReference c;

    public vua(k23 k23Var, ncc nccVar, tc3 tc3Var) {
        k23Var.getClass();
        nccVar.getClass();
        tc3Var.getClass();
        this.a = nccVar;
        this.b = tc3Var;
        this.c = new AtomicReference();
        bje.b(v3f.a(k23Var), new tua(this, null, (byte) 0));
    }

    public final hsa a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = yie.a(new tua(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (hsa) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return ncc.a().c - l.longValue() >= ((long) num.intValue());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(4:18|19|20|(1:22))|11|12|13))|25|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
    
        android.util.Log.w("FirebaseSessions", "Failed to update config values: " + r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(hsa hsaVar, y13 y13Var) {
        uua uuaVar;
        int i;
        if (y13Var instanceof uua) {
            uuaVar = (uua) y13Var;
            int i2 = uuaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                uuaVar.c = i2 - TLObject.FLAG_31;
                Object obj = uuaVar.a;
                i = uuaVar.c;
                if (i != 0) {
                    jmf.b(obj);
                    tc3 tc3Var = this.b;
                    ad3 ad3Var = new ad3(hsaVar, null);
                    uuaVar.c = 1;
                    Object a = tc3Var.a(ad3Var, uuaVar);
                    t23 t23Var = t23.a;
                    if (a == t23Var) {
                        return t23Var;
                    }
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jmf.b(obj);
                }
                return nuc.a;
            }
        }
        uuaVar = new uua(this, y13Var);
        Object obj2 = uuaVar.a;
        i = uuaVar.c;
        if (i != 0) {
        }
        return nuc.a;
    }
}
