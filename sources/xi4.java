// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xi4 extends gj4 {
    public final /* synthetic */ yi4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi4(yi4 yi4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = yi4Var;
    }

    @Override // gj4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        zi4 zi4Var = this.F.d;
        zi4Var.Q1.remove(tL_exportedChatlistInvite);
        zi4Var.W0();
        zi4Var.X0(true);
    }

    @Override // gj4
    public final void c() {
        s06 I = s06.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, hi6.M0(2131751721, null), new Runnable(this) { // from class: wi4
            public final /* synthetic */ xi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                xi4 xi4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = xi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(xi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        xi4Var.d();
                        break;
                    default:
                        xi4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, hi6.M0(2131750423, null), new Runnable(this) { // from class: wi4
            public final /* synthetic */ xi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                xi4 xi4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = xi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(xi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        xi4Var.d();
                        break;
                    default:
                        xi4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, hi6.M0(2131751493, null), new Runnable(this) { // from class: wi4
            public final /* synthetic */ xi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                xi4 xi4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = xi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(xi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        xi4Var.d();
                        break;
                    default:
                        xi4Var.a();
                        break;
                }
            }
        }, true);
        if (hi6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
