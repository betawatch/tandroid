// default package

import android.app.Activity;
import android.content.Context;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr0 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ xr0(int i, hd hdVar, Context context, long j, kqb kqbVar, bu0 bu0Var, p pVar) {
        this.b = i;
        this.d = hdVar;
        this.e = context;
        this.c = j;
        this.f = kqbVar;
        this.g = bu0Var;
        this.h = pVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.e;
        Object obj4 = this.f;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                gl.d3(new as0(tLObject, this.b, (hd) obj5, (Context) obj3, this.c, (kqb) obj4, (bu0) obj2, (p) obj));
                break;
            case 1:
                gl.d3(new as0(this.b, tL_error, (qs0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (vy) obj2, (e) obj, this.c));
                break;
            case 2:
                ha5 ha5Var = (ha5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                dd2 dd2Var = (dd2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ce7.s1(ha5Var.a).Y3(updates, false);
                    gl.d3(new df2(ha5Var, updates, j, (byte) 24));
                } else {
                    ha5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    gl.d3(new d75(ha5Var, hashSet, dd2Var, str, (byte) 1));
                    break;
                }
                break;
            case 3:
                String str2 = LaunchActivity.C1;
                gl.d3(new as0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                break;
            default:
                Activity activity = (Activity) obj5;
                kqb kqbVar = (kqb) obj4;
                byte[] bArr = (byte[]) obj3;
                cv1 cv1Var = (cv1) obj2;
                y57 y57Var = (y57) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        gl.e3(new md9(cv1Var, activity, kqbVar, y57Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption)) {
                    if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported)) {
                        if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                            gl.e3(new vl1(cv1Var, i, y57Var), 200L);
                            break;
                        }
                    } else {
                        gl.e3(new md9(cv1Var, activity, kqbVar, y57Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    gl.d3(new wq6(tLObject, (Object) activity, (Object) kqbVar, this.c, (Object) bArr, (Object) cv1Var, (Object) y57Var, (byte) 4));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xr0(int i, qs0 qs0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, vy vyVar, e eVar, long j) {
        this.b = i;
        this.d = qs0Var;
        this.e = tL_inputCheckPasswordSRP;
        this.f = twoStepVerificationActivity;
        this.g = vyVar;
        this.h = eVar;
        this.c = j;
    }

    public /* synthetic */ xr0(ha5 ha5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, dd2 dd2Var, String str) {
        this.d = ha5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = dd2Var;
        this.h = str;
    }

    public /* synthetic */ xr0(Activity activity, kqb kqbVar, long j, byte[] bArr, cv1 cv1Var, y57 y57Var, int i) {
        this.d = activity;
        this.f = kqbVar;
        this.c = j;
        this.e = bArr;
        this.g = cv1Var;
        this.h = y57Var;
        this.b = i;
    }

    public /* synthetic */ xr0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
