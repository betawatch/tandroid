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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy5 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ wy5(mj7 mj7Var, de deVar, gw1 gw1Var, on1 on1Var, long j, xz xzVar) {
        this.a = (byte) 1;
        this.d = mj7Var;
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
    @Override // zmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                bm.f3(new zv6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final mj7 mj7Var = (mj7) this.d;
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
                final ayb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = mj7Var.n4.l.f && !TextUtils.isEmpty(mj7Var.n4.Y2.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        dj2 dj2Var = new dj2(1, resourceProvider, context);
                        dj2Var.setBackground(eyb.K0(false));
                        dj2Var.e(ii6.M0(2131748200, null), "", zArr[0], false, false);
                        dj2Var.setPadding(ii6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, ii6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                        frameLayout.addView(dj2Var, j3f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        dj2Var.setOnClickListener(new xe(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = ii6.M0(2131748195, null);
                        alertDialog$Builder.a.U = ii6.M0(!z2 ? 2131748197 : 2131748198, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(ii6.M0(!z2 ? 2131748196 : 2131752564, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new bg(zArr2, on1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(ii6.M0(2131748199, null), new vd() { // from class: dg7
                                @Override // vd
                                public final void o(de deVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    mj7 mj7Var2 = mj7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    xz xzVar2 = xzVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.J0(mj7Var2.currentAccount, resourceProvider, new zec(mj7Var2, j2, zArr3, xzVar2, (byte) 6), context);
                                        return;
                                    }
                                    mj7Var2.P4.add(Long.valueOf(j2));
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
                alertDialog$Builder2.a.S = ii6.M0(2131748195, null);
                alertDialog$Builder2.a.U = ii6.M0(!z2 ? 2131748197 : 2131748198, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(ii6.M0(!z2 ? 2131748196 : 2131752564, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new bg(zArr22, on1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                t4b t4bVar = (t4b) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                de deVar2 = (de) this.b;
                u25 u25Var = (u25) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    deVar2.dismiss();
                    if (t4bVar.isShowing() && u25Var.isShowing()) {
                        int i2 = t4bVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(ii6.a0(null, null, 2131749850, t4bVar.o1(), j2 >= 0 ? tlc.l(mj7.s1(i2).X1(Long.valueOf(j2))) : si3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(ii6.V(null, null, 2131742624, c.w(l.longValue(), false)));
                        }
                        t4bVar.Y1(j2, 0L, spannableStringBuilder, false, new xb8(t4bVar, j2, stargiftdepositpayload, l, u25Var));
                        break;
                    }
                }
                break;
            default:
                bm.f3(new zv6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ wy5(t4b t4bVar, boolean[] zArr, de deVar, u25 u25Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = t4bVar;
        this.e = zArr;
        this.b = deVar;
        this.f = u25Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ wy5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
