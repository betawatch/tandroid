// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z46 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ z46(wp7 wp7Var, df dfVar, qx1 qx1Var, qo1 qo1Var, long j, b10 b10Var) {
        this.a = (byte) 1;
        this.d = wp7Var;
        this.b = dfVar;
        this.e = qx1Var;
        this.f = qo1Var;
        this.c = j;
        this.g = b10Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // ege
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                an.h3(new i27(this.d, this.b, this.e, this.c, this.f, this.g, obj, (byte) 2));
                break;
            case 1:
                final wp7 wp7Var = (wp7) this.d;
                df dfVar = (df) this.b;
                qx1 qx1Var = (qx1) this.e;
                qo1 qo1Var = (qo1) this.f;
                final long j = this.c;
                final b10 b10Var = (b10) this.g;
                final sfc sfcVar = (sfc) obj;
                if (dfVar != null) {
                    dfVar.b(200L);
                }
                Context parentActivity = qx1Var.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = an.X(LaunchActivity.N1);
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.N1;
                }
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                final Context context = parentActivity;
                e T = LaunchActivity.T();
                final bqd resourceProvider = T == null ? null : T.getResourceProvider();
                final boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(context);
                boolean z = wp7Var.r4.l.f && !TextUtils.isEmpty(wp7Var.r4.f3.f);
                boolean z2 = (sfcVar == null || !sfcVar.sensitive_can_change) && z;
                if (!z) {
                    if (sfcVar != null && sfcVar.sensitive_can_change) {
                        zk2 zk2Var = new zk2(1, resourceProvider, context);
                        zk2Var.setBackground(fqd.L0(false));
                        zk2Var.e(oo6.M0(2131748121, null), "", zArr[0], false, false);
                        zk2Var.setPadding(oo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, oo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                        frameLayout.addView(zk2Var, hyg.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                        zk2Var.setOnClickListener(new yf(zArr, (byte) 10));
                        i = 1;
                        final boolean[] zArr2 = new boolean[i];
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, resourceProvider, context);
                        alertDialog$Builder.a.V = oo6.M0(2131748116, null);
                        alertDialog$Builder.a.X = oo6.M0(!z2 ? 2131748118 : 2131748119, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.a.K = (byte) 9;
                        alertDialog$Builder.g(oo6.M0(!z2 ? 2131748117 : 2131752532, null), null);
                        alertDialog$Builder.a.setOnDismissListener(new bh(zArr2, qo1Var, (byte) 12));
                        if (!z2) {
                            final boolean z3 = z;
                            alertDialog$Builder.j(oo6.M0(2131748120, null), new ve() { // from class: tm7
                                @Override // ve
                                public final void o(df dfVar2, int i2) {
                                    sfc sfcVar2;
                                    wp7 wp7Var2 = wp7.this;
                                    boolean z4 = z3;
                                    long j2 = j;
                                    boolean[] zArr3 = zArr2;
                                    b10 b10Var2 = b10Var;
                                    if (z4 || (zArr[0] && (sfcVar2 = sfcVar) != null && sfcVar2.sensitive_can_change)) {
                                        ThemeActivity.Q0(wp7Var2.currentAccount, resourceProvider, new p7e(wp7Var2, j2, zArr3, b10Var2, (byte) 6), context);
                                        return;
                                    }
                                    wp7Var2.T4.add(Long.valueOf(j2));
                                    zArr3[0] = true;
                                    b10Var2.run();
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
                alertDialog$Builder2.a.V = oo6.M0(2131748116, null);
                alertDialog$Builder2.a.X = oo6.M0(!z2 ? 2131748118 : 2131748119, null);
                alertDialog$Builder2.n(frameLayout);
                alertDialog$Builder2.a.K = (byte) 9;
                alertDialog$Builder2.g(oo6.M0(!z2 ? 2131748117 : 2131752532, null), null);
                alertDialog$Builder2.a.setOnDismissListener(new bh(zArr22, qo1Var, (byte) 12));
                if (!z2) {
                }
                alertDialog$Builder2.o();
                break;
            case 2:
                hdb hdbVar = (hdb) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                df dfVar2 = (df) this.b;
                a85 a85Var = (a85) this.f;
                long j2 = this.c;
                inc incVar = (inc) this.g;
                Long l = (Long) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    dfVar2.dismiss();
                    if (hdbVar.isShowing() && a85Var.isShowing()) {
                        int i2 = hdbVar.a;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.X2(oo6.a0(null, null, 2131749779, hdbVar.r1(), j2 >= 0 ? nee.l(wp7.w1(i2).b2(Long.valueOf(j2))) : cm3.r(i2, j2))));
                        if (l.longValue() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append(oo6.V(null, null, 2131742514, c.y(l.longValue(), false)));
                        }
                        hdbVar.b2(j2, 0L, spannableStringBuilder, false, new wi8(hdbVar, j2, incVar, l, a85Var));
                        break;
                    }
                }
                break;
            default:
                an.h3(new i27(this.d, obj, this.b, this.e, this.c, this.f, this.g, (byte) 6));
                break;
        }
    }

    public /* synthetic */ z46(hdb hdbVar, boolean[] zArr, df dfVar, a85 a85Var, long j, inc incVar) {
        this.a = (byte) 2;
        this.d = hdbVar;
        this.e = zArr;
        this.b = dfVar;
        this.f = a85Var;
        this.c = j;
        this.g = incVar;
    }

    public /* synthetic */ z46(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
