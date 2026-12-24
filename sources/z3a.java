// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class z3a extends na {
    public final b4a c;
    public final String d;

    public z3a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        b4a b4aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || z3a.class != obj.getClass()) {
            return false;
        }
        z3a z3aVar = (z3a) obj;
        if (this.a != z3aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, z3aVar.d);
        }
        b4a b4aVar2 = this.c;
        return b4aVar2 == null || (b4aVar = z3aVar.c) == null || b4aVar2.d == b4aVar.d;
    }

    public z3a(b4a b4aVar) {
        super(2, false);
        this.c = b4aVar;
    }

    public z3a(int i) {
        super(i, false);
        this.c = null;
    }
}
