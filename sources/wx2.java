// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
