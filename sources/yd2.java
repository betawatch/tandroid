// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yd2 extends gc2 {
    @Override // gc2, hc2, do1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // gc2, hc2, do1, ww5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // gc2, hc2, do1
    public ih7 getCurrentPosition() {
        return null;
    }

    @Override // do1
    public ee2 getItemType() {
        return ee2.H;
    }

    @Override // gc2, hc2, do1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // gc2, hc2, do1, ww5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // gc2
    public final w71 k0() {
        return new m55(this, getCurrentAccount(), getResourcesProvider());
    }
}
