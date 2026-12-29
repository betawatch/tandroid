// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xx2 implements yx2 {
    public final ContentInfo a;

    public xx2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // yx2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // yx2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // yx2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // yx2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
