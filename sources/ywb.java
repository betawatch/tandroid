// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ywb extends h2 {
    public static final /* synthetic */ li4 f;
    public static final /* synthetic */ li4 h;
    public List e;

    static {
        aa4 aa4Var = new aa4(ywb.class, "TimeToSampleBox.java");
        aa4Var.e(aa4Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = aa4Var.e(aa4Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = f1e.a(xve.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new xwb(xve.g(byteBuffer), xve.g(byteBuffer)));
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (xwb xwbVar : this.e) {
            byteBuffer.putInt((int) xwbVar.a);
            byteBuffer.putInt((int) xwbVar.b);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        e4d b = aa4.b(h, this, this);
        ug9.a().getClass();
        ug9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
