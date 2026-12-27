// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd2 b;

    public /* synthetic */ vc2(cd2 cd2Var, byte b) {
        this.a = b;
        this.b = cd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cd2 cd2Var = this.b;
        switch (b) {
            case 0:
                cd2Var.t0();
                break;
            case 1:
                cd2Var.b.dismiss();
                cd2Var.finishFragment();
                break;
            case 2:
                cd2Var.s0();
                break;
            case 3:
                cd2Var.e.setImageDrawable(cd2Var.r);
                cd2Var.g0.o(R.drawable.msg_addphoto, qo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = cd2Var.H0;
                if (user != null) {
                    user.photo = null;
                    cd2Var.getMessagesController().p4(cd2Var.H0, true, false);
                }
                cd2Var.T0 = true;
                if (cd2Var.W0 == null) {
                    cd2Var.W0 = new qj9(R.raw.camera_outline, an.M(50.0f), an.M(50.0f), false, null);
                }
                cd2Var.g0.e.setTranslationX(-an.M(8.0f));
                cd2Var.g0.e.setAnimation(cd2Var.W0);
                break;
            default:
                cd2Var.R.setChecked(cd2Var.B0.autotranslation);
                break;
        }
    }
}
