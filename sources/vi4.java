// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vi4 extends ej4 {
    public final /* synthetic */ wi4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi4(wi4 wi4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = wi4Var;
    }

    @Override // ej4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        xi4 xi4Var = this.F.d;
        xi4Var.Q1.remove(tL_exportedChatlistInvite);
        xi4Var.W0();
        xi4Var.X0(true);
    }

    @Override // ej4
    public final void c() {
        q06 I = q06.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, fi6.M0(2131751721, null), new Runnable(this) { // from class: ui4
            public final /* synthetic */ vi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                vi4 vi4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = vi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(vi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        vi4Var.d();
                        break;
                    default:
                        vi4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, fi6.M0(2131750423, null), new Runnable(this) { // from class: ui4
            public final /* synthetic */ vi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                vi4 vi4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = vi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(vi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        vi4Var.d();
                        break;
                    default:
                        vi4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, fi6.M0(2131751493, null), new Runnable(this) { // from class: ui4
            public final /* synthetic */ vi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                vi4 vi4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = vi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(vi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        vi4Var.d();
                        break;
                    default:
                        vi4Var.a();
                        break;
                }
            }
        }, true);
        if (fi6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
