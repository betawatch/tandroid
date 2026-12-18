// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xyb extends g2 {
    public static final /* synthetic */ br4 f;
    public static final /* synthetic */ br4 h;
    public long[] e;

    static {
        ff4 ff4Var = new ff4(xyb.class, "SyncSampleBox.java");
        ff4Var.e(ff4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = ff4Var.e(ff4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = ff4Var.e(ff4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = jhe.a(dcf.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = dcf.g(byteBuffer);
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.length);
        for (long j : this.e) {
            byteBuffer.putInt((int) j);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.e.length << 2) + 8;
    }

    public final String toString() {
        zpa b = ff4.b(f, this, this);
        as9.a().getClass();
        as9.b(b);
        return cyb.h(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
