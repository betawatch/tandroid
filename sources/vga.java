// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class vga {
    public final wwb a;
    public final u83 b;
    public final AtomicReference c;

    public vga(qy2 qy2Var, wwb wwbVar, u83 u83Var) {
        qy2Var.getClass();
        wwbVar.getClass();
        u83Var.getClass();
        this.a = wwbVar;
        this.b = u83Var;
        this.c = new AtomicReference();
        k0e.b(jke.a(qy2Var), new tga(this, null, (byte) 0));
    }

    public final jea a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = f0e.a(new tga(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (jea) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return wwb.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(jea jeaVar, ey2 ey2Var) {
        uga ugaVar;
        int i;
        if (ey2Var instanceof uga) {
            ugaVar = (uga) ey2Var;
            int i2 = ugaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ugaVar.c = i2 - TLObject.FLAG_31;
                Object obj = ugaVar.a;
                i = ugaVar.c;
                if (i != 0) {
                    m3f.b(obj);
                    u83 u83Var = this.b;
                    b93 b93Var = new b93(jeaVar, null);
                    ugaVar.c = 1;
                    Object a = u83Var.a(b93Var, ugaVar);
                    zy2 zy2Var = zy2.a;
                    if (a == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (i != 1) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    m3f.b(obj);
                }
                return lec.a;
            }
        }
        ugaVar = new uga(this, ey2Var);
        Object obj2 = ugaVar.a;
        i = ugaVar.c;
        if (i != 0) {
        }
        return lec.a;
    }
}
