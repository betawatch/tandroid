// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x2a extends g2 {
    public static final /* synthetic */ be3 n;
    public static final /* synthetic */ be3 r;
    public static final /* synthetic */ be3 s;
    public static final /* synthetic */ be3 w;
    public long e;
    public long[] f;
    public int h;

    static {
        nc4 nc4Var = new nc4(x2a.class, "SampleSizeBox.java");
        n = nc4Var.e(nc4Var.d("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        nc4Var.e(nc4Var.d("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "void"));
        nc4Var.e(nc4Var.d("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "long"));
        r = nc4Var.e(nc4Var.d("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "long"));
        nc4Var.e(nc4Var.d("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "[J"));
        s = nc4Var.e(nc4Var.d("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "void"));
        w = nc4Var.e(nc4Var.d("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        this.e = ysh.g(byteBuffer);
        int a = zxg.a(ysh.g(byteBuffer));
        this.h = a;
        if (this.e == 0) {
            this.f = new long[a];
            for (int i = 0; i < this.h; i++) {
                this.f[i] = ysh.g(byteBuffer);
            }
        }
    }

    @Override // g2, y1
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

    @Override // y1
    public final long getContentSize() {
        return (this.e == 0 ? this.f.length << 2 : 0) + 12;
    }

    public final String toString() {
        zia b = nc4.b(w, this, this);
        zl9.a().getClass();
        zl9.b(b);
        StringBuilder sb = new StringBuilder("SampleSizeBox[sampleSize=");
        oq1.q(nc4.b(n, this, this));
        sb.append(this.e);
        sb.append(";sampleCount=");
        oq1.q(nc4.b(r, this, this));
        return zt6.r(sb, this.e > 0 ? this.h : this.f.length, "]");
    }
}
