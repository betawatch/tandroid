// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wv9 extends h2 {
    public static final /* synthetic */ tk3 f;
    public static final /* synthetic */ tk3 h;
    public static final /* synthetic */ tk3 n;
    public List e;

    static {
        x94 x94Var = new x94(wv9.class, "SampleToChunkBox.java");
        f = x94Var.e(x94Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = x94Var.e(x94Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = x94Var.e(x94Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        x94Var.e(x94Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override // h2, z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = syd.a(jte.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new vv9(jte.g(byteBuffer), jte.g(byteBuffer), jte.g(byteBuffer)));
        }
    }

    @Override // h2, z1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (vv9 vv9Var : this.e) {
            byteBuffer.putInt((int) vv9Var.a);
            byteBuffer.putInt((int) vv9Var.b);
            byteBuffer.putInt((int) vv9Var.c);
        }
    }

    @Override // z1
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        t1d b = x94.b(n, this, this);
        te9.a().getClass();
        te9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
