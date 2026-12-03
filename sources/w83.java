// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class w83 extends tlb implements lu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w83(Object obj, wy2 wy2Var, byte b) {
        super(1, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ng0
    public final wy2 create(wy2 wy2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new w83((cpa) obj, wy2Var, (byte) 0);
            default:
                return new w83((ja3) obj, wy2Var, (byte) 1);
        }
    }

    @Override // lu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        wy2 wy2Var = (wy2) obj;
        switch (b) {
        }
        return ((w83) create(wy2Var)).invokeSuspend(ffcVar);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                ffc ffcVar = ffc.a;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                        return ffcVar;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                cpa cpaVar = (cpa) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) cpaVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = cpaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    xt3.e("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) cpaVar.e.getValue()).getAll().isEmpty()) {
                    Context context = cpaVar.c;
                    String str = cpaVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        apa.a(context, str);
                    } else {
                        File file = new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), str.concat(".xml"));
                        File file2 = new File(file.getPath() + ".bak");
                        file.delete();
                        file2.delete();
                    }
                }
                if (linkedHashSet != null) {
                    linkedHashSet.clear();
                }
                if (ffcVar == sz2Var) {
                    return sz2Var;
                }
                return ffcVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    j4f.b(obj);
                    this.b = true;
                    Object invoke = ((ja3) obj2).invoke(this);
                    return invoke == sz2Var ? sz2Var : invoke;
                }
                if (z2) {
                    j4f.b(obj);
                    return obj;
                }
                jnb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
