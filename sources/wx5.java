// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wx5 implements v34 {
    public static final ux5 f;
    public static final ux5 h;
    public final HashMap a;
    public final HashMap b;
    public final tx5 c;
    public boolean d;
    public static final tx5 e = new tx5((byte) 0);
    public static final vx5 n = new vx5();

    /* JADX WARN: Type inference failed for: r0v1, types: [ux5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [ux5] */
    static {
        final byte b = 0;
        f = new pfc() { // from class: ux5
            @Override // u34
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((qfc) obj2).b((String) obj);
                        break;
                    default:
                        ((qfc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new pfc() { // from class: ux5
            @Override // u34
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((qfc) obj2).b((String) obj);
                        break;
                    default:
                        ((qfc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public wx5() {
        HashMap hashMap = new HashMap();
        this.a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.b = hashMap2;
        this.c = e;
        this.d = false;
        hashMap2.put(String.class, f);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, h);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, n);
        hashMap.remove(Date.class);
    }

    @Override // v34
    public final v34 a(Class cls, us7 us7Var) {
        this.a.put(cls, us7Var);
        this.b.remove(cls);
        return this;
    }
}
