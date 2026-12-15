// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wqb extends h2 {
    public static final /* synthetic */ yl4 f;
    public static final /* synthetic */ yl4 h;
    public long[] e;

    static {
        sb4 sb4Var = new sb4(wqb.class, "SyncSampleBox.java");
        sb4Var.e(sb4Var.d("getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "[J"));
        f = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "java.lang.String"));
        h = sb4Var.e(sb4Var.d("setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "void"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = r6e.a(k1f.g(byteBuffer));
        this.e = new long[a];
        for (int i = 0; i < a; i++) {
            this.e[i] = k1f.g(byteBuffer);
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.length);
        for (long j : this.e) {
            byteBuffer.putInt((int) j);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.length << 2) + 8;
    }

    public final String toString() {
        cia b = sb4.b(f, this, this);
        el9.a().getClass();
        el9.b(b);
        return ss9.k(new StringBuilder("SyncSampleBox[entryCount="), this.e.length, "]");
    }
}
