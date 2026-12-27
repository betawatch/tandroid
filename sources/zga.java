// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zga {
    public final cha a;
    public final cha b;

    public zga(cha chaVar, cha chaVar2) {
        this.a = chaVar;
        this.b = chaVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zga.class != obj.getClass()) {
            return false;
        }
        zga zgaVar = (zga) obj;
        return this.a.equals(zgaVar.a) && this.b.equals(zgaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        cha chaVar = this.a;
        sb.append(chaVar);
        cha chaVar2 = this.b;
        if (chaVar.equals(chaVar2)) {
            str = "";
        } else {
            str = ", " + chaVar2;
        }
        return w50.k(sb, str, "]");
    }
}
