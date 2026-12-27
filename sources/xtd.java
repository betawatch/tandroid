// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xtd implements ws7 {
    public final long a;

    public xtd(long j) {
        this.a = j;
    }

    @Override // ws7
    public final bx4 a() {
        return null;
    }

    @Override // ws7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && xtd.class == obj.getClass() && this.a == ((xtd) obj).a;
    }

    public final int hashCode() {
        return czg.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // ws7
    public final void b(d67 d67Var) {
    }
}
