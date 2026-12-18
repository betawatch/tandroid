// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vz2 implements wz2 {
    public final ContentInfo a;

    public vz2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // wz2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // wz2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // wz2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // wz2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
