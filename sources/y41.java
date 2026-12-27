// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y41 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ y41(int i, int i2, jt2 jt2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = jt2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document e;
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        byte b2 = 1;
        switch (b) {
            case 0:
                z41 z41Var = (z41) obj2;
                kl9 kl9Var = (kl9) obj;
                e R = LaunchActivity.R();
                long j = kl9Var.g;
                int i3 = aee.w0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(i3).r.get(kl9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = pn.e(i3, j);
                }
                if (e != null && R != null) {
                    w51.b0(R).y(z41Var.a.h, e, z ? new av(i2, i, R, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                qx1 qx1Var = (qx1) obj2;
                wk9 wk9Var = (wk9) obj;
                o8 o8Var = qx1Var.p9;
                if (o8Var != null && qx1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = qx1Var.getParentActivity();
                    Typeface typeface = an.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        qx1Var.p9.showAtLocation(qx1Var.E0, 51, i2, i);
                        qx1Var.x8(qx1Var.p9);
                        if (z && wk9Var != null) {
                            wk9Var.p(true);
                        }
                        an.i3(new aq1(qx1Var, (byte) 23), 420L);
                        break;
                    }
                }
                break;
            case 2:
                final String str = (String) obj2;
                final jt2 jt2Var = (jt2) obj;
                hdd hddVar = new hdd();
                hddVar.slug = str;
                final int i4 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                final int i5 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(hddVar, new RequestDelegate() { // from class: f88
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        an.h3(new tma(tLObject, i4, z2, i5, str, jt2Var));
                    }
                });
                break;
            default:
                xoa xoaVar = (xoa) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                xoaVar.getMediaDataController().y0(message.dialog_id);
                xoaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                xoaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                xoaVar.c0(i2);
                xoaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ y41(z41 z41Var, kl9 kl9Var, boolean z, int i, int i2) {
        this.e = z41Var;
        this.f = kl9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ y41(qx1 qx1Var, int i, int i2, boolean z, wk9 wk9Var) {
        this.e = qx1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = wk9Var;
    }

    public /* synthetic */ y41(xoa xoaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = xoaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
