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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        e2d e2dVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ul.v1((EditText) obj2);
                ul.v1((EditText) obj);
                break;
            case 1:
                pv2 pv2Var = (pv2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    pv2Var.accept(Boolean.FALSE);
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
                eh0 eh0Var = (eh0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (eh0Var != null && (runnable = eh0Var.b) != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                bu buVar = (bu) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    buVar.run();
                    break;
                }
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                ov0 ov0Var = (ov0) obj;
                if (!zArr[0]) {
                    ov0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                lv0 lv0Var = (lv0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    lv0Var.a(null);
                    break;
                }
                break;
            case 7:
                ((Runnable) obj).run();
                ((uw0) obj2).d0 = null;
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
                wd wdVar = (wd) obj;
                String str = LaunchActivity.C1;
                if (wdVar == launchActivity.G0) {
                    ActionBarLayout actionBarLayout = launchActivity.p0;
                    e lastFragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                    try {
                        String str2 = fg6.D0().B.c;
                        if (lastFragment != null) {
                            z31 Q = h41.b0(lastFragment).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752519, "ChangeLanguageLater", str2.equals("en") ? launchActivity.J0 : launchActivity.I0));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            z31 Q2 = new h41(s21.a(launchActivity), null).Q(R.raw.msg_translate, 36, LaunchActivity.T(2131752519, "ChangeLanguageLater", str2.equals("en") ? launchActivity.J0 : launchActivity.I0));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                    launchActivity.G0 = null;
                } else if (wdVar == launchActivity.E0) {
                    qh7.e1();
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    yt7.e().k(yt7.F4, new Object[0]);
                    launchActivity.E0 = null;
                }
                launchActivity.D0.remove(wdVar);
                break;
            case 11:
                g67 g67Var = (g67) obj2;
                if (!((boolean[]) obj)[0]) {
                    g67Var.Q();
                    break;
                }
                break;
            case 12:
                nn1 nn1Var = (nn1) obj;
                if (!((boolean[]) obj2)[0]) {
                    nn1Var.run();
                    break;
                }
                break;
            case 13:
                t98 t98Var = (t98) obj;
                if (!((boolean[]) obj2)[0]) {
                    t98Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 14:
                g7a g7aVar = (g7a) obj2;
                if (!((boolean[]) obj)[0]) {
                    g7aVar.a(true);
                }
                g7aVar.x = null;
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
                tba tbaVar = (tba) obj2;
                if (!((boolean[]) obj)[0]) {
                    tbaVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 17:
                msc mscVar = (msc) obj2;
                if (!((boolean[]) obj)[0]) {
                    mscVar.u0.b();
                    break;
                }
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (user != null) {
                        e2dVar = new e2d(user);
                    } else {
                        e2dVar = new e2d(wallettransactionpeeruser.address);
                        e2dVar.A0(wallettransactionpeeruser.domain);
                    }
                    S.presentFragment(e2dVar);
                    break;
                }
                break;
        }
    }
}
