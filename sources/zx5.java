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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx5 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ zx5(xi7 xi7Var, de deVar, kw1 kw1Var, sn1 sn1Var, long j, xz xzVar) {
        this.a = (byte) 1;
        this.d = xi7Var;
        this.b = deVar;
        this.e = kw1Var;
        this.f = sn1Var;
        this.c = j;
        this.g = xzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // glc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                bm.f3(new mv6(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final xi7 xi7Var = (xi7) this.d;
                de deVar = (de) this.b;
                kw1 kw1Var = (kw1) this.e;
                sn1 sn1Var = (sn1) this.f;
                final long j = this.c;
                final xz xzVar = (xz) this.g;
                final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                if (deVar != null) {
                    deVar.b(200L);
                }
                Context parentActivity = kw1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = bm.X(LaunchActivity.H1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e S = LaunchActivity.S();
                final iwb resourceProvider = S == null ? null : S.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = xi7Var.n4.l.f && !TextUtils.isEmpty(xi7Var.n4.a3.f);
                boolean z2 = (contentsettings == null || !contentsettings.sensitive_can_change) && z;
                if (!z) {
                    if (contentsettings != null && contentsettings.sensitive_can_change) {
                        ri2 ri2Var = new ri2(1, resourceProvider, context);
                        ri2Var.setBackground(nwb.M0(false));
                        ri2Var.e(kh6.M0(2131748217, null), "", zArr[0], false, false);
                        ri2Var.setPadding(kh6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, kh6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                        frameLayout.addView(ri2Var, k1f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        ri2Var.setOnClickListener(new xe(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.S = kh6.M0(2131748212, null);
                        alertDialog$Builder.a.U = kh6.M0(!z2 ? 2131748214 : 2131748215, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.H = (byte) 9;
                        alertDialog$Builder.g(kh6.M0(!z2 ? 2131748213 : 2131752563, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new bg(zArr2, sn1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(kh6.M0(2131748216, null), new vd() { // from class: of7
                                @Override // vd
                                public final void m(de deVar2, int i2) {
                                    TL_account.contentSettings contentsettings2;
                                    xi7 xi7Var2 = xi7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    xz xzVar2 = xzVar;
                                    if (z4 || (zArr[0] && (contentsettings2 = contentsettings) != null && contentsettings2.sensitive_can_change)) {
                                        ThemeActivity.H0(xi7Var2.currentAccount, resourceProvider, new ddc(xi7Var2, j2, zArr3, xzVar2, (byte) 6), context);
                                        return;
                                    }
                                    xi7Var2.P4.add(Long.valueOf(j2));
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
                alertDialog$Builder2.a.S = kh6.M0(2131748212, null);
                alertDialog$Builder2.a.U = kh6.M0(!z2 ? 2131748214 : 2131748215, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.H = (byte) 9;
                alertDialog$Builder2.g(kh6.M0(!z2 ? 2131748213 : 2131752563, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new bg(zArr22, sn1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                h3b h3bVar = (h3b) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                de deVar2 = (de) this.b;
                d25 d25Var = (d25) this.f;
                long j2 = this.c;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    deVar2.dismiss();
                    if (h3bVar.isShowing() && d25Var.isShowing()) {
                        int i2 = h3bVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(kh6.a0(null, null, 2131749853, h3bVar.n1(), j2 >= 0 ? bkc.l(xi7.s1(i2).X1(Long.valueOf(j2))) : gi3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(kh6.V(null, null, 2131742655, c.w(l.longValue(), false)));
                        }
                        h3bVar.W1(j2, 0L, spannableStringBuilder, false, new ab8(h3bVar, j2, stargiftdepositpayload, l, d25Var));
                        break;
                    }
                }
                break;
            default:
                bm.f3(new mv6(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ zx5(h3b h3bVar, boolean[] zArr, de deVar, d25 d25Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = h3bVar;
        this.e = zArr;
        this.b = deVar;
        this.f = d25Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public /* synthetic */ zx5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
