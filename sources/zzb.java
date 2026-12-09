// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zzb implements vl7 {
    public final long a;

    public zzb(long j) {
        this.a = j;
    }

    @Override // vl7
    public final ur4 a() {
        return null;
    }

    @Override // vl7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zzb.class == obj.getClass() && this.a == ((zzb) obj).a;
    }

    public final int hashCode() {
        return i2f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // vl7
    public final void b(ez6 ez6Var) {
    }
}
