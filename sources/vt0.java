// default package

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vt0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vt0(du0 du0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = du0Var;
        this.e = twoStepVerificationActivity;
        this.f = activity;
        this.c = z;
        this.b = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                pm.h3(new wt0((du0) obj3, bvbVar, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                break;
            case 1:
                pm.h3(new je2((le2) obj3, tLObject, this.b, this.c, (String) obj2, (ud) obj));
                break;
            case 2:
                b27 b27Var = (b27) obj3;
                b27Var.getClass();
                pm.h3(new wt0(b27Var, bvbVar, tLObject, (inb) obj2, this.c, this.b, (d27) obj));
                break;
            case 3:
                rd7 rd7Var = (rd7) obj3;
                xj6 xj6Var = (xj6) obj2;
                nd7 nd7Var = (nd7) obj;
                ohd ohdVar = null;
                if (tLObject != null) {
                    ohd ohdVar2 = (ohd) tLObject;
                    if (!ohdVar2.peers.isEmpty()) {
                        pm.h3(new tz6(rd7Var, ohdVar2, (byte) 22));
                        ohdVar = ohdVar2;
                    }
                }
                pm.h3(new yt0((Object) rd7Var, (Object) ohdVar, (Object) xj6Var, this.b, (Object) nd7Var, this.c, (byte) 4));
                break;
            case 4:
                pm.h3(new yt0((o3b) obj3, bvbVar, this.c, this.b, (xjf) obj2, (ave) obj));
                break;
            case 5:
                pm.h3(new yt0((t5f) obj3, tLObject, this.c, this.b, (HashSet) obj2, (j50) obj));
                break;
            default:
                pm.h3(new wt0((fcf) obj3, (ccf) obj2, tLObject, this.c, bvbVar, this.b, (HashSet) obj));
                break;
        }
    }

    public /* synthetic */ vt0(ih0 ih0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ih0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public /* synthetic */ vt0(le2 le2Var, long j, boolean z, String str, ud udVar) {
        this.a = (byte) 1;
        this.d = le2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = udVar;
    }

    public /* synthetic */ vt0(rd7 rd7Var, xj6 xj6Var, long j, nd7 nd7Var, boolean z) {
        this.a = (byte) 3;
        this.d = rd7Var;
        this.e = xj6Var;
        this.b = j;
        this.f = nd7Var;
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
