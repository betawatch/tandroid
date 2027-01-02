// default package

import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z16 implements Runnable {
    public final /* synthetic */ Object H;
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ Long d;
    public final /* synthetic */ y06 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ o11 h;
    public final /* synthetic */ Long n;
    public final /* synthetic */ Integer r;
    public final /* synthetic */ Integer s;
    public final /* synthetic */ byte[] w;
    public final /* synthetic */ e x;
    public final /* synthetic */ int y;

    public /* synthetic */ z16(LaunchActivity launchActivity, y06 y06Var, TLObject tLObject, boolean z, Long l, o11 o11Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.b = launchActivity;
        this.e = y06Var;
        this.H = tLObject;
        this.f = z;
        this.d = l;
        this.h = o11Var;
        this.n = l2;
        this.r = num;
        this.s = num2;
        this.w = bArr;
        this.x = eVar;
        this.y = i;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.H;
        switch (b) {
            case 0:
                y06 y06Var = this.e;
                TLObject tLObject = (TLObject) obj;
                String str = LaunchActivity.I1;
                try {
                    y06Var.run();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                boolean z = tLObject instanceof amd;
                LaunchActivity launchActivity = this.b;
                if (z) {
                    amd amdVar = (amd) tLObject;
                    if (!amdVar.chats.isEmpty()) {
                        rd7.w1(launchActivity.S).h4(amdVar.chats, false);
                        jlb jlbVar = amdVar.chats.get(0);
                        Long l = this.d;
                        if (jlbVar != null && this.f && lc2.R(jlbVar)) {
                            launchActivity.x0(Long.valueOf(-l.longValue()), null, this.h, null);
                        } else if (jlbVar != null && jlbVar.forum) {
                            Long l2 = this.n;
                            Integer num = this.s;
                            byte[] bArr = this.w;
                            if (l2 != null) {
                                launchActivity.m0(-l.longValue(), this.r, null, num, bArr, null, 0, -1);
                            } else {
                                launchActivity.m0(-l.longValue(), null, null, num, bArr, null, 0, -1);
                            }
                        }
                        e eVar = this.x;
                        Bundle bundle = this.c;
                        if (eVar == null || rd7.w1(this.y).C(bundle, eVar, null, null)) {
                            ((ActionBarLayout) launchActivity.O()).S(new ku1(bundle));
                            break;
                        }
                    }
                }
                launchActivity.G0(sk.E(launchActivity, md6.M0(2131751377, null), md6.M0(2131748531, null)));
                break;
            default:
                int[] iArr = (int[]) obj;
                String str2 = LaunchActivity.I1;
                LaunchActivity launchActivity2 = this.b;
                hm5 O = launchActivity2.O();
                Bundle bundle2 = this.c;
                if (!((ActionBarLayout) O).S(new ku1(bundle2))) {
                    w2e w2eVar = new w2e();
                    iyb iybVar = new iyb();
                    Long l3 = this.d;
                    iybVar.channel_id = l3.longValue();
                    w2eVar.id.add(iybVar);
                    iArr[0] = ConnectionsManager.getInstance(launchActivity2.S).sendRequest(w2eVar, new fu2(launchActivity2, this.e, this.f, l3, this.h, this.n, this.r, this.s, this.w, this.x, this.y, bundle2));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ z16(LaunchActivity launchActivity, Bundle bundle, Long l, int[] iArr, y06 y06Var, boolean z, o11 o11Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i) {
        this.b = launchActivity;
        this.c = bundle;
        this.d = l;
        this.H = iArr;
        this.e = y06Var;
        this.f = z;
        this.h = o11Var;
        this.n = l2;
        this.r = num;
        this.s = num2;
        this.w = bArr;
        this.x = eVar;
        this.y = i;
    }
}
