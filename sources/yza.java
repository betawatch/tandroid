// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
