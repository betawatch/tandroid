// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xv2 extends g2 {
    public static final /* synthetic */ zo4 f;
    public List e;

    static {
        cg4 cg4Var = new cg4(xv2.class, "CompositionTimeToSample.java");
        cg4Var.e(cg4Var.d("getEntries", "com.coremedia.iso.boxes.CompositionTimeToSample", "", "", "java.util.List"));
        f = cg4Var.e(cg4Var.d("setEntries", "com.coremedia.iso.boxes.CompositionTimeToSample", "java.util.List", "entries", "void"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = g3g.a(ayg.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new wv2(g3g.a(ayg.g(byteBuffer)), byteBuffer.getInt()));
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (wv2 wv2Var : this.e) {
            byteBuffer.putInt(wv2Var.a);
            byteBuffer.putInt(wv2Var.b);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }
}
