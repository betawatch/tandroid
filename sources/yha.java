// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yha {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final sl4 a;
    public final bm4 b;
    public final bja c;
    public final h74 d;
    public final tz2 e;

    public yha(sl4 sl4Var, bm4 bm4Var, bja bjaVar, h74 h74Var, tz2 tz2Var) {
        sl4Var.getClass();
        bm4Var.getClass();
        bjaVar.getClass();
        h74Var.getClass();
        tz2Var.getClass();
        this.a = sl4Var;
        this.b = bm4Var;
        this.c = bjaVar;
        this.d = h74Var;
        this.e = tz2Var;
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
    public final Object a(hz2 hz2Var) {
        xha xhaVar;
        int i;
        Collection values;
        Iterator it;
        if (hz2Var instanceof xha) {
            xhaVar = (xha) hz2Var;
            int i2 = xhaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xhaVar.c = i2 - TLObject.FLAG_31;
                Object obj = xhaVar.a;
                i = xhaVar.c;
                bja bjaVar = this.c;
                c03 c03Var = c03.a;
                if (i != 0) {
                    f7f.b(obj);
                    wm4 wm4Var = wm4.a;
                    xhaVar.c = 1;
                    obj = wm4Var.b(xhaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        f7f.b(obj);
                        Boolean b = bjaVar.a.b();
                        if (!((b == null && (b = bjaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= bjaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    f7f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((a13) it.next()).a.a()) {
                            xhaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        xhaVar = new xha(this, hz2Var);
        Object obj2 = xhaVar.a;
        i = xhaVar.c;
        bja bjaVar2 = this.c;
        c03 c03Var2 = c03.a;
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
