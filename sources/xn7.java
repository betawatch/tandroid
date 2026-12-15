// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xn7 implements fm7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public xn7(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    @Override // fm7
    public final fs4 a() {
        return null;
    }

    @Override // fm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xn7.class == obj.getClass()) {
            xn7 xn7Var = (xn7) obj;
            if (this.a == xn7Var.a && this.b == xn7Var.b && this.c == xn7Var.c && this.d == xn7Var.d && this.e == xn7Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return t3f.b(this.e) + ((t3f.b(this.d) + ((t3f.b(this.c) + ((t3f.b(this.b) + ((t3f.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // fm7
    public final void b(nz6 nz6Var) {
    }
}
