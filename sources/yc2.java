// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yc2 extends hb2 {
    @Override // hb2, ib2, hn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // hb2, ib2, hn1, tv5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // hb2, ib2, hn1
    public mg7 getCurrentPosition() {
        return null;
    }

    @Override // hn1
    public ed2 getItemType() {
        return ed2.H;
    }

    @Override // hb2, ib2, hn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // hb2, ib2, hn1, tv5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // hb2
    public final y61 l0() {
        return new k45(this, getCurrentAccount(), getResourcesProvider());
    }
}
