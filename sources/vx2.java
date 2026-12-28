// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vx2 implements wx2 {
    public final ContentInfo a;

    public vx2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // wx2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // wx2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // wx2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // wx2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
