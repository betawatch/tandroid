// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wr9 implements xw3, yr9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr9 b;

    public /* synthetic */ wr9(lr9 lr9Var, byte b) {
        this.a = b;
        this.b = lr9Var;
    }

    @Override // xw3
    public final void a(String str) {
        byte b = this.a;
        lr9 lr9Var = this.b;
        switch (b) {
            case 0:
                if (!TextUtils.isEmpty(str)) {
                    TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                    tL_inlineButtonTypeUrl.url = str;
                    lr9Var.a(tL_inlineButtonTypeUrl);
                    break;
                }
                break;
            default:
                if (!TextUtils.isEmpty(str)) {
                    TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                    tL_inlineButtonTypeCopy.copy_text = str;
                    lr9Var.a(tL_inlineButtonTypeCopy);
                    break;
                }
                break;
        }
    }

    @Override // yr9, org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
        tL_inlineButtonTypeUserProfile.user_id = j;
        this.b.a(tL_inlineButtonTypeUserProfile);
    }
}
