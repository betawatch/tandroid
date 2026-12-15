// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xe3 implements x96 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public xe3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        xk2 xk2Var = xk2.c;
        Class<?> cls = obj.getClass();
        vk2 vk2Var = (vk2) xk2Var.a.get(cls);
        this.c = vk2Var == null ? xk2Var.a(cls, null) : vk2Var;
    }

    @Override // x96
    public final void b(aa6 aa6Var, q96 q96Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                j04 j04Var = (j04) obj;
                int i = we3.a[q96Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? cu2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new pw((byte) 7), 500L);
                    j04Var.a.b(j04Var);
                } else if (i == 7) {
                    ji6.j("ON_ANY must not been send by anybody");
                    break;
                }
                x96 x96Var = (x96) obj2;
                if (x96Var != null) {
                    x96Var.b(aa6Var, q96Var);
                    break;
                }
                break;
            case 1:
                if (q96Var == q96.ON_START) {
                    ((s96) obj).b(this);
                    ((op) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((vk2) obj2).a;
                vk2.a((List) hashMap.get(q96Var), aa6Var, q96Var, obj);
                vk2.a((List) hashMap.get(q96.ON_ANY), aa6Var, q96Var, obj);
                break;
        }
    }

    public /* synthetic */ xe3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
