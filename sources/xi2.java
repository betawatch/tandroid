// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi2 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xi2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3  */
    @Override // jhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                fj2 fj2Var = (fj2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                thc thcVar = (thc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (thcVar instanceof uhc) {
                    uhc uhcVar = (uhc) thcVar;
                    fj2Var.c = uhcVar.hash;
                    fj2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = fj2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", fj2Var.getUserConfig().e());
                    edit.putLong("hash", fj2Var.c);
                    edit.putLong("lastReload", fj2Var.d);
                    edit.putInt("count", uhcVar.themes.size());
                    ArrayList arrayList2 = new ArrayList(uhcVar.themes.size());
                    for (int i = 0; i < uhcVar.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = uhcVar.themes.get(i);
                        p24.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        b64 b64Var = new b64(fj2Var.currentAccount, tL_theme);
                        b64Var.q(0, null);
                        b64Var.q(1, null);
                        b64Var.o(0, null);
                        b64Var.o(1, null);
                        arrayList2.add(b64Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(thcVar instanceof vhc)) {
                    an.h3(new ce2(resultCallback, tL_error, (byte) 11));
                    arrayList = null;
                    if (r2) {
                        an.h3(new fi((Object) fj2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = fj2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                hk2 hk2Var = (hk2) this.c;
                hod hodVar = (hod) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    hk2Var.getMessagesController().f4(updates, false);
                    break;
                } else {
                    hk2Var.getClass();
                    if (tL_error2 != null) {
                        hodVar.setChecked(z2);
                        x51.b0(hk2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                lh9 lh9Var = (lh9) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                vh9 vh9Var = lh9Var.b;
                if (lh9Var.n == iArr[0] && !lh9Var.I) {
                    lh9Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        mk4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = lh9Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    vh9Var.getClass();
                                    vh9Var.d1(R.drawable.msg_warning, qo6.M0(2131751028, null), null);
                                    break;
                                }
                            }
                        }
                        lh9Var.d = (byte) 0;
                        lh9Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (vh9Var.z0) {
                            vh9Var.U0(str != null ? qo6.M0(2131751028, null) : null);
                            break;
                        } else if (str != null) {
                            vh9Var.d1(R.drawable.msg_warning, qo6.M0(2131751028, null), null);
                            break;
                        }
                    } else {
                        byte b = lh9Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    lh9Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                lh9Var.f = tL_exportedNoPaidMessagesToken;
                                lh9Var.h = SystemClock.elapsedRealtime();
                                vh9Var.setFreeLink(lh9Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
