// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yxa extends o3 {
    public static final /* synthetic */ yl4 f;
    public static final /* synthetic */ yl4 h;
    public float e;

    static {
        sb4 sb4Var = new sb4(yxa.class, "SoundMediaHeaderBox.java");
        f = sb4Var.e(sb4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = i1f.e(byteBuffer);
        i1f.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        j1f.c(byteBuffer, this.e);
        j1f.d(0, byteBuffer);
    }

    public final String toString() {
        aia b = sb4.b(h, this, this);
        cl9.a().getClass();
        cl9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        ds1.s(sb4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
