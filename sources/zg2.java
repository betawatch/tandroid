// default package

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zg2 extends ac2 {
    @Override // ac2, bc2, zn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ac2, bc2, zn1, rw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ac2, bc2, zn1
    public nh7 getCurrentPosition() {
        return null;
    }

    @Override // zn1
    public xd2 getItemType() {
        return xd2.I;
    }

    @Override // ac2, bc2, zn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ac2, bc2, zn1, rw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // zn1
    public TextPaint getTextLayoutPaint() {
        int i;
        vh7 messageObject = getMessageObject();
        return (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) ? (TextPaint) Q("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // ac2
    public final s71 l0() {
        return new b78(this, getCurrentAccount(), getResourcesProvider());
    }
}
