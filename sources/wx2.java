// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
