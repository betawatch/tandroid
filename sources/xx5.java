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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx5 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ xx5(li7 li7Var, ce ceVar, hw1 hw1Var, pn1 pn1Var, long j, wz wzVar) {
        this.a = (byte) 1;
        this.d = li7Var;
        this.b = ceVar;
        this.e = hw1Var;
        this.f = pn1Var;
        this.c = j;
        this.g = wzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                am.f3(new av6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final li7 li7Var = (li7) this.d;
                ce ceVar = (ce) this.b;
                hw1 hw1Var = (hw1) this.e;
                pn1 pn1Var = (pn1) this.f;
                final long j = this.c;
                final wz wzVar = (wz) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (ceVar != null) {
                    ceVar.b(200L);
                }
                Context parentActivity = hw1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = am.X(LaunchActivity.I1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.I1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e S = LaunchActivity.S();
                final ewb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = li7Var.n4.l.f && !TextUtils.isEmpty(li7Var.n4.Z2.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        ri2 ri2Var = new ri2(1, resourceProvider, context);
                        ri2Var.setBackground(jwb.M0(false));
                        ri2Var.e(jh6.M0(2131748209, null), "", zArr[0], false, false);
                        ri2Var.setPadding(jh6.a0 ? am.M(16.0f) : am.M(8.0f), 0, jh6.a0 ? am.M(8.0f) : am.M(16.0f), 0);
                        frameLayout.addView(ri2Var, b1f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        ri2Var.setOnClickListener(new we(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = jh6.M0(2131748204, null);
                        alertDialog$Builder.a.U = jh6.M0(!z2 ? 2131748206 : 2131748207, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(jh6.M0(!z2 ? 2131748205 : 2131752564, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new ag(zArr2, pn1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(jh6.M0(2131748208, null), new ud() { // from class: cf7
                                @Override // ud
                                public final void p(ce ceVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    li7 li7Var2 = li7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    wz wzVar2 = wzVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.I0(li7Var2.currentAccount, resourceProvider, new xcc(li7Var2, j2, zArr3, wzVar2, (byte) 6), context);
                                        return;
                                    }
                                    li7Var2.P4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    wzVar2.run();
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
                alertDialog$Builder2.a.S = jh6.M0(2131748204, null);
                alertDialog$Builder2.a.U = jh6.M0(!z2 ? 2131748206 : 2131748207, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(jh6.M0(!z2 ? 2131748205 : 2131752564, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new ag(zArr22, pn1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                d3b d3bVar = (d3b) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                ce ceVar2 = (ce) this.b;
                d25 d25Var = (d25) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    ceVar2.dismiss();
                    if (d3bVar.isShowing() && d25Var.isShowing()) {
                        int i2 = d3bVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(am.V2(jh6.a0(null, null, 2131749854, d3bVar.o1(), j2 >= 0 ? rjc.l(li7.s1(i2).X1(Long.valueOf(j2))) : fi3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(jh6.V(null, null, 2131742641, c.w(l.longValue(), false)));
                        }
                        d3bVar.Y1(j2, 0L, spannableStringBuilder, false, new ra8(d3bVar, j2, stargiftdepositpayload, l, d25Var));
                        break;
                    }
                }
                break;
            default:
                am.f3(new av6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ xx5(d3b d3bVar, boolean[] zArr, ce ceVar, d25 d25Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = d3bVar;
        this.e = zArr;
        this.b = ceVar;
        this.f = d25Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ xx5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
