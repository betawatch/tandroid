// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vsa {
    public final ra3 a;
    public final wsa b;
    public final Context c;
    public final String d;
    public final nqb e;
    public final LinkedHashSet f;

    public vsa(Context context, String str, Set set, ra3 ra3Var, wsa wsaVar) {
        set.getClass();
        ps8 ps8Var = new ps8((byte) 1, context, str);
        this.a = ra3Var;
        this.b = wsaVar;
        this.c = context;
        this.d = str;
        this.e = new nqb(ps8Var);
        this.f = set == ysa.a ? null : new LinkedHashSet(set);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (r4.isEmpty() == false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, rz2 rz2Var) {
        usa usaVar;
        Object obj2;
        int i;
        if (rz2Var instanceof usa) {
            usaVar = (usa) rz2Var;
            int i2 = usaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                usaVar.d = i2 - TLObject.FLAG_31;
                obj2 = usaVar.b;
                i = usaVar.d;
                boolean z = true;
                if (i != 0) {
                    q8f.b(obj2);
                    usaVar.a = this;
                    usaVar.d = 1;
                    obj2 = this.a.invoke(obj, usaVar);
                    m03 m03Var = m03.a;
                    if (obj2 == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (i != 1) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = usaVar.a;
                    q8f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                nqb nqbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) nqbVar.getValue();
                    if (!linkedHashSet.isEmpty()) {
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            if (sharedPreferences.contains((String) it.next())) {
                                break;
                            }
                        }
                    }
                    z = false;
                    return Boolean.valueOf(z);
                }
                Map<String, ?> all = ((SharedPreferences) nqbVar.getValue()).getAll();
                all.getClass();
            }
        }
        usaVar = new usa(this, rz2Var);
        obj2 = usaVar.b;
        i = usaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
