// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class wz5 implements u44 {
    public static final uz5 f;
    public static final uz5 h;
    public final HashMap a;
    public final HashMap b;
    public final tz5 c;
    public boolean d;
    public static final tz5 e = new tz5((byte) 0);
    public static final vz5 n = new vz5();

    /* JADX WARN: Type inference failed for: r0v1, types: [uz5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [uz5] */
    static {
        final byte b = 0;
        f = new eic() { // from class: uz5
            @Override // t44
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((fic) obj2).b((String) obj);
                        break;
                    default:
                        ((fic) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new eic() { // from class: uz5
            @Override // t44
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((fic) obj2).b((String) obj);
                        break;
                    default:
                        ((fic) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public wz5() {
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

    @Override // u44
    public final u44 a(Class cls, hv7 hv7Var) {
        this.a.put(cls, hv7Var);
        this.b.remove(cls);
        return this;
    }
}
