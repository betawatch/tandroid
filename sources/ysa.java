// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ysa {
    public final ra3 a;
    public final zsa b;
    public final Context c;
    public final String d;
    public final uqb e;
    public final LinkedHashSet f;

    public ysa(Context context, String str, Set set, ra3 ra3Var, zsa zsaVar) {
        set.getClass();
        ss8 ss8Var = new ss8((byte) 1, context, str);
        this.a = ra3Var;
        this.b = zsaVar;
        this.c = context;
        this.d = str;
        this.e = new uqb(ss8Var);
        this.f = set == bta.a ? null : new LinkedHashSet(set);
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
        xsa xsaVar;
        Object obj2;
        int i;
        if (rz2Var instanceof xsa) {
            xsaVar = (xsa) rz2Var;
            int i2 = xsaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xsaVar.d = i2 - TLObject.FLAG_31;
                obj2 = xsaVar.b;
                i = xsaVar.d;
                boolean z = true;
                if (i != 0) {
                    a9f.b(obj2);
                    xsaVar.a = this;
                    xsaVar.d = 1;
                    obj2 = this.a.invoke(obj, xsaVar);
                    m03 m03Var = m03.a;
                    if (obj2 == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (i != 1) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = xsaVar.a;
                    a9f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                uqb uqbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) uqbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) uqbVar.getValue()).getAll();
                all.getClass();
            }
        }
        xsaVar = new xsa(this, rz2Var);
        obj2 = xsaVar.b;
        i = xsaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
