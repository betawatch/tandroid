// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xqa {
    public final aa3 a;
    public final yqa b;
    public final Context c;
    public final String d;
    public final kob e;
    public final LinkedHashSet f;

    public xqa(Context context, String str, Set set, aa3 aa3Var, yqa yqaVar) {
        set.getClass();
        uq8 uq8Var = new uq8((byte) 1, context, str);
        this.a = aa3Var;
        this.b = yqaVar;
        this.c = context;
        this.d = str;
        this.e = new kob(uq8Var);
        this.f = set == ara.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, cz2 cz2Var) {
        wqa wqaVar;
        Object obj2;
        int i;
        if (cz2Var instanceof wqa) {
            wqaVar = (wqa) cz2Var;
            int i2 = wqaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wqaVar.d = i2 - TLObject.FLAG_31;
                obj2 = wqaVar.b;
                i = wqaVar.d;
                boolean z = true;
                if (i != 0) {
                    i6f.b(obj2);
                    wqaVar.a = this;
                    wqaVar.d = 1;
                    obj2 = this.a.invoke(obj, wqaVar);
                    xz2 xz2Var = xz2.a;
                    if (obj2 == xz2Var) {
                        return xz2Var;
                    }
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = wqaVar.a;
                    i6f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                kob kobVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) kobVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) kobVar.getValue()).getAll();
                all.getClass();
            }
        }
        wqaVar = new wqa(this, cz2Var);
        obj2 = wqaVar.b;
        i = wqaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
