// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yza {
    public final float a;
    public final upb b;
    public final upb c;

    public yza(float f, String str, CharSequence charSequence) {
        this.b = new upb(str, 12.0f, null);
        this.c = new upb(charSequence, 12.0f, gl.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
