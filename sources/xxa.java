// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xxa extends o3 {
    public static final /* synthetic */ xl4 f;
    public static final /* synthetic */ xl4 h;
    public float e;

    static {
        rb4 rb4Var = new rb4(xxa.class, "SoundMediaHeaderBox.java");
        f = rb4Var.e(rb4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = rb4Var.e(rb4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = g1f.e(byteBuffer);
        g1f.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        h1f.c(byteBuffer, this.e);
        h1f.d(0, byteBuffer);
    }

    public final String toString() {
        zha b = rb4.b(h, this, this);
        bl9.a().getClass();
        bl9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        ds1.s(rb4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
