// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vs9 extends g2 {
    public static final /* synthetic */ ya3 f;
    public static final /* synthetic */ ya3 h;
    public static final /* synthetic */ ya3 n;
    public List e;

    static {
        u84 u84Var = new u84(vs9.class, "SampleToChunkBox.java");
        f = u84Var.e(u84Var.d("getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.util.List"));
        h = u84Var.e(u84Var.d("setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "void"));
        n = u84Var.e(u84Var.d("toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "java.lang.String"));
        u84Var.e(u84Var.d("blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "[J"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = i7h.a(l1i.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new us9(l1i.g(byteBuffer), l1i.g(byteBuffer), l1i.g(byteBuffer)));
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (us9 us9Var : this.e) {
            byteBuffer.putInt((int) us9Var.a);
            byteBuffer.putInt((int) us9Var.b);
            byteBuffer.putInt((int) us9Var.c);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.e.size() * 12) + 8;
    }

    public final String toString() {
        m7g b = u84.b(n, this, this);
        uc9.a().getClass();
        uc9.b(b);
        return "SampleToChunkBox[entryCount=" + this.e.size() + "]";
    }
}
