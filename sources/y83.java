// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y83 extends lqb implements xw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y83(Object obj, wy2 wy2Var, byte b) {
        super(1, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // oh0
    public final wy2 create(wy2 wy2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new y83((vsa) obj, wy2Var, (byte) 0);
            default:
                return new y83((la3) obj, wy2Var, (byte) 1);
        }
    }

    @Override // xw4
    public final Object invoke(Object obj) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        wy2 wy2Var = (wy2) obj;
        switch (b) {
        }
        return ((y83) create(wy2Var)).invokeSuspend(a8fVar);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                a8f a8fVar = a8f.a;
                if (z) {
                    if (z) {
                        wzh.b(obj);
                        return a8fVar;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wzh.b(obj);
                vsa vsaVar = (vsa) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) vsaVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = vsaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    ej6.n("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) vsaVar.e.getValue()).getAll().isEmpty()) {
                    Context context = vsaVar.c;
                    String str = vsaVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        tsa.a(context, str);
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
                if (a8fVar == sz2Var) {
                    return sz2Var;
                }
                return a8fVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    wzh.b(obj);
                    this.b = true;
                    Object invoke = ((la3) obj2).invoke(this);
                    return invoke == sz2Var ? sz2Var : invoke;
                }
                if (z2) {
                    wzh.b(obj);
                    return obj;
                }
                rfe.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
