// default package

import android.app.Activity;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zv2(yk3 yk3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = yk3Var;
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
                pw2 pw2Var = (pw2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (r11.a) {
                    ae4.b("sync contacts by alert");
                }
                pw2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                break;
            case 1:
                yk3 yk3Var = (yk3) obj2;
                Activity activity = (Activity) obj;
                if (yk3Var.getParentActivity() != null) {
                    byte b2 = 0;
                    yk3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        yk3Var.B0 = true;
                        if (!z || !xs7.z0(activity)) {
                            if (!z2 || !yk3Var.W1 || !yk3Var.getUserConfig().V || !activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                                if (!z3 || !activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    yk3Var.B2(true);
                                    break;
                                } else if (activity instanceof eh0) {
                                    hd x = ((eh0) activity).x(R.raw.permission_request_folder, ve6.M0(2131747018, null));
                                    yk3Var.V1 = x;
                                    yk3Var.showDialog(x);
                                    break;
                                }
                            } else {
                                hd hdVar = ij.v(activity, new vh3(yk3Var, b2)).a;
                                yk3Var.V1 = hdVar;
                                yk3Var.showDialog(hdVar);
                                break;
                            }
                        } else {
                            j1f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new n72(new gy1((Object) yk3Var, (Object) activity, (byte) 13), (byte) 3));
                            break;
                        }
                    }
                }
                break;
            default:
                c cVar = (c) obj2;
                lhc lhcVar = (lhc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                byte b3 = 2;
                if (!cVar.c.f(tL_walletState.public_key)) {
                    if (!tL_walletState.backup_enabled) {
                        c.m("getSecretPhrase: no server backup!");
                        lhcVar.a(null, "NO_LOCAL_BACKUP");
                        break;
                    } else {
                        c.S("getSecretPhrase: exportSecretPhrase through password request");
                        q58.a(cVar.a, new rb((byte) 5), null, null, null, new bp0(cVar, lhcVar, b3), this.c, this.d, new l44((ql4) null, !z ? null : new w45(cVar, lhcVar)));
                        break;
                    }
                } else {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    j65 j65Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    b62 b62Var = new b62(cVar, lhcVar, z, b3);
                    if (bArr == null) {
                        p = "";
                    } else {
                        j65Var.getClass();
                        p = j65.p(bArr);
                    }
                    j65.i.execute(new uf2(j65Var, j65Var.l(), p, true, (shc) b62Var));
                    break;
                }
        }
    }

    public /* synthetic */ zv2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
