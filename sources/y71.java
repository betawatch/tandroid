// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class y71 implements mic {
    public final /* synthetic */ z71 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ y71(z71 z71Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = z71Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // mic
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        z71 z71Var = this.a;
        z71Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (z71Var.d == null) {
                z71Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            z71Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (z71Var instanceof yf7) {
                z71Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            z71Var.a(pair, obj5);
            ol.d3(new sg((Object) z71Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                z71Var.g(this.d, this.e, obj2);
                z71Var.a(pair, obj2);
            }
            ol.d3(new sg((Object) z71Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}
