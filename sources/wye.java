// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wye extends g2 {
    public static final /* synthetic */ ya3 f;
    public static final /* synthetic */ ya3 h;
    public List e;

    static {
        u84 u84Var = new u84(wye.class, "TimeToSampleBox.java");
        u84Var.e(u84Var.d("getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.util.List"));
        f = u84Var.e(u84Var.d("setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "void"));
        h = u84Var.e(u84Var.d("toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "java.lang.String"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        int a = i7h.a(l1i.g(byteBuffer));
        this.e = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.e.add(new vye(l1i.g(byteBuffer), l1i.g(byteBuffer)));
        }
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        byteBuffer.putInt(this.e.size());
        for (vye vyeVar : this.e) {
            byteBuffer.putInt((int) vyeVar.a);
            byteBuffer.putInt((int) vyeVar.b);
        }
    }

    @Override // y1
    public final long getContentSize() {
        return (this.e.size() << 3) + 8;
    }

    public final String toString() {
        m7g b = u84.b(h, this, this);
        uc9.a().getClass();
        uc9.b(b);
        return "TimeToSampleBox[entryCount=" + this.e.size() + "]";
    }
}
