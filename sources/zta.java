// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zta extends o3 {
    public static final /* synthetic */ fj4 f;
    public static final /* synthetic */ fj4 h;
    public float e;

    static {
        ua4 ua4Var = new ua4(zta.class, "SoundMediaHeaderBox.java");
        f = ua4Var.e(ua4Var.d("getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "float"));
        h = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = uwe.e(byteBuffer);
        uwe.f(byteBuffer);
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        wwe.c(byteBuffer, this.e);
        wwe.d(0, byteBuffer);
    }

    public final String toString() {
        c5d b = ua4.b(h, this, this);
        jh9.a().getClass();
        jh9.b(b);
        StringBuilder sb = new StringBuilder("SoundMediaHeaderBox[balance=");
        cq1.r(ua4.b(f, this, this));
        sb.append(this.e);
        sb.append("]");
        return sb.toString();
    }
}
