// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xza {
    public final float a;
    public final spb b;
    public final spb c;

    public xza(float f, String str, CharSequence charSequence) {
        this.b = new spb(str, 12.0f, null);
        this.c = new spb(charSequence, 12.0f, gl.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
