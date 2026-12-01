// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vea {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final ik4 a;
    public final rk4 b;
    public final yfa c;
    public final f64 d;
    public final qy2 e;

    public vea(ik4 ik4Var, rk4 rk4Var, yfa yfaVar, f64 f64Var, qy2 qy2Var) {
        ik4Var.getClass();
        rk4Var.getClass();
        yfaVar.getClass();
        f64Var.getClass();
        qy2Var.getClass();
        this.a = ik4Var;
        this.b = rk4Var;
        this.c = yfaVar;
        this.d = f64Var;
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
        uea ueaVar;
        int i;
        Collection values;
        Iterator it;
        if (ey2Var instanceof uea) {
            ueaVar = (uea) ey2Var;
            int i2 = ueaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ueaVar.c = i2 - TLObject.FLAG_31;
                Object obj = ueaVar.a;
                i = ueaVar.c;
                yfa yfaVar = this.c;
                zy2 zy2Var = zy2.a;
                if (i != 0) {
                    l3f.b(obj);
                    ml4 ml4Var = ml4.a;
                    ueaVar.c = 1;
                    obj = ml4Var.b(ueaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l3f.b(obj);
                        Boolean b = yfaVar.a.b();
                        if (!((b == null && (b = yfaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= yfaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    l3f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((xz2) it.next()).a.a()) {
                            ueaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        ueaVar = new uea(this, ey2Var);
        Object obj2 = ueaVar.a;
        i = ueaVar.c;
        yfa yfaVar2 = this.c;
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
