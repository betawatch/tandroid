// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class x31 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ x31(int i, int i2, wq2 wq2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = wq2Var;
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
                y31 y31Var = (y31) obj2;
                af9 af9Var = (af9) obj;
                e R = LaunchActivity.R();
                long j = af9Var.g;
                int i3 = t9f.w0;
                if (j == 0) {
                    lsb lsbVar = (lsb) zz6.e0(i3).r.get(af9Var.f);
                    if (lsbVar != null) {
                        e = lsbVar.activate_animation;
                    }
                } else {
                    e = cn.e(i3, j);
                }
                if (e != null && R != null) {
                    v41.b0(R).y(y31Var.a.h, e, z ? new mu(i2, i, R, b2) : null).k(true);
                    break;
                }
                break;
            case 1:
                yv1 yv1Var = (yv1) obj2;
                ne9 ne9Var = (ne9) obj;
                m8 m8Var = yv1Var.p9;
                if (m8Var != null && yv1Var.fragmentView != null && !m8Var.isShowing()) {
                    Activity parentActivity = yv1Var.getParentActivity();
                    Typeface typeface = nm.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        yv1Var.p9.showAtLocation(yv1Var.E0, 51, i2, i);
                        yv1Var.x8(yv1Var.p9);
                        if (z && ne9Var != null) {
                            ne9Var.p(true);
                        }
                        nm.i3(new so1(yv1Var, (byte) 17), 420L);
                        break;
                    }
                }
                break;
            case 2:
                final String str = (String) obj2;
                final wq2 wq2Var = (wq2) obj;
                m9e m9eVar = new m9e();
                m9eVar.slug = str;
                final int i4 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                final int i5 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(m9eVar, new RequestDelegate() { // from class: l38
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        nm.h3(new kfa(tLObject, i4, z2, i5, str, wq2Var));
                    }
                });
                break;
            default:
                oha ohaVar = (oha) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                ohaVar.getMediaDataController().y0(message.dialog_id);
                ohaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                ohaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                ohaVar.c0(i2);
                ohaVar.h0(i2, z);
                break;
        }
    }

    public /* synthetic */ x31(y31 y31Var, af9 af9Var, boolean z, int i, int i2) {
        this.e = y31Var;
        this.f = af9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ x31(yv1 yv1Var, int i, int i2, boolean z, ne9 ne9Var) {
        this.e = yv1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = ne9Var;
    }

    public /* synthetic */ x31(oha ohaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = ohaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
