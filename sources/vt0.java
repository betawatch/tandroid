// default package

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vt0(eu0 eu0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = eu0Var;
        this.e = twoStepVerificationActivity;
        this.f = activity;
        this.c = z;
        this.b = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ul.e3(new wt0((eu0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                break;
            case 1:
                ul.e3(new mg2((vg2) obj3, tLObject, this.b, this.c, (String) obj2, (uc) obj));
                break;
            case 2:
                j57 j57Var = (j57) obj3;
                j57Var.getClass();
                ul.e3(new wt0(j57Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (l57) obj));
                break;
            case 3:
                qh7 qh7Var = (qh7) obj3;
                qm6 qm6Var = (qm6) obj2;
                mh7 mh7Var = (mh7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        ul.e3(new od7(qh7Var, tL_channels_sendAsPeers2, (byte) 4));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                ul.e3(new yt0((Object) qh7Var, (Object) tL_channels_sendAsPeers, (Object) qm6Var, this.b, (Object) mh7Var, this.c, (byte) 4));
                break;
            case 4:
                ul.e3(new yt0((vdb) obj3, tL_error, this.c, this.b, (mkc) obj2, (nvb) obj));
                break;
            case 5:
                ul.e3(new yt0((l6c) obj3, tLObject, this.c, this.b, (HashSet) obj2, (q40) obj));
                break;
            default:
                ul.e3(new wt0((tcc) obj3, (pcc) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                break;
        }
    }

    public /* synthetic */ vt0(ug0 ug0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ug0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public /* synthetic */ vt0(vg2 vg2Var, long j, boolean z, String str, uc ucVar) {
        this.a = (byte) 1;
        this.d = vg2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = ucVar;
    }

    public /* synthetic */ vt0(qh7 qh7Var, qm6 qm6Var, long j, mh7 mh7Var, boolean z) {
        this.a = (byte) 3;
        this.d = qh7Var;
        this.e = qm6Var;
        this.b = j;
        this.f = mh7Var;
        this.c = z;
    }

    public /* synthetic */ vt0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
