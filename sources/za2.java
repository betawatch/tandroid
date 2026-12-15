// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class za2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fb2 b;

    public /* synthetic */ za2(fb2 fb2Var, byte b) {
        this.a = b;
        this.b = fb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fb2 fb2Var = this.b;
        switch (b) {
            case 0:
                fb2Var.m0();
                break;
            case 1:
                fb2Var.l0();
                break;
            case 2:
                fb2Var.b.dismiss();
                fb2Var.finishFragment();
                break;
            case 3:
                fb2Var.N.setChecked(fb2Var.x0.autotranslation);
                break;
            default:
                fb2Var.e.setImageDrawable(fb2Var.r);
                fb2Var.c0.o(R.drawable.msg_addphoto, ki6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = fb2Var.D0;
                if (user != null) {
                    user.photo = null;
                    fb2Var.getMessagesController().j4(fb2Var.D0, true, false);
                }
                fb2Var.P0 = true;
                if (fb2Var.S0 == null) {
                    fb2Var.S0 = new gb9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
                }
                fb2Var.c0.e.setTranslationX(-bm.M(8.0f));
                fb2Var.c0.e.setAnimation(fb2Var.S0);
                break;
        }
    }
}
