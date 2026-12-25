// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vta {
    public final cbc a;
    public final rc3 b;
    public final AtomicReference c;

    public vta(i23 i23Var, cbc cbcVar, rc3 rc3Var) {
        i23Var.getClass();
        cbcVar.getClass();
        rc3Var.getClass();
        this.a = cbcVar;
        this.b = rc3Var;
        this.c = new AtomicReference();
        the.b(q2f.a(i23Var), new tta(this, null, (byte) 0));
    }

    public final hra a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = she.a(new tta(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (hra) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return cbc.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(hra hraVar, w13 w13Var) {
        uta utaVar;
        int i;
        if (w13Var instanceof uta) {
            utaVar = (uta) w13Var;
            int i2 = utaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                utaVar.c = i2 - TLObject.FLAG_31;
                Object obj = utaVar.a;
                i = utaVar.c;
                if (i != 0) {
                    blf.b(obj);
                    rc3 rc3Var = this.b;
                    yc3 yc3Var = new yc3(hraVar, null);
                    utaVar.c = 1;
                    Object a = rc3Var.a(yc3Var, utaVar);
                    r23 r23Var = r23.a;
                    if (a == r23Var) {
                        return r23Var;
                    }
                } else {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    blf.b(obj);
                }
                return etc.a;
            }
        }
        utaVar = new uta(this, w13Var);
        Object obj2 = utaVar.a;
        i = utaVar.c;
        if (i != 0) {
        }
        return etc.a;
    }
}
