// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wb2 extends b82 {
    @Override // pl1
    public final void a0(n57 n57Var, boolean z) {
        super.a0(n57Var, z || (n57Var != null && n57Var.D == 21));
    }

    @Override // b82, c82, pl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // b82, c82, pl1, am5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // b82, c82, pl1
    public f57 getCurrentPosition() {
        return null;
    }

    @Override // pl1
    public s92 getItemType() {
        return s92.J;
    }

    @Override // b82, c82, pl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // b82, c82, pl1, am5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // b82
    public final x51 k0() {
        return new tp7(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override // b82, c82, pl1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        n57 messageObject = getMessageObject();
        if (messageObject == null || messageObject.D != 21) {
            return;
        }
        super.a0(messageObject, true);
    }
}
