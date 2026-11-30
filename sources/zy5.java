// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zy5 implements y34 {
    public static final xy5 f;
    public static final xy5 h;
    public final HashMap a;
    public final HashMap b;
    public final wy5 c;
    public boolean d;
    public static final wy5 e = new wy5((byte) 0);
    public static final yy5 n = new yy5();

    /* JADX WARN: Type inference failed for: r0v1, types: [xy5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [xy5] */
    static {
        final byte b = 0;
        f = new wgc() { // from class: xy5
            @Override // x34
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((xgc) obj2).b((String) obj);
                        break;
                    default:
                        ((xgc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new wgc() { // from class: xy5
            @Override // x34
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((xgc) obj2).b((String) obj);
                        break;
                    default:
                        ((xgc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public zy5() {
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

    @Override // y34
    public final y34 a(Class cls, cu7 cu7Var) {
        this.a.put(cls, cu7Var);
        this.b.remove(cls);
        return this;
    }
}
