// default package

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class yt0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yt0(gu0 gu0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = gu0Var;
        this.e = twoStepVerificationActivity;
        this.f = activity;
        this.c = z;
        this.b = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                pm.h3(new zt0((gu0) obj3, jxbVar, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                break;
            case 1:
                pm.h3(new ef2((gf2) obj3, tLObject, this.b, this.c, (String) obj2, (ud) obj));
                break;
            case 2:
                j47 j47Var = (j47) obj3;
                j47Var.getClass();
                pm.h3(new zt0(j47Var, jxbVar, tLObject, (csb) obj2, this.c, this.b, (l47) obj));
                break;
            case 3:
                gg7 gg7Var = (gg7) obj3;
                bm6 bm6Var = (bm6) obj2;
                cg7 cg7Var = (cg7) obj;
                khd khdVar = null;
                if (tLObject != null) {
                    khd khdVar2 = (khd) tLObject;
                    if (!khdVar2.peers.isEmpty()) {
                        pm.h3(new a27(gg7Var, khdVar2, (byte) 22));
                        khdVar = khdVar2;
                    }
                }
                pm.h3(new bu0((Object) gg7Var, (Object) khdVar, (Object) bm6Var, this.b, (Object) cg7Var, this.c, (byte) 4));
                break;
            case 4:
                pm.h3(new bu0((t8b) obj3, jxbVar, this.c, this.b, (yjf) obj2, (wue) obj));
                break;
            case 5:
                pm.h3(new bu0((r5f) obj3, tLObject, this.c, this.b, (HashSet) obj2, (k50) obj));
                break;
            default:
                pm.h3(new zt0((ecf) obj3, (bcf) obj2, tLObject, this.c, jxbVar, this.b, (HashSet) obj));
                break;
        }
    }

    public /* synthetic */ yt0(jh0 jh0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = jh0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public /* synthetic */ yt0(gf2 gf2Var, long j, boolean z, String str, ud udVar) {
        this.a = (byte) 1;
        this.d = gf2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = udVar;
    }

    public /* synthetic */ yt0(gg7 gg7Var, bm6 bm6Var, long j, cg7 cg7Var, boolean z) {
        this.a = (byte) 3;
        this.d = gg7Var;
        this.e = bm6Var;
        this.b = j;
        this.f = cg7Var;
        this.c = z;
    }

    public /* synthetic */ yt0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
