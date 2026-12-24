// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wi4 extends ej4 {
    public final /* synthetic */ xi4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi4(xi4 xi4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = xi4Var;
    }

    @Override // ej4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        yi4 yi4Var = this.F.d;
        yi4Var.Q1.remove(tL_exportedChatlistInvite);
        yi4Var.X0();
        yi4Var.Y0(true);
    }

    @Override // ej4
    public final void c() {
        g16 I = g16.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, wi6.M0(2131751718, null), new Runnable(this) { // from class: vi4
            public final /* synthetic */ wi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                wi4 wi4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = wi4Var.y;
                        if (str != null && bm.g(str)) {
                            new j41(wi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        wi4Var.d();
                        break;
                    default:
                        wi4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, wi6.M0(2131750386, null), new Runnable(this) { // from class: vi4
            public final /* synthetic */ wi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                wi4 wi4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = wi4Var.y;
                        if (str != null && bm.g(str)) {
                            new j41(wi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        wi4Var.d();
                        break;
                    default:
                        wi4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, wi6.M0(2131751490, null), new Runnable(this) { // from class: vi4
            public final /* synthetic */ wi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                wi4 wi4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = wi4Var.y;
                        if (str != null && bm.g(str)) {
                            new j41(wi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        wi4Var.d();
                        break;
                    default:
                        wi4Var.a();
                        break;
                }
            }
        }, true);
        if (wi6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
