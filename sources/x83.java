// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class x83 extends ulb implements nu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x83(Object obj, xy2 xy2Var, byte b) {
        super(1, xy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // og0
    public final xy2 create(xy2 xy2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new x83((dpa) obj, xy2Var, (byte) 0);
            default:
                return new x83((ka3) obj, xy2Var, (byte) 1);
        }
    }

    @Override // nu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        xy2 xy2Var = (xy2) obj;
        switch (b) {
        }
        return ((x83) create(xy2Var)).invokeSuspend(gfcVar);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        tz2 tz2Var = tz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                gfc gfcVar = gfc.a;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                        return gfcVar;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                dpa dpaVar = (dpa) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) dpaVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = dpaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    yt3.e("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) dpaVar.e.getValue()).getAll().isEmpty()) {
                    Context context = dpaVar.c;
                    String str = dpaVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        bpa.a(context, str);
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
                if (gfcVar == tz2Var) {
                    return tz2Var;
                }
                return gfcVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    j4f.b(obj);
                    this.b = true;
                    Object invoke = ((ka3) obj2).invoke(this);
                    return invoke == tz2Var ? tz2Var : invoke;
                }
                if (z2) {
                    j4f.b(obj);
                    return obj;
                }
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
