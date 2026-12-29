// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yla {
    public final upe a;
    public final p93 b;
    public final AtomicReference c;

    public yla(jz2 jz2Var, upe upeVar, p93 p93Var) {
        jz2Var.getClass();
        upeVar.getClass();
        p93Var.getClass();
        this.a = upeVar;
        this.b = p93Var;
        this.c = new AtomicReference();
        uwg.b(pih.a(jz2Var), new wla(this, null, (byte) 0));
    }

    public final lja a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = rwg.a(new wla(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (lja) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return upe.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(lja ljaVar, xy2 xy2Var) {
        xla xlaVar;
        int i;
        if (xy2Var instanceof xla) {
            xlaVar = (xla) xy2Var;
            int i2 = xlaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xlaVar.c = i2 - TLObject.FLAG_31;
                Object obj = xlaVar.a;
                i = xlaVar.c;
                if (i != 0) {
                    wzh.b(obj);
                    p93 p93Var = this.b;
                    w93 w93Var = new w93(ljaVar, null);
                    xlaVar.c = 1;
                    Object a = p93Var.a(w93Var, xlaVar);
                    sz2 sz2Var = sz2.a;
                    if (a == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wzh.b(obj);
                }
                return a8f.a;
            }
        }
        xlaVar = new xla(this, xy2Var);
        Object obj2 = xlaVar.a;
        i = xlaVar.c;
        if (i != 0) {
        }
        return a8f.a;
    }
}
