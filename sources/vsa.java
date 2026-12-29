// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vsa {
    public final x93 a;
    public final wsa b;
    public final Context c;
    public final String d;
    public final grb e;
    public final LinkedHashSet f;

    public vsa(Context context, String str, Set set, x93 x93Var, wsa wsaVar) {
        set.getClass();
        du8 du8Var = new du8((byte) 1, context, str);
        this.a = x93Var;
        this.b = wsaVar;
        this.c = context;
        this.d = str;
        this.e = new grb(du8Var);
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
    public final Object a(Object obj, xy2 xy2Var) {
        usa usaVar;
        Object obj2;
        int i;
        if (xy2Var instanceof usa) {
            usaVar = (usa) xy2Var;
            int i2 = usaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                usaVar.d = i2 - TLObject.FLAG_31;
                obj2 = usaVar.b;
                i = usaVar.d;
                boolean z = true;
                if (i != 0) {
                    wzh.b(obj2);
                    usaVar.a = this;
                    usaVar.d = 1;
                    obj2 = this.a.invoke(obj, usaVar);
                    sz2 sz2Var = sz2.a;
                    if (obj2 == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = usaVar.a;
                    wzh.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                grb grbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) grbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) grbVar.getValue()).getAll();
                all.getClass();
            }
        }
        usaVar = new usa(this, xy2Var);
        obj2 = usaVar.b;
        i = usaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
