// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zu8 {
    public static final yu8 Companion = new yu8();
    public final int a;
    public final String b;

    public /* synthetic */ zu8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            l4f.a(i, 3, xu8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zu8)) {
            return false;
        }
        zu8 zu8Var = (zu8) obj;
        return this.a == zu8Var.a && yv5.a(this.b, zu8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public zu8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
