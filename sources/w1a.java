// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class w1a extends h2 {
    public static final /* synthetic */ xl4 n;
    public static final /* synthetic */ xl4 r;
    public static final /* synthetic */ xl4 s;
    public static final /* synthetic */ xl4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        rb4 rb4Var = new rb4(w1a.class, "SampleSizeBox.java");
        n = rb4Var.e(rb4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        rb4Var.e(rb4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        rb4Var.e(rb4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = rb4Var.e(rb4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        rb4Var.e(rb4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = rb4Var.e(rb4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = rb4Var.e(rb4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = g1f.g(byteBuffer);
        int a = n6e.a(g1f.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = g1f.g(byteBuffer);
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
        zha b = rb4.b(w, this, this);
        bl9.a().getClass();
        bl9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        ds1.s(rb4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        ds1.s(rb4.b(r, this, this));
        return d37.p(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
