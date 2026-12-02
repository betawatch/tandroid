// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
