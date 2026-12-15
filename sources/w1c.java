// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class w1c implements lm7 {
    public final long a;

    public w1c(long j) {
        this.a = j;
    }

    @Override // lm7
    public final is4 a() {
        return null;
    }

    @Override // lm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && w1c.class == obj.getClass() && this.a == ((w1c) obj).a;
    }

    public final int hashCode() {
        return h4f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // lm7
    public final void b(tz6 tz6Var) {
    }
}
