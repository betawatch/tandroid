// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;
    public final /* synthetic */ String c;

    public /* synthetic */ xza(d3b d3bVar, String str, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                d3b d3bVar = this.b;
                String str = this.c;
                v11.w(d3bVar.getContext(), li7.s1(d3bVar.a).n4.Q1.f + str, false);
                break;
            case 1:
                d3b d3bVar2 = this.b;
                String str2 = this.c;
                v11.w(d3bVar2.getContext(), li7.s1(d3bVar2.a).n4.Q1.f + str2, false);
                break;
            case 2:
                d3b d3bVar3 = this.b;
                String str3 = this.c;
                v11.w(d3bVar3.getContext(), li7.s1(d3bVar3.a).n4.Q1.f + str3, false);
                break;
            case 3:
                d3b d3bVar4 = this.b;
                String str4 = this.c;
                v11.w(d3bVar4.getContext(), li7.s1(d3bVar4.a).n4.Q1.f + str4, false);
                break;
            case 4:
                d3b d3bVar5 = this.b;
                String str5 = this.c;
                long j = d3bVar5.O1;
                d3bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    d3bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof hw1) {
                            hw1 hw1Var = (hw1) Q;
                            if (hw1Var.a() == j) {
                                m41.b0(hw1Var).I(R.raw.gift, jh6.M0(2131744672, null), am.V2(jh6.a0(null, null, 2131744670, fi3.s(j)))).k(true);
                                break;
                            }
                        }
                        ru7 f = ru7.f(d3bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        ru7.f(d3bVar5.a).k(5, Long.valueOf(j), bool);
                        hw1 ha = hw1.ha(j);
                        ha.whenFullyVisible(new zpa(d3bVar5, ha, (byte) 13));
                        Q.presentFragment(ha);
                        break;
                    }
                } else {
                    d3bVar5.x2(0, true, null);
                    break;
                }
                break;
            case 5:
                d3b d3bVar6 = this.b;
                am.g(this.c);
                e41 k = d3bVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                d3b d3bVar7 = this.b;
                String str6 = this.c;
                d3bVar7.dismiss();
                v11.u(d3bVar7.getContext(), "https://" + li7.s1(d3bVar7.a).P2 + "/" + str6);
                break;
            case 7:
                d3b d3bVar8 = this.b;
                String str7 = this.c;
                v11.w(d3bVar8.getContext(), li7.s1(d3bVar8.a).n4.Q1.f + str7, false);
                break;
            default:
                d3b d3bVar9 = this.b;
                String str8 = this.c;
                v11.w(d3bVar9.getContext(), li7.s1(d3bVar9.a).n4.Q1.f + str8, false);
                break;
        }
    }
}
