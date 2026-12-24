// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class yza extends o3 {
    public static final /* synthetic */ gm3 f;
    public static final /* synthetic */ gm3 h;
    public float e;

    static {
        pb4 pb4Var = new pb4(yza.class, "SoundMediaHeaderBox.java");
        f = pb4Var.e(pb4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = q4f.e(byteBuffer);
        q4f.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        s4f.c(byteBuffer, this.e);
        s4f.d(0, byteBuffer);
    }

    public final String toString() {
        yja b = pb4.b(h, this, this);
        ym9.a().getClass();
        ym9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        xr1.s(pb4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
