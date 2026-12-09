// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class v6a {
    public final y6a a;
    public final y6a b;

    public v6a(y6a y6aVar, y6a y6aVar2) {
        this.a = y6aVar;
        this.b = y6aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v6a.class != obj.getClass()) {
            return false;
        }
        v6a v6aVar = (v6a) obj;
        return this.a.equals(v6aVar.a) && this.b.equals(v6aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        y6a y6aVar = this.a;
        sb.append(y6aVar);
        y6a y6aVar2 = this.b;
        if (y6aVar.equals(y6aVar2)) {
            str = "";
        } else {
            str = ", " + y6aVar2;
        }
        return k10.k(sb, str, "]");
    }
}
