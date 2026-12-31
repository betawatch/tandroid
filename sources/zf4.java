// default package

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zf4 extends y1 {
    public static final /* synthetic */ lh3 d;
    public static final /* synthetic */ lh3 e;
    public String a;
    public long b;
    public LinkedList c;

    static {
        ma4 ma4Var = new ma4(zf4.class, "FileTypeBox.java");
        d = ma4Var.e(ma4Var.d("getMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.lang.String"));
        ma4Var.e(ma4Var.d("setMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "java.lang.String", "majorBrand", "void"));
        ma4Var.e(ma4Var.d("setMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "long", "minorVersion", "void"));
        e = ma4Var.e(ma4Var.d("getMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "", "", "long"));
        ma4Var.e(ma4Var.d("getCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.util.List"));
        ma4Var.e(ma4Var.d("setCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "java.util.List", "compatibleBrands", "void"));
    }

    @Override // y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        this.a = i1i.b(byteBuffer);
        this.b = i1i.g(byteBuffer);
        int remaining = byteBuffer.remaining() / 4;
        this.c = new LinkedList();
        for (int i = 0; i < remaining; i++) {
            this.c.add(i1i.b(byteBuffer));
        }
    }

    @Override // y1
    public final void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(ex5.e(this.a));
        byteBuffer.putInt((int) this.b);
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            byteBuffer.put(ex5.e((String) it.next()));
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.c.size() << 2) + 8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileTypeBox[majorBrand=");
        vp1.q(ma4.b(d, this, this));
        sb.append(this.a);
        sb.append(";minorVersion=");
        vp1.q(ma4.b(e, this, this));
        sb.append(this.b);
        for (String str : this.c) {
            sb.append(";compatibleBrand=");
            sb.append(str);
        }
        sb.append("]");
        return sb.toString();
    }
}
