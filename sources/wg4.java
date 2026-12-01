// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wg4 extends gh4 {
    public final /* synthetic */ xg4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg4(xg4 xg4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = xg4Var;
    }

    @Override // gh4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        yg4 yg4Var = this.F.d;
        yg4Var.Q1.remove(tL_exportedChatlistInvite);
        yg4Var.W0();
        yg4Var.X0(true);
    }

    @Override // gh4
    public final void c() {
        ix5 I = ix5.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, ve6.M0(2131751719, null), new Runnable(this) { // from class: vg4
            public final /* synthetic */ wg4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                wg4 wg4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = wg4Var.y;
                        if (str != null && gl.g(str)) {
                            new p31(wg4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        wg4Var.d();
                        break;
                    default:
                        wg4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, ve6.M0(2131750425, null), new Runnable(this) { // from class: vg4
            public final /* synthetic */ wg4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                wg4 wg4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = wg4Var.y;
                        if (str != null && gl.g(str)) {
                            new p31(wg4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        wg4Var.d();
                        break;
                    default:
                        wg4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, ve6.M0(2131751491, null), new Runnable(this) { // from class: vg4
            public final /* synthetic */ wg4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                wg4 wg4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = wg4Var.y;
                        if (str != null && gl.g(str)) {
                            new p31(wg4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        wg4Var.d();
                        break;
                    default:
                        wg4Var.a();
                        break;
                }
            }
        }, true);
        if (ve6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
