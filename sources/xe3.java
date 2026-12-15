// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xe3 implements u96 {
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

    @Override // u96
    public final void b(x96 x96Var, n96 n96Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                i04 i04Var = (i04) obj;
                int i = we3.a[n96Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? cu2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new pw((byte) 7), 500L);
                    i04Var.a.b(i04Var);
                } else if (i == 7) {
                    gi6.j("ON_ANY must not been send by anybody");
                    break;
                }
                u96 u96Var = (u96) obj2;
                if (u96Var != null) {
                    u96Var.b(x96Var, n96Var);
                    break;
                }
                break;
            case 1:
                if (n96Var == n96.ON_START) {
                    ((p96) obj).b(this);
                    ((op) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((vk2) obj2).a;
                vk2.a((List) hashMap.get(n96Var), x96Var, n96Var, obj);
                vk2.a((List) hashMap.get(n96.ON_ANY), x96Var, n96Var, obj);
                break;
        }
    }

    public /* synthetic */ xe3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
