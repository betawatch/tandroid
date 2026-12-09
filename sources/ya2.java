// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb2 b;

    public /* synthetic */ ya2(eb2 eb2Var, byte b) {
        this.a = b;
        this.b = eb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eb2 eb2Var = this.b;
        switch (b) {
            case 0:
                eb2Var.l0();
                break;
            case 1:
                eb2Var.k0();
                break;
            case 2:
                eb2Var.b.dismiss();
                eb2Var.finishFragment();
                break;
            case 3:
                eb2Var.N.setChecked(eb2Var.x0.autotranslation);
                break;
            default:
                eb2Var.e.setImageDrawable(eb2Var.r);
                eb2Var.c0.o(R.drawable.msg_addphoto, kh6.M0(2131752170, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = eb2Var.D0;
                if (user != null) {
                    user.photo = null;
                    eb2Var.getMessagesController().j4(eb2Var.D0, true, false);
                }
                eb2Var.P0 = true;
                if (eb2Var.S0 == null) {
                    eb2Var.S0 = new ia9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
                }
                eb2Var.c0.e.setTranslationX(-bm.M(8.0f));
                eb2Var.c0.e.setAnimation(eb2Var.S0);
                break;
        }
    }
}
