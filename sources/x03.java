// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x03 implements y03 {
    public final ContentInfo a;

    public x03(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // y03
    public final int a() {
        return this.a.getFlags();
    }

    @Override // y03
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // y03
    public final ContentInfo e() {
        return this.a;
    }

    @Override // y03
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
