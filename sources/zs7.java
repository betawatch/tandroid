// default package

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zs7 {
    public final ts4 a;
    public final s63 b;
    public final HashMap c;

    public zs7(Context context, s63 s63Var) {
        ts4 ts4Var = new ts4(context);
        this.c = new HashMap();
        this.a = ts4Var;
        this.b = s63Var;
    }

    public final synchronized c8e a(String str) {
        if (this.c.containsKey(str)) {
            return (c8e) this.c.get(str);
        }
        CctBackendFactory U = this.a.U(str);
        if (U == null) {
            return null;
        }
        s63 s63Var = this.b;
        c8e create = U.create(new gc0((Context) s63Var.b, (wn2) s63Var.c, (wn2) s63Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
