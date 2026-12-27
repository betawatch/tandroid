// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class x91 implements bge {
    public final /* synthetic */ y91 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x91(y91 y91Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = y91Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // bge
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        y91 y91Var = this.a;
        y91Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (y91Var.d == null) {
                y91Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            y91Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (y91Var instanceof vo7) {
                y91Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            y91Var.a(pair, obj5);
            an.h3(new fi((Object) y91Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                y91Var.g(this.d, this.e, obj2);
                y91Var.a(pair, obj2);
            }
            an.h3(new fi((Object) y91Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}
