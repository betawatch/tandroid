// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yi4 extends hj4 {
    public final /* synthetic */ zi4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi4(zi4 zi4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = zi4Var;
    }

    @Override // hj4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        aj4 aj4Var = this.F.d;
        aj4Var.Q1.remove(tL_exportedChatlistInvite);
        aj4Var.W0();
        aj4Var.X0(true);
    }

    @Override // hj4
    public final void c() {
        v06 I = v06.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, ki6.M0(2131751721, null), new Runnable(this) { // from class: xi4
            public final /* synthetic */ yi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                yi4 yi4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = yi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(yi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        yi4Var.d();
                        break;
                    default:
                        yi4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, ki6.M0(2131750423, null), new Runnable(this) { // from class: xi4
            public final /* synthetic */ yi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                yi4 yi4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = yi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(yi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        yi4Var.d();
                        break;
                    default:
                        yi4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, ki6.M0(2131751493, null), new Runnable(this) { // from class: xi4
            public final /* synthetic */ yi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                yi4 yi4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = yi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(yi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        yi4Var.d();
                        break;
                    default:
                        yi4Var.a();
                        break;
                }
            }
        }, true);
        if (ki6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
