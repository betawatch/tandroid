// default package

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yk4 extends y1 {
    public static final /* synthetic */ br4 d;
    public static final /* synthetic */ br4 e;
    public String a;
    public long b;
    public LinkedList c;

    static {
        ff4 ff4Var = new ff4(yk4.class, "FileTypeBox.java");
        d = ff4Var.e(ff4Var.d("getMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.lang.String"));
        ff4Var.e(ff4Var.d("setMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "java.lang.String", "majorBrand", "void"));
        ff4Var.e(ff4Var.d("setMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "long", "minorVersion", "void"));
        e = ff4Var.e(ff4Var.d("getMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "", "", "long"));
        ff4Var.e(ff4Var.d("getCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "", "", "java.util.List"));
        ff4Var.e(ff4Var.d("setCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "java.util.List", "compatibleBrands", "void"));
    }

    @Override // y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        this.a = dcf.b(byteBuffer);
        this.b = dcf.g(byteBuffer);
        int remaining = byteBuffer.remaining() / 4;
        this.c = new LinkedList();
        for (int i = 0; i < remaining; i++) {
            this.c.add(dcf.b(byteBuffer));
        }
    }

    @Override // y1
    public final void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(h56.d(this.a));
        byteBuffer.putInt((int) this.b);
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            byteBuffer.put(h56.d((String) it.next()));
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.c.size() << 2) + 8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileTypeBox[majorBrand=");
        fr1.q(ff4.b(d, this, this));
        sb.append(this.a);
        sb.append(";minorVersion=");
        fr1.q(ff4.b(e, this, this));
        sb.append(this.b);
        for (String str : this.c) {
            sb.append(";compatibleBrand=");
            sb.append(str);
        }
        sb.append("]");
        return sb.toString();
    }
}
