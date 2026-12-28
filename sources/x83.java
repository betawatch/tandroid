// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class x83 extends dob implements ww4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x83(Object obj, uy2 uy2Var, byte b) {
        super(1, uy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // oh0
    public final uy2 create(uy2 uy2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new x83((cra) obj, uy2Var, (byte) 0);
            default:
                return new x83((ka3) obj, uy2Var, (byte) 1);
        }
    }

    @Override // ww4
    public final Object invoke(Object obj) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        uy2 uy2Var = (uy2) obj;
        switch (b) {
        }
        return ((x83) create(uy2Var)).invokeSuspend(j4fVar);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        qz2 qz2Var = qz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                j4f j4fVar = j4f.a;
                if (z) {
                    if (z) {
                        gwh.b(obj);
                        return j4fVar;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gwh.b(obj);
                cra craVar = (cra) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) craVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = craVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    as3.d("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) craVar.e.getValue()).getAll().isEmpty()) {
                    Context context = craVar.c;
                    String str = craVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        ara.a(context, str);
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
                if (j4fVar == qz2Var) {
                    return qz2Var;
                }
                return j4fVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    gwh.b(obj);
                    this.b = true;
                    Object invoke = ((ka3) obj2).invoke(this);
                    return invoke == qz2Var ? qz2Var : invoke;
                }
                if (z2) {
                    gwh.b(obj);
                    return obj;
                }
                vce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
