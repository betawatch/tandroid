// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vf4 extends eg4 {
    public final /* synthetic */ wf4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf4(wf4 wf4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = wf4Var;
    }

    @Override // eg4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        xf4 xf4Var = this.F.d;
        xf4Var.U1.remove(tL_exportedChatlistInvite);
        xf4Var.c1();
        xf4Var.d1(true);
    }

    @Override // eg4
    public final void c() {
        gv5 I = gv5.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, sc6.M0(2131751719, null), new Runnable(this) { // from class: uf4
            public final /* synthetic */ vf4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                vf4 vf4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = vf4Var.y;
                        if (str != null && gl.g(str)) {
                            new e31(vf4Var.F.d.V1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        vf4Var.d();
                        break;
                    default:
                        vf4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, sc6.M0(2131750425, null), new Runnable(this) { // from class: uf4
            public final /* synthetic */ vf4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                vf4 vf4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = vf4Var.y;
                        if (str != null && gl.g(str)) {
                            new e31(vf4Var.F.d.V1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        vf4Var.d();
                        break;
                    default:
                        vf4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, sc6.M0(2131751491, null), new Runnable(this) { // from class: uf4
            public final /* synthetic */ vf4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                vf4 vf4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = vf4Var.y;
                        if (str != null && gl.g(str)) {
                            new e31(vf4Var.F.d.V1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        vf4Var.d();
                        break;
                    default:
                        vf4Var.a();
                        break;
                }
            }
        }, true);
        if (sc6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
