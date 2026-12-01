// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class wea {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final ik4 a;
    public final rk4 b;
    public final zfa c;
    public final e64 d;
    public final qy2 e;

    public wea(ik4 ik4Var, rk4 rk4Var, zfa zfaVar, e64 e64Var, qy2 qy2Var) {
        ik4Var.getClass();
        rk4Var.getClass();
        zfaVar.getClass();
        e64Var.getClass();
        qy2Var.getClass();
        this.a = ik4Var;
        this.b = rk4Var;
        this.c = zfaVar;
        this.d = e64Var;
        this.e = qy2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0079, code lost:
    
        if (r6.b(r0) == r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007b, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0044, code lost:
    
        if (r7 != r5) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ey2 ey2Var) {
        vea veaVar;
        int i;
        Collection values;
        Iterator it;
        if (ey2Var instanceof vea) {
            veaVar = (vea) ey2Var;
            int i2 = veaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                veaVar.c = i2 - TLObject.FLAG_31;
                Object obj = veaVar.a;
                i = veaVar.c;
                zfa zfaVar = this.c;
                zy2 zy2Var = zy2.a;
                if (i != 0) {
                    m3f.b(obj);
                    ml4 ml4Var = ml4.a;
                    veaVar.c = 1;
                    obj = ml4Var.b(veaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            rmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        m3f.b(obj);
                        Boolean b = zfaVar.a.b();
                        if (!((b == null && (b = zfaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= zfaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    m3f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((xz2) it.next()).a.a()) {
                            veaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        veaVar = new vea(this, ey2Var);
        Object obj2 = veaVar.a;
        i = veaVar.c;
        zfa zfaVar2 = this.c;
        zy2 zy2Var2 = zy2.a;
        if (i != 0) {
        }
        values = ((Map) obj2).values();
        if (values instanceof Collection) {
        }
        it = values.iterator();
        while (it.hasNext()) {
        }
        Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
        return Boolean.FALSE;
    }
}
