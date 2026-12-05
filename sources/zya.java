// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;
    public final /* synthetic */ String c;

    public /* synthetic */ zya(d2b d2bVar, String str, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                d2b d2bVar = this.b;
                String str = this.c;
                l11.w(d2bVar.getContext(), kh7.s1(d2bVar.a).n4.R1.f + str, false);
                break;
            case 1:
                d2b d2bVar2 = this.b;
                String str2 = this.c;
                l11.w(d2bVar2.getContext(), kh7.s1(d2bVar2.a).n4.R1.f + str2, false);
                break;
            case 2:
                d2b d2bVar3 = this.b;
                String str3 = this.c;
                l11.w(d2bVar3.getContext(), kh7.s1(d2bVar3.a).n4.R1.f + str3, false);
                break;
            case 3:
                d2b d2bVar4 = this.b;
                String str4 = this.c;
                l11.w(d2bVar4.getContext(), kh7.s1(d2bVar4.a).n4.R1.f + str4, false);
                break;
            case 4:
                d2b d2bVar5 = this.b;
                String str5 = this.c;
                long j = d2bVar5.O1;
                d2bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    d2bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof bw1) {
                            bw1 bw1Var = (bw1) Q;
                            if (bw1Var.a() == j) {
                                c41.b0(bw1Var).I(R.raw.gift, ag6.M0(2131744694, null), pl.U2(ag6.a0(null, null, 2131744692, uh3.s(j)))).k(true);
                                break;
                            }
                        }
                        rt7 f = rt7.f(d2bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        rt7.f(d2bVar5.a).k(5, Long.valueOf(j), bool);
                        bw1 ga = bw1.ga(j);
                        ga.whenFullyVisible(new pza((Object) d2bVar5, (Object) ga, (byte) 3));
                        Q.presentFragment(ga);
                        break;
                    }
                } else {
                    d2bVar5.u2(0, true, null);
                    break;
                }
                break;
            case 5:
                d2b d2bVar6 = this.b;
                pl.g(this.c);
                u31 k = d2bVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                d2b d2bVar7 = this.b;
                String str6 = this.c;
                d2bVar7.dismiss();
                l11.u(d2bVar7.getContext(), "https://" + kh7.s1(d2bVar7.a).P2 + "/" + str6);
                break;
            case 7:
                d2b d2bVar8 = this.b;
                String str7 = this.c;
                l11.w(d2bVar8.getContext(), kh7.s1(d2bVar8.a).n4.R1.f + str7, false);
                break;
            default:
                d2b d2bVar9 = this.b;
                String str8 = this.c;
                l11.w(d2bVar9.getContext(), kh7.s1(d2bVar9.a).n4.R1.f + str8, false);
                break;
        }
    }
}
