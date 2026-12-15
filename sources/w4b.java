// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w4b {
    public final float a;
    public final xub b;
    public final xub c;

    public w4b(float f, String str, CharSequence charSequence) {
        this.b = new xub(str, 12.0f, null);
        this.c = new xub(charSequence, 12.0f, bm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
