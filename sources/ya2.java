// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                eb2Var.b.dismiss();
                eb2Var.finishFragment();
                break;
            case 2:
                eb2Var.k0();
                break;
            case 3:
                eb2Var.e.setImageDrawable(eb2Var.r);
                eb2Var.d0.o(R.drawable.msg_addphoto, wi6.M0(2131752168, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = eb2Var.E0;
                if (user != null) {
                    user.photo = null;
                    eb2Var.getMessagesController().l4(eb2Var.E0, true, false);
                }
                eb2Var.Q0 = true;
                if (eb2Var.T0 == null) {
                    eb2Var.T0 = new cd9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
                }
                eb2Var.d0.e.setTranslationX(-bm.M(8.0f));
                eb2Var.d0.e.setAnimation(eb2Var.T0);
                break;
            default:
                eb2Var.O.setChecked(eb2Var.y0.autotranslation);
                break;
        }
    }
}
