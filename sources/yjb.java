// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yjb {
    public final String a;
    public final String b;
    public final zjb c;

    public yjb(String str, String str2, zjb zjbVar) {
        this.a = str;
        this.b = str2;
        this.c = zjbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yjb)) {
            return false;
        }
        yjb yjbVar = (yjb) obj;
        return this.a.equals(yjbVar.a) && this.b.equals(yjbVar.b) && this.c.equals(yjbVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
