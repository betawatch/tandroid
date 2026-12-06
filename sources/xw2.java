// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xw2(xl3 xl3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = xl3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                nx2 nx2Var = (nx2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (j21.a) {
                    if4.b("sync contacts by alert");
                }
                nx2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                xl3 xl3Var = (xl3) obj2;
                Activity activity = (Activity) obj;
                if (xl3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    xl3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        xl3Var.B0 = true;
                        if (!z || !hv7.z0(activity)) {
                            if (!z2 || !xl3Var.W1 || !xl3Var.getUserConfig().V || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    xl3Var.B2(true);
                                    break;
                                } else if (activity instanceof xh0) {
                                    wd x = ((xh0) activity).x(R.raw.permission_request_folder, fg6.M0(2131746974, null));
                                    xl3Var.V1 = x;
                                    xl3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                wd wdVar = xj.v(activity, new ui3(xl3Var, b2)).a;
                                xl3Var.V1 = wdVar;
                                xl3Var.showDialog(wdVar);
                                break;
                            }
                        } else {
                            h4f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new f82(new yy1((Object) xl3Var, (Object) activity, (byte) 13), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                fkc fkcVar = (fkc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.m("getSecretPhrase: no server backup!");
                        fkcVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.S("getSecretPhrase: exportSecretPhrase through password request");
                        y78.a(cVar.a, new ub((byte) 5), null, null, null, new tp0(cVar, fkcVar, b3), this.c, this.d, new k54((sk4) null, !z ? null : new f65(cVar, fkcVar)));
                        break;
                    }
                } else {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    s75 s75Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    t62 t62Var = new t62(cVar, fkcVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        s75Var.getClass();
                        p = s75.p(bArr);
                    }
                    s75.i.execute(new mg2(s75Var, s75Var.l(), p, true, (mkc) t62Var));
                    break;
                }
        }
    }

    public /* synthetic */ xw2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
