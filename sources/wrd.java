// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wrd extends ord {
    public final i69 a;

    public wrd(i69 i69Var) {
        this.a = i69Var;
    }

    @Override // ord
    public final Object a() {
        return this.a;
    }

    @Override // ord
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wrd) {
            return this.a.equals(((wrd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return bh4.y("Optional.of(", this.a.toString(), ")");
    }
}
