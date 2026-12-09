// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xja {
    public final g0c a;
    public final x93 b;
    public final AtomicReference c;

    public xja(tz2 tz2Var, g0c g0cVar, x93 x93Var) {
        tz2Var.getClass();
        g0cVar.getClass();
        x93Var.getClass();
        this.a = g0cVar;
        this.b = x93Var;
        this.c = new AtomicReference();
        x3e.b(vne.a(tz2Var), new vja(this, null, (byte) 0));
    }

    public final lha a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = s3e.a(new vja(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (lha) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return g0c.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(lha lhaVar, hz2 hz2Var) {
        wja wjaVar;
        int i;
        if (hz2Var instanceof wja) {
            wjaVar = (wja) hz2Var;
            int i2 = wjaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wjaVar.c = i2 - TLObject.FLAG_31;
                Object obj = wjaVar.a;
                i = wjaVar.c;
                if (i != 0) {
                    f7f.b(obj);
                    x93 x93Var = this.b;
                    ea3 ea3Var = new ea3(lhaVar, null);
                    wjaVar.c = 1;
                    Object a = x93Var.a(ea3Var, wjaVar);
                    c03 c03Var = c03.a;
                    if (a == c03Var) {
                        return c03Var;
                    }
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f7f.b(obj);
                }
                return whc.a;
            }
        }
        wjaVar = new wja(this, hz2Var);
        Object obj2 = wjaVar.a;
        i = wjaVar.c;
        if (i != 0) {
        }
        return whc.a;
    }
}
