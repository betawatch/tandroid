// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wx2 implements xx2 {
    public final ContentInfo a;

    public wx2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // xx2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // xx2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // xx2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // xx2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
