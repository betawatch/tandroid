// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ypa {
    public static final ypa c = new ypa(-1, -1);
    public final int a;
    public final int b;

    static {
        new ypa(0, 0);
        String str = pjf.a;
    }

    public ypa(int i, int i2) {
        a7i.f((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof ypa) {
            ypa ypaVar = (ypa) obj;
            if (this.a == ypaVar.a && this.b == ypaVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        return this.b ^ ((i << 16) | (i >>> 16));
    }

    public final String toString() {
        return this.a + "x" + this.b;
    }
}
