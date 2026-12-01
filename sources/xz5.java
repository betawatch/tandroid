// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xz5 implements v44 {
    public static final vz5 f;
    public static final vz5 h;
    public final HashMap a;
    public final HashMap b;
    public final uz5 c;
    public boolean d;
    public static final uz5 e = new uz5((byte) 0);
    public static final wz5 n = new wz5();

    /* JADX WARN: Type inference failed for: r0v1, types: [vz5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [vz5] */
    static {
        final byte b = 0;
        f = new bic() { // from class: vz5
            @Override // u44
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((cic) obj2).b((String) obj);
                        break;
                    default:
                        ((cic) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new bic() { // from class: vz5
            @Override // u44
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((cic) obj2).b((String) obj);
                        break;
                    default:
                        ((cic) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public xz5() {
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

    @Override // v44
    public final v44 a(Class cls, gv7 gv7Var) {
        this.a.put(cls, gv7Var);
        this.b.remove(cls);
        return this;
    }
}
