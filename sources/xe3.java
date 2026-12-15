// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xe3 implements s96 {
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

    @Override // s96
    public final void b(v96 v96Var, l96 l96Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                g04 g04Var = (g04) obj;
                int i = we3.a[l96Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? cu2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new pw((byte) 7), 500L);
                    g04Var.a.b(g04Var);
                } else if (i == 7) {
                    ei6.j("ON_ANY must not been send by anybody");
                    break;
                }
                s96 s96Var = (s96) obj2;
                if (s96Var != null) {
                    s96Var.b(v96Var, l96Var);
                    break;
                }
                break;
            case 1:
                if (l96Var == l96.ON_START) {
                    ((n96) obj).b(this);
                    ((op) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((vk2) obj2).a;
                vk2.a((List) hashMap.get(l96Var), v96Var, l96Var, obj);
                vk2.a((List) hashMap.get(l96.ON_ANY), v96Var, l96Var, obj);
                break;
        }
    }

    public /* synthetic */ xe3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
