// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class w96 implements oa4 {
    public static final u96 f;
    public static final u96 h;
    public final HashMap a;
    public final HashMap b;
    public final t96 c;
    public boolean d;
    public static final t96 e = new t96((byte) 0);
    public static final v96 n = new v96();

    /* JADX WARN: Type inference failed for: r0v1, types: [u96] */
    /* JADX WARN: Type inference failed for: r0v2, types: [u96] */
    static {
        final byte b = 0;
        f = new tyc() { // from class: u96
            @Override // na4
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((uyc) obj2).b((String) obj);
                        break;
                    default:
                        ((uyc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new tyc() { // from class: u96
            @Override // na4
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((uyc) obj2).b((String) obj);
                        break;
                    default:
                        ((uyc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public w96() {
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

    @Override // oa4
    public final oa4 c(Class cls, y68 y68Var) {
        this.a.put(cls, y68Var);
        this.b.remove(cls);
        return this;
    }
}
