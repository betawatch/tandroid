// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class w0a extends h2 {
    public static final /* synthetic */ so4 n;
    public static final /* synthetic */ so4 r;
    public static final /* synthetic */ so4 s;
    public static final /* synthetic */ so4 w;
    public long e;
    public long[] f;
    public int h;

    static {
        cb4 cb4Var = new cb4(w0a.class, "SampleSizeBox.java");
        n = cb4Var.e(cb4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        cb4Var.e(cb4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        cb4Var.e(cb4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = cb4Var.e(cb4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        cb4Var.e(cb4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = cb4Var.e(cb4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = cb4Var.e(cb4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = lze.g(byteBuffer);
        int a = s4e.a(lze.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = lze.g(byteBuffer);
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
        uga b = cb4.b(w, this, this);
        gk9.a().getClass();
        gk9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        nq1.s(cb4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        nq1.s(cb4.b(r, this, this));
        return j07.p(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
