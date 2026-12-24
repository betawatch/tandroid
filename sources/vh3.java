// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vh3 implements kg6 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public vh3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        dn2 dn2Var = dn2.c;
        Class<?> cls = obj.getClass();
        bn2 bn2Var = (bn2) dn2Var.a.get(cls);
        this.c = bn2Var == null ? dn2Var.a(cls, null) : bn2Var;
    }

    @Override // kg6
    public final void b(ng6 ng6Var, dg6 dg6Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                l44 l44Var = (l44) obj;
                int i = uh3.a[dg6Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? lw2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new rx((byte) 7), 500L);
                    l44Var.a.b(l44Var);
                } else if (i == 7) {
                    wo6.j("ON_ANY must not been send by anybody");
                    break;
                }
                kg6 kg6Var = (kg6) obj2;
                if (kg6Var != null) {
                    kg6Var.b(ng6Var, dg6Var);
                    break;
                }
                break;
            case 1:
                if (dg6Var == dg6.ON_START) {
                    ((fg6) obj).b(this);
                    ((pq) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((bn2) obj2).a;
                bn2.a((List) hashMap.get(dg6Var), ng6Var, dg6Var, obj);
                bn2.a((List) hashMap.get(dg6.ON_ANY), ng6Var, dg6Var, obj);
                break;
        }
    }

    public /* synthetic */ vh3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
