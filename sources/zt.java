// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zt extends na {
    public final String c;
    public final byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public zt(int i, int i2, String str) {
        super(i, false);
        this.d = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zt.class != obj.getClass()) {
            return false;
        }
        zt ztVar = (zt) obj;
        return this.d == ztVar.d && this.c.equals(ztVar.c);
    }
}
