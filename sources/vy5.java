// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy5 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ vy5(lj7 lj7Var, de deVar, gw1 gw1Var, on1 on1Var, long j, xz xzVar) {
        this.a = (byte) 1;
        this.d = lj7Var;
        this.b = deVar;
        this.e = gw1Var;
        this.f = on1Var;
        this.c = j;
        this.g = xzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // xmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                bm.f3(new yv6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final lj7 lj7Var = (lj7) this.d;
                de deVar = (de) this.b;
                gw1 gw1Var = (gw1) this.e;
                on1 on1Var = (on1) this.f;
                final long j = this.c;
                final xz xzVar = (xz) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (deVar != null) {
                    deVar.b(200L);
                }
                Context parentActivity = gw1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = bm.X(LaunchActivity.I1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.I1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e S = LaunchActivity.S();
                final yxb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = lj7Var.n4.l.f && !TextUtils.isEmpty(lj7Var.n4.Y2.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        dj2 dj2Var = new dj2(1, resourceProvider, context);
                        dj2Var.setBackground(cyb.K0(false));
                        dj2Var.e(hi6.M0(2131748200, null), "", zArr[0], false, false);
                        dj2Var.setPadding(hi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, hi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                        frameLayout.addView(dj2Var, h3f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        dj2Var.setOnClickListener(new xe(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = hi6.M0(2131748195, null);
                        alertDialog$Builder.a.U = hi6.M0(!z2 ? 2131748197 : 2131748198, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(hi6.M0(!z2 ? 2131748196 : 2131752564, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new bg(zArr2, on1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(hi6.M0(2131748199, null), new vd() { // from class: cg7
                                @Override // vd
                                public final void o(de deVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    lj7 lj7Var2 = lj7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    xz xzVar2 = xzVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.J0(lj7Var2.currentAccount, resourceProvider, new xec(lj7Var2, j2, zArr3, xzVar2, (byte) 6), context);
                                        return;
                                    }
                                    lj7Var2.P4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    xzVar2.run();
                                }
                            });
                        }
                        alertDialog$Builder.o();
                        break;
                    }
                } else {
                    zArr[0] = true;
                }
                i = 1;
                final boolean[] zArr22 = new boolean[i];
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, resourceProvider, context);
                alertDialog$Builder2.a.S = hi6.M0(2131748195, null);
                alertDialog$Builder2.a.U = hi6.M0(!z2 ? 2131748197 : 2131748198, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(hi6.M0(!z2 ? 2131748196 : 2131752564, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new bg(zArr22, on1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                s4b s4bVar = (s4b) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                de deVar2 = (de) this.b;
                t25 t25Var = (t25) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    deVar2.dismiss();
                    if (s4bVar.isShowing() && t25Var.isShowing()) {
                        int i2 = s4bVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(hi6.a0(null, null, 2131749850, s4bVar.o1(), j2 >= 0 ? rlc.l(lj7.s1(i2).X1(Long.valueOf(j2))) : si3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(hi6.V(null, null, 2131742624, c.w(l.longValue(), false)));
                        }
                        s4bVar.Y1(j2, 0L, spannableStringBuilder, false, new wb8(s4bVar, j2, stargiftdepositpayload, l, t25Var));
                        break;
                    }
                }
                break;
            default:
                bm.f3(new yv6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ vy5(s4b s4bVar, boolean[] zArr, de deVar, t25 t25Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = s4bVar;
        this.e = zArr;
        this.b = deVar;
        this.f = t25Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ vy5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
