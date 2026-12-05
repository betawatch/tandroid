// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class w83 extends hnb implements vu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w83(Object obj, wy2 wy2Var, byte b) {
        super(1, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // og0
    public final wy2 create(wy2 wy2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new w83((kqa) obj, wy2Var, (byte) 0);
            default:
                return new w83((ja3) obj, wy2Var, (byte) 1);
        }
    }

    @Override // vu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        wy2 wy2Var = (wy2) obj;
        switch (b) {
        }
        return ((w83) create(wy2Var)).invokeSuspend(vgcVar);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                vgc vgcVar = vgc.a;
                if (z) {
                    if (z) {
                        e6f.b(obj);
                        return vgcVar;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                kqa kqaVar = (kqa) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) kqaVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = kqaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    zt3.d("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) kqaVar.e.getValue()).getAll().isEmpty()) {
                    Context context = kqaVar.c;
                    String str = kqaVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        iqa.a(context, str);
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
                if (vgcVar == sz2Var) {
                    return sz2Var;
                }
                return vgcVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    e6f.b(obj);
                    this.b = true;
                    Object invoke = ((ja3) obj2).invoke(this);
                    return invoke == sz2Var ? sz2Var : invoke;
                }
                if (z2) {
                    e6f.b(obj);
                    return obj;
                }
                xob.c("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
