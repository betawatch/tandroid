// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w31 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ w31(int i, int i2, vq2 vq2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = vq2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document e;
        byte b = this.a;
        byte b2 = 22;
        boolean z = this.d;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        byte b3 = 1;
        switch (b) {
            case 0:
                x31 x31Var = (x31) obj2;
                id9 id9Var = (id9) obj;
                e R = LaunchActivity.R();
                long j = id9Var.g;
                int i3 = b6f.w0;
                if (j == 0) {
                    dqb dqbVar = (dqb) sy6.e0(i3).r.get(id9Var.f);
                    if (dqbVar != null) {
                        e = dqbVar.activate_animation;
                    }
                } else {
                    e = cn.e(i3, j);
                }
                if (e != null && R != null) {
                    u41.b0(R).y(x31Var.a.h, e, z ? new mu(i2, i, R, b3) : null).k(true);
                    break;
                }
                break;
            case 1:
                yv1 yv1Var = (yv1) obj2;
                vc9 vc9Var = (vc9) obj;
                m8 m8Var = yv1Var.p9;
                if (m8Var != null && yv1Var.fragmentView != null && !m8Var.isShowing()) {
                    Activity parentActivity = yv1Var.getParentActivity();
                    Typeface typeface = nm.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        yv1Var.p9.showAtLocation(yv1Var.E0, 51, i2, i);
                        yv1Var.x8(yv1Var.p9);
                        if (z && vc9Var != null) {
                            vc9Var.p(true);
                        }
                        nm.i3(new qo1(yv1Var, b2), 420L);
                        break;
                    }
                }
                break;
            case 2:
                final String str = (String) obj2;
                final vq2 vq2Var = (vq2) obj;
                p6e p6eVar = new p6e();
                p6eVar.slug = str;
                final int i4 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                final int i5 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(p6eVar, new RequestDelegate() { // from class: t18
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        nm.h3(new rda(tLObject, i4, z2, i5, str, vq2Var));
                    }
                });
                break;
            default:
                vfa vfaVar = (vfa) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                vfaVar.getMediaDataController().y0(message.dialog_id);
                vfaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                vfaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                vfaVar.c0(i2);
                vfaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ w31(x31 x31Var, id9 id9Var, boolean z, int i, int i2) {
        this.e = x31Var;
        this.f = id9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ w31(yv1 yv1Var, int i, int i2, boolean z, vc9 vc9Var) {
        this.e = yv1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = vc9Var;
    }

    public /* synthetic */ w31(vfa vfaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = vfaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
