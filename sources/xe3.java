// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xe3 implements v96 {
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

    @Override // v96
    public final void b(y96 y96Var, o96 o96Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                j04 j04Var = (j04) obj;
                int i = we3.a[o96Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? cu2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new pw((byte) 7), 500L);
                    j04Var.a.b(j04Var);
                } else if (i == 7) {
                    hi6.j("ON_ANY must not been send by anybody");
                    break;
                }
                v96 v96Var = (v96) obj2;
                if (v96Var != null) {
                    v96Var.b(y96Var, o96Var);
                    break;
                }
                break;
            case 1:
                if (o96Var == o96.ON_START) {
                    ((q96) obj).b(this);
                    ((op) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((vk2) obj2).a;
                vk2.a((List) hashMap.get(o96Var), y96Var, o96Var, obj);
                vk2.a((List) hashMap.get(o96.ON_ANY), y96Var, o96Var, obj);
                break;
        }
    }

    public /* synthetic */ xe3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
