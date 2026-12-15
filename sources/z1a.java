// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z1a extends h2 {
    public static final /* synthetic */ yl4 n;
    public static final /* synthetic */ yl4 r;
    public static final /* synthetic */ yl4 s;
    public static final /* synthetic */ yl4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        sb4 sb4Var = new sb4(z1a.class, "SampleSizeBox.java");
        n = sb4Var.e(sb4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        sb4Var.e(sb4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        sb4Var.e(sb4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = sb4Var.e(sb4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        sb4Var.e(sb4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = sb4Var.e(sb4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = k1f.g(byteBuffer);
        int a = r6e.a(k1f.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = k1f.g(byteBuffer);
            }
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt((int) this.e);
        if (this.e != 0) {
            byteBuffer.putInt(this.h);
            return;
        }
        byteBuffer.putInt(this.f.length);
        long[] jArr = this.f;
        for (long j : jArr) {
            byteBuffer.putInt((int) j);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e == 0 ? this.f.length << 2 : 0) + 12;
    }

    public final String toString() {
        cia b = sb4.b(w, this, this);
        el9.a().getClass();
        el9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        ds1.s(sb4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        ds1.s(sb4.b(r, this, this));
        return g37.p(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
