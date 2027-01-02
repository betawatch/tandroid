// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yr1 extends dw9 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ fq7 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yr1(fq7 fq7Var, Context context, e eVar, int i, long j, ave aveVar, byte b) {
        super(context, eVar, i, j, aveVar);
        this.M = b;
        this.N = fq7Var;
    }

    @Override // dw9
    public final void b(boolean z) {
        byte b = this.M;
        fq7 fq7Var = this.N;
        switch (b) {
            case 0:
                ku1 ku1Var = (ku1) fq7Var;
                ku1Var.M5();
                ku1Var.K5();
                es1 es1Var = ku1Var.fc;
                if (es1Var != null) {
                    es1Var.setTranslationY(ku1Var.ca + getCurrentHeight());
                }
                if (z) {
                    ku1Var.ma = true;
                    ku1Var.jd();
                    break;
                }
                break;
            default:
                ofa ofaVar = ((yga) fq7Var).z0;
                ofaVar.setAlpha(1.0f - this.I);
                ofaVar.setPivotX(ofaVar.getWidth() / 2.0f);
                ofaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
                ofaVar.setPivotY(pm.M(48.0f));
                ofaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
                break;
        }
    }

    @Override // dw9
    public final boolean f(a69 a69Var) {
        int i;
        ufa ufaVar;
        byte b = this.M;
        fq7 fq7Var = this.N;
        switch (b) {
            case 0:
                ku1 ku1Var = (ku1) fq7Var;
                ku1Var.J3 = a69Var;
                ku1Var.K3 = a69Var != null;
                if (a69Var == null) {
                    ut6 mediaDataController = ku1Var.getMediaDataController();
                    mediaDataController.c1.clear();
                    mediaDataController.d1.clear();
                    mediaDataController.e1.clear();
                    ku1Var.Wb(false);
                    ku1Var.Id(0, 0, -1);
                }
                ku1Var.Ld();
                ku1Var.yd();
                ku1Var.M3 = ku1Var.o0.getSearchField().getText().toString();
                ut6 mediaDataController2 = ku1Var.getMediaDataController();
                String str = ku1Var.M3;
                long j = ku1Var.q6;
                long j2 = ku1Var.i7;
                i = ((e) ku1Var).classGuid;
                mediaDataController2.b2(str, j, j2, i, 0, ku1Var.w4, false, ku1Var.H3, ku1Var.I3, (TextUtils.isEmpty(ku1Var.M3) && ku1Var.J3 == null) ? false : true, ku1Var.J3);
                pm.x1(ku1Var.o0.getSearchField());
                return true;
            default:
                yga ygaVar = (yga) fq7Var;
                t7 t7Var = ygaVar.e0;
                if (t7Var == null) {
                    return false;
                }
                ygaVar.N0 = a69Var;
                String obj = t7Var.getSearchField().getText().toString();
                ygaVar.L0 = (obj.length() == 0 && ygaVar.N0 == null) ? false : true;
                ygaVar.E1(false);
                int i2 = ygaVar.b0[0].y;
                if (i2 == 11) {
                    nga ngaVar = ygaVar.L;
                    if (ngaVar != null) {
                        ngaVar.E(ygaVar.N0, obj);
                    }
                    pm.x1(t7Var.getSearchField());
                } else if (i2 == 12 && (ufaVar = ygaVar.M) != null) {
                    bh1 bh1Var = ufaVar.a;
                    yr1 yr1Var = bh1Var.H1;
                    if (yr1Var != null) {
                        yr1Var.e(a69Var, true);
                    }
                    boolean z = (TextUtils.isEmpty(bh1Var.M3) && bh1Var.J3 == null) ? false : true;
                    bh1Var.L3 = z;
                    bh1Var.v0 = z;
                    bh1Var.hd(false);
                    bh1Var.Ld();
                }
                return true;
        }
    }

    @Override // dw9
    public final void h(boolean z) {
        byte b = this.M;
        boolean z2 = false;
        fq7 fq7Var = this.N;
        switch (b) {
            case 0:
                super.h(z);
                ku1 ku1Var = (ku1) fq7Var;
                t7 t7Var = ku1Var.o0;
                if (t7Var != null && t7Var.w() && a() && ku1Var.N3 == null) {
                    z2 = true;
                }
                g(z2);
                break;
            default:
                super.h(z);
                yga ygaVar = (yga) fq7Var;
                yr1 yr1Var = ygaVar.A0;
                if (ygaVar.M0 && ((ygaVar.getSelectedTab() == 11 || ygaVar.getSelectedTab() == 12) && yr1Var.a())) {
                    z2 = true;
                }
                g(z2);
                t7 t7Var2 = ygaVar.d0;
                if (t7Var2 != null) {
                    int i = (a() && ygaVar.k1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
                    p39 p39Var = t7Var2.y;
                    if (p39Var != null && t7Var2.H != i) {
                        if (z) {
                            t7Var2.H = i;
                            pm.Q3(p39Var, i);
                        } else {
                            t7Var2.H = i;
                            p39Var.setImageResource(i);
                        }
                    }
                }
                t7 t7Var3 = ygaVar.e0;
                if (t7Var3 != null) {
                    t7Var3.setSearchFieldHint(md6.M0((yr1Var != null && yr1Var.a() && ygaVar.getSelectedTab() == 11) ? 2131745397 : 2131745365, null));
                    break;
                }
                break;
        }
    }
}
