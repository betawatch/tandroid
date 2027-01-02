// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;
    public final /* synthetic */ String c;

    public /* synthetic */ xpa(bta btaVar, String str, byte b) {
        this.a = b;
        this.b = btaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bta btaVar = this.b;
                String str = this.c;
                i4h.w(btaVar.getContext(), ((String) rd7.w1(btaVar.a).r4.Y1.g) + str, false);
                break;
            case 1:
                bta btaVar2 = this.b;
                String str2 = this.c;
                i4h.w(btaVar2.getContext(), ((String) rd7.w1(btaVar2.a).r4.Y1.g) + str2, false);
                break;
            case 2:
                bta btaVar3 = this.b;
                String str3 = this.c;
                btaVar3.dismiss();
                i4h.u(btaVar3.getContext(), "https://" + rd7.w1(btaVar3.a).S2 + "/" + str3);
                break;
            case 3:
                bta btaVar4 = this.b;
                String str4 = this.c;
                i4h.w(btaVar4.getContext(), ((String) rd7.w1(btaVar4.a).r4.Y1.g) + str4, false);
                break;
            case 4:
                bta btaVar5 = this.b;
                String str5 = this.c;
                i4h.w(btaVar5.getContext(), ((String) rd7.w1(btaVar5.a).r4.Y1.g) + str5, false);
                break;
            case 5:
                bta btaVar6 = this.b;
                String str6 = this.c;
                i4h.w(btaVar6.getContext(), ((String) rd7.w1(btaVar6.a).r4.Y1.g) + str6, false);
                break;
            case 6:
                bta btaVar7 = this.b;
                String str7 = this.c;
                i4h.w(btaVar7.getContext(), ((String) rd7.w1(btaVar7.a).r4.Y1.g) + str7, false);
                break;
            case 7:
                bta btaVar8 = this.b;
                String str8 = this.c;
                long j = btaVar8.R1;
                btaVar8.e2.setLoading(false);
                if (!TextUtils.isEmpty(str8)) {
                    btaVar8.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof ku1) {
                            ku1 ku1Var = (ku1) R;
                            if (ku1Var.a() == j) {
                                d41.b0(ku1Var).I(R.raw.gift, md6.M0(2131744513, null), pm.X2(md6.a0(null, null, 2131744511, pth.s(j)))).k(true);
                                break;
                            }
                        }
                        jq7 f = jq7.f(btaVar8.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        jq7.f(btaVar8.a).k(5, Long.valueOf(j), bool);
                        ku1 ra = ku1.ra(j);
                        ra.whenFullyVisible(new npa(btaVar8, ra, (byte) 10));
                        R.presentFragment(ra);
                        break;
                    }
                } else {
                    btaVar8.E2(0, true, null);
                    break;
                }
                break;
            default:
                bta btaVar9 = this.b;
                pm.g(this.c);
                w31 k = btaVar9.j().k(false);
                k.u = true;
                k.j();
                break;
        }
    }
}
