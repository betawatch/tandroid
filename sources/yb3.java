// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yb3 implements o46 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public yb3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        ai2 ai2Var = ai2.c;
        Class<?> cls = obj.getClass();
        yh2 yh2Var = (yh2) ai2Var.a.get(cls);
        this.c = yh2Var == null ? ai2Var.a(cls, null) : yh2Var;
    }

    @Override // o46
    public final void b(r46 r46Var, h46 h46Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ay3 ay3Var = (ay3) obj;
                int i = xb3.a[h46Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? dr2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new yw((byte) 7), 500L);
                    ay3Var.a.b(ay3Var);
                } else if (i == 7) {
                    ld6.l("ON_ANY must not been send by anybody");
                    break;
                }
                o46 o46Var = (o46) obj2;
                if (o46Var != null) {
                    o46Var.b(r46Var, h46Var);
                    break;
                }
                break;
            case 1:
                if (h46Var == h46.ON_START) {
                    ((j46) obj).b(this);
                    ((cq) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((yh2) obj2).a;
                yh2.a((List) hashMap.get(h46Var), r46Var, h46Var, obj);
                yh2.a((List) hashMap.get(h46.ON_ANY), r46Var, h46Var, obj);
                break;
        }
    }

    public /* synthetic */ yb3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
