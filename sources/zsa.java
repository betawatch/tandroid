// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zsa {
    public final ra3 a;
    public final ata b;
    public final Context c;
    public final String d;
    public final yqb e;
    public final LinkedHashSet f;

    public zsa(Context context, String str, Set set, ra3 ra3Var, ata ataVar) {
        set.getClass();
        ts8 ts8Var = new ts8((byte) 1, context, str);
        this.a = ra3Var;
        this.b = ataVar;
        this.c = context;
        this.d = str;
        this.e = new yqb(ts8Var);
        this.f = set == cta.a ? null : new LinkedHashSet(set);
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
        ysa ysaVar;
        Object obj2;
        int i;
        if (rz2Var instanceof ysa) {
            ysaVar = (ysa) rz2Var;
            int i2 = ysaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ysaVar.d = i2 - TLObject.FLAG_31;
                obj2 = ysaVar.b;
                i = ysaVar.d;
                boolean z = true;
                if (i != 0) {
                    c9f.b(obj2);
                    ysaVar.a = this;
                    ysaVar.d = 1;
                    obj2 = this.a.invoke(obj, ysaVar);
                    m03 m03Var = m03.a;
                    if (obj2 == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (i != 1) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = ysaVar.a;
                    c9f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                yqb yqbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) yqbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) yqbVar.getValue()).getAll();
                all.getClass();
            }
        }
        ysaVar = new ysa(this, rz2Var);
        obj2 = ysaVar.b;
        i = ysaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
