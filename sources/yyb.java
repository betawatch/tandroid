// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yyb implements jk7 {
    public final long a;

    public yyb(long j) {
        this.a = j;
    }

    @Override // jk7
    public final mr4 a() {
        return null;
    }

    @Override // jk7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && yyb.class == obj.getClass() && this.a == ((yyb) obj).a;
    }

    public final int hashCode() {
        return h1f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // jk7
    public final void b(tx6 tx6Var) {
    }
}
