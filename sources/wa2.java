// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb2 b;

    public /* synthetic */ wa2(cb2 cb2Var, byte b) {
        this.a = b;
        this.b = cb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cb2 cb2Var = this.b;
        switch (b) {
            case 0:
                cb2Var.m0();
                break;
            case 1:
                cb2Var.l0();
                break;
            case 2:
                cb2Var.b.dismiss();
                cb2Var.finishFragment();
                break;
            case 3:
                cb2Var.N.setChecked(cb2Var.x0.autotranslation);
                break;
            default:
                cb2Var.e.setImageDrawable(cb2Var.r);
                cb2Var.c0.o(R.drawable.msg_addphoto, jh6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = cb2Var.D0;
                if (user != null) {
                    user.photo = null;
                    cb2Var.getMessagesController().j4(cb2Var.D0, true, false);
                }
                cb2Var.P0 = true;
                if (cb2Var.S0 == null) {
                    cb2Var.S0 = new z99(R.raw.camera_outline, am.M(50.0f), am.M(50.0f), false, null);
                }
                cb2Var.c0.e.setTranslationX(-am.M(8.0f));
                cb2Var.c0.e.setAnimation(cb2Var.S0);
                break;
        }
    }
}
