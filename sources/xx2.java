// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
