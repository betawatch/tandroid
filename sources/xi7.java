// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xi7 implements rg7 {
    public final int a;

    public xi7(int i) {
        d7i.e("Unsupported orientation", i == 0 || i == 90 || i == 180 || i == 270);
        this.a = i;
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xi7) && this.a == ((xi7) obj).a;
    }

    public final int hashCode() {
        return 527 + this.a;
    }

    public final String toString() {
        return "Orientation= " + this.a;
    }

    @Override // rg7
    public final void b(vu6 vu6Var) {
    }
}
