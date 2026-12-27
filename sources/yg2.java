// default package

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yg2 extends zb2 {
    @Override // zb2, ac2, yn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // zb2, ac2, yn1, pw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // zb2, ac2, yn1
    public zg7 getCurrentPosition() {
        return null;
    }

    @Override // yn1
    public wd2 getItemType() {
        return wd2.I;
    }

    @Override // zb2, ac2, yn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // zb2, ac2, yn1, pw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // yn1
    public TextPaint getTextLayoutPaint() {
        int i;
        hh7 messageObject = getMessageObject();
        return (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) ? (TextPaint) Q("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // zb2
    public final r71 l0() {
        return new n68(this, getCurrentAccount(), getResourcesProvider());
    }
}
