// default package

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.webkit.JsPromptResult;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        nrf nrfVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nm.x1((EditText) obj2);
                nm.x1((EditText) obj);
                break;
            case 1:
                ov2 ov2Var = (ov2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    ov2Var.accept(Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                e eVar = (e) obj2;
                DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) obj;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(dialogInterface);
                }
                eVar.onDialogDismiss((Dialog) dialogInterface);
                if (dialogInterface == eVar.visibleDialog) {
                    eVar.visibleDialog = null;
                    break;
                }
                break;
            case 3:
                e eVar2 = (e) obj2;
                ai0 ai0Var = (ai0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (ai0Var != null && (runnable = ai0Var.b) != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                vx9 vx9Var = (vx9) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    vx9Var.run();
                    break;
                }
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                bw0 bw0Var = (bw0) obj;
                if (!zArr[0]) {
                    bw0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                yv0 yv0Var = (yv0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    yv0Var.a(null);
                    break;
                }
                break;
            case 7:
                ((Runnable) obj).run();
                ((hx0) obj2).g0 = null;
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) obj2;
                JsPromptResult jsPromptResult = (JsPromptResult) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    jsPromptResult.cancel();
                    break;
                }
                break;
            case 9:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj2;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(1, new Intent().putExtra("error", ((TLRPC.TL_error) obj).text));
                externalActionActivity.finish();
                break;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                ze zeVar = (ze) obj;
                String str = LaunchActivity.I1;
                if (zeVar == launchActivity.J0) {
                    ActionBarLayout actionBarLayout = launchActivity.s0;
                    e lastFragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                    try {
                        String str2 = ki6.D0().B.c;
                        if (lastFragment != null) {
                            n41 Q = u41.b0(lastFragment).Q(R.raw.msg_translate, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", str2.equals("en") ? launchActivity.M0 : launchActivity.L0));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            n41 Q2 = new u41(h31.a(launchActivity), null).Q(R.raw.msg_translate, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", str2.equals("en") ? launchActivity.M0 : launchActivity.L0));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                    launchActivity.J0 = null;
                } else if (zeVar == launchActivity.H0) {
                    gj7.g1();
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    yv7.e().k(yv7.J4, new Object[0]);
                    launchActivity.H0 = null;
                }
                launchActivity.G0.remove(zeVar);
                break;
            case 11:
                x77 x77Var = (x77) obj2;
                if (!((boolean[]) obj)[0]) {
                    x77Var.Q();
                    break;
                }
                break;
            case 12:
                gn1 gn1Var = (gn1) obj;
                if (!((boolean[]) obj2)[0]) {
                    gn1Var.run();
                    break;
                }
                break;
            case 13:
                qb8 qb8Var = (qb8) obj;
                if (!((boolean[]) obj2)[0]) {
                    qb8Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 14:
                l8a l8aVar = (l8a) obj2;
                if (!((boolean[]) obj)[0]) {
                    l8aVar.a(true);
                }
                l8aVar.x = null;
                break;
            case 15:
                ((boolean[]) obj2)[0] = true;
                Runnable runnable2 = ((Runnable[]) obj)[0];
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 16:
                sca scaVar = (sca) obj2;
                if (!((boolean[]) obj)[0]) {
                    scaVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 17:
                lhf lhfVar = (lhf) obj2;
                if (!((boolean[]) obj)[0]) {
                    lhfVar.x0.b();
                    break;
                }
                break;
            default:
                qzc qzcVar = (qzc) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (qzcVar != null) {
                        nrfVar = new nrf(qzcVar);
                    } else {
                        nrfVar = new nrf(wallettransactionpeeruser.address);
                        nrfVar.I0(wallettransactionpeeruser.domain);
                    }
                    T.presentFragment(nrfVar);
                    break;
                }
                break;
        }
    }
}
