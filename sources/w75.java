// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class w75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w75(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 19;
        byte b3 = 2;
        Object[] objArr = 0;
        char c = 1;
        char c2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                e85 e85Var = (e85) obj;
                LinkedHashMap linkedHashMap = e85Var.Y1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList = new ArrayList(linkedHashMap.values());
                    e85Var.dismiss();
                    e85Var.T1.c.a(arrayList);
                    break;
                }
                break;
            case 1:
                e95 e95Var = (e95) obj;
                e95Var.z0();
                e95Var.dismiss();
                break;
            case 2:
                ((hl5) obj).dismiss();
                break;
            case 3:
                um5 um5Var = (um5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                um5Var.R.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                break;
            case 4:
                ((bn5) obj).f(false);
                break;
            case 5:
                en5 en5Var = (en5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(en5Var.getContext(), (Class<?>) LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    en5Var.getContext().startActivity(action);
                    break;
                }
                break;
            case 6:
                rk5 rk5Var = (rk5) obj;
                rk5Var.A0(rk5Var.p1);
                rk5Var.dismiss();
                break;
            case 7:
                dl2 dl2Var = (dl2) obj;
                CheckBoxBase checkBoxBase = dl2Var.a;
                dl2Var.a(!checkBoxBase.q, true);
                cq7.g1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                break;
            case 8:
                io5 io5Var = (io5) obj;
                io5Var.d(io5Var);
                break;
            case 9:
                ((ko5) obj).b.i1(19);
                break;
            case 10:
                ap5 ap5Var = ((yo5) obj).M;
                ap5Var.b0 = null;
                ap5Var.d0.b();
                ap5Var.h.b();
                ap5Var.t0();
                ap5Var.E0();
                break;
            case 11:
                fp5 fp5Var = (fp5) obj;
                fp5Var.P.n(fp5Var.x != null, new w85(fp5Var, b2), new n1(fp5Var, (byte) 24), 0);
                fp5Var.T.I(0);
                fp5Var.T.L(43);
                fp5Var.f.d();
                break;
            case 12:
                ((sp5) obj).d.p0(null);
                break;
            case 13:
                ((eq5) obj).dismiss();
                break;
            case 14:
                br5 br5Var = (br5) obj;
                br5Var.h0(!br5Var.H, true);
                fq7 fq7Var = br5Var.r;
                boolean z = br5Var.H;
                ValueAnimator valueAnimator = fq7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fq7Var.e, z ? 1.0f : 0.0f);
                fq7Var.f = ofFloat;
                ofFloat.addUpdateListener(new xg0(fq7Var, (byte) 8));
                fq7Var.f.addListener(new wp4((byte) 14, fq7Var, z));
                fq7Var.f.setDuration(320L);
                fq7Var.f.setInterpolator(k93.h);
                fq7Var.f.start();
                break;
            case 15:
                ((m16) obj).dismiss();
                break;
            case 16:
                ((d56) obj).m0();
                break;
            case 17:
                ((i66) obj).performClick();
                break;
            case 18:
                a96 a96Var = (a96) obj;
                a96Var.x1 = cq7.w1(a96Var.a).n1(qh7.F1(a96Var.v1));
                a96Var.y1 = true;
                a96Var.dismiss();
                break;
            case 19:
                c96 c96Var = (c96) obj;
                c96Var.k1 = true;
                c96Var.dismiss();
                break;
            case 20:
                ((i96) obj).dismiss();
                break;
            case 21:
                ((tf5) obj).run();
                break;
            case 22:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.I1;
                ArrayList arrayList2 = launchActivity.G0;
                launchActivity.J0 = null;
                launchActivity.u0(new LanguageSelectActivity());
                for (int i = 0; i < arrayList2.size(); i++) {
                    if (((Dialog) arrayList2.get(i)).isShowing()) {
                        ((Dialog) arrayList2.get(i)).dismiss();
                    }
                }
                arrayList2.clear();
                break;
            case 23:
                ((tj6) obj).performClick();
                break;
            case 24:
                aj6 aj6Var = (aj6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(aj6Var.getParentActivity());
                String M0 = uo6.M0(2131745587, null);
                ef efVar = alertDialog$Builder.a;
                efVar.X = M0;
                efVar.V = uo6.M0(2131745584, null);
                alertDialog$Builder.j(uo6.M0(2131745585, null), new qi6(aj6Var, c == true ? 1 : 0));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                aj6Var.showDialog(efVar);
                break;
            case 25:
                ((yk8) obj).p(!r12.j0, true);
                break;
            case 26:
                ((cq6) obj).J();
                break;
            case 27:
                final ft6 ft6Var = (ft6) obj;
                bv6 bv6Var = ft6Var.H;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bv6Var.getParentActivity());
                String M02 = uo6.M0(2131745632, "RestorePasswordNoEmailTitle");
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M02;
                efVar2.X = uo6.M0(2131745636, "RestoreEmailTroubleText");
                String M03 = uo6.M0(2131747396, null);
                final Object[] objArr2 = objArr == true ? 1 : 0;
                alertDialog$Builder2.j(M03, new we() { // from class: et6
                    @Override // we
                    public final void y(ef efVar3, int i2) {
                        byte b4 = objArr2;
                        ft6 ft6Var2 = ft6Var;
                        switch (b4) {
                            case 0:
                                ft6Var2.H.a2(6, true, new Bundle(), true);
                                break;
                            default:
                                ft6Var2.H.f2(ft6Var2.r, ft6Var2.s, ft6Var2.w);
                                break;
                        }
                    }
                });
                String M04 = uo6.M0(2131745678, null);
                final char c3 = c2 == true ? 1 : 0;
                alertDialog$Builder2.g(M04, new we() { // from class: et6
                    @Override // we
                    public final void y(ef efVar3, int i2) {
                        byte b4 = c3;
                        ft6 ft6Var2 = ft6Var;
                        switch (b4) {
                            case 0:
                                ft6Var2.H.a2(6, true, new Bundle(), true);
                                break;
                            default:
                                ft6Var2.H.f2(ft6Var2.r, ft6Var2.s, ft6Var2.w);
                                break;
                        }
                    }
                });
                Dialog showDialog = bv6Var.showDialog(efVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    break;
                }
                break;
            case 28:
                ot6 ot6Var = (ot6) obj;
                bv6 bv6Var2 = ot6Var.K;
                if (bv6Var2.Z.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(bv6Var2.getParentActivity());
                    String M05 = uo6.M0(2131745660, "ResetMyAccountWarning");
                    ef efVar3 = alertDialog$Builder3.a;
                    efVar3.V = M05;
                    efVar3.X = uo6.M0(2131745658, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(uo6.M0(2131745659, "ResetMyAccountWarningReset"), new gs6(ot6Var, b3));
                    alertDialog$Builder3.g(uo6.M0(2131752532, "Cancel"), null);
                    bv6Var2.showDialog(efVar3);
                    break;
                }
                break;
            default:
                qt6 qt6Var = (qt6) obj;
                v28.e().a(new te0(qt6Var, b3), v28.l5);
                Context context = qt6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = e41.h;
                rjf.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.I)) {
                    Scope scope = GoogleSignInOptions.H;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                fj4 a = jbf.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new v44(qt6Var, a, (byte) 28));
                break;
        }
    }
}
