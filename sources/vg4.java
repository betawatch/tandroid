// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vg4 extends fh4 {
    public final /* synthetic */ wg4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg4(wg4 wg4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = wg4Var;
    }

    @Override // fh4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        xg4 xg4Var = this.F.d;
        xg4Var.Q1.remove(tL_exportedChatlistInvite);
        xg4Var.W0();
        xg4Var.X0(true);
    }

    @Override // fh4
    public final void c() {
        hx5 I = hx5.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, ue6.M0(2131751719, null), new Runnable(this) { // from class: ug4
            public final /* synthetic */ vg4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                vg4 vg4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = vg4Var.y;
                        if (str != null && gl.g(str)) {
                            new p31(vg4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        vg4Var.d();
                        break;
                    default:
                        vg4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, ue6.M0(2131750425, null), new Runnable(this) { // from class: ug4
            public final /* synthetic */ vg4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                vg4 vg4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = vg4Var.y;
                        if (str != null && gl.g(str)) {
                            new p31(vg4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        vg4Var.d();
                        break;
                    default:
                        vg4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, ue6.M0(2131751491, null), new Runnable(this) { // from class: ug4
            public final /* synthetic */ vg4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                vg4 vg4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = vg4Var.y;
                        if (str != null && gl.g(str)) {
                            new p31(vg4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        vg4Var.d();
                        break;
                    default:
                        vg4Var.a();
                        break;
                }
            }
        }, true);
        if (ue6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
