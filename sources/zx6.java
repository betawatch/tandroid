// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zx6 extends rw4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public zx6(uac uacVar, Object obj, Object obj2) {
        super(uacVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // rw4, uac
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // rw4, uac
    public final rac f(int i, rac racVar, boolean z) {
        this.e.f(i, racVar, z);
        if (Objects.equals(racVar.b, this.g) && z) {
            racVar.b = h;
        }
        return racVar;
    }

    @Override // rw4, uac
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // rw4, uac
    public final tac m(int i, tac tacVar, long j) {
        this.e.m(i, tacVar, j);
        if (Objects.equals(tacVar.a, this.f)) {
            tacVar.a = tac.p;
        }
        return tacVar;
    }
}
