// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yja {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final en4 a;
    public final nn4 b;
    public final cla c;
    public final e84 d;
    public final jz2 e;

    public yja(en4 en4Var, nn4 nn4Var, cla claVar, e84 e84Var, jz2 jz2Var) {
        en4Var.getClass();
        nn4Var.getClass();
        claVar.getClass();
        e84Var.getClass();
        jz2Var.getClass();
        this.a = en4Var;
        this.b = nn4Var;
        this.c = claVar;
        this.d = e84Var;
        this.e = jz2Var;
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
    public final Object a(xy2 xy2Var) {
        xja xjaVar;
        int i;
        Collection values;
        Iterator it;
        if (xy2Var instanceof xja) {
            xjaVar = (xja) xy2Var;
            int i2 = xjaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xjaVar.c = i2 - TLObject.FLAG_31;
                Object obj = xjaVar.a;
                i = xjaVar.c;
                cla claVar = this.c;
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    wzh.b(obj);
                    ho4 ho4Var = ho4.a;
                    xjaVar.c = 1;
                    obj = ho4Var.b(xjaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wzh.b(obj);
                        Boolean b = claVar.a.b();
                        if (!((b == null && (b = claVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= claVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    wzh.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((q03) it.next()).a.a()) {
                            xjaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        xjaVar = new xja(this, xy2Var);
        Object obj2 = xjaVar.a;
        i = xjaVar.c;
        cla claVar2 = this.c;
        sz2 sz2Var2 = sz2.a;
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
