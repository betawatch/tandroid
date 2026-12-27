// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi2 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wi2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3  */
    @Override // xfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                ej2 ej2Var = (ej2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                lgc lgcVar = (lgc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (lgcVar instanceof mgc) {
                    mgc mgcVar = (mgc) lgcVar;
                    ej2Var.c = mgcVar.hash;
                    ej2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = ej2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", ej2Var.getUserConfig().e());
                    edit.putLong("hash", ej2Var.c);
                    edit.putLong("lastReload", ej2Var.d);
                    edit.putInt("count", mgcVar.themes.size());
                    ArrayList arrayList2 = new ArrayList(mgcVar.themes.size());
                    for (int i = 0; i < mgcVar.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = mgcVar.themes.get(i);
                        o24.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        a64 a64Var = new a64(ej2Var.currentAccount, tL_theme);
                        a64Var.q(0, null);
                        a64Var.q(1, null);
                        a64Var.o(0, null);
                        a64Var.o(1, null);
                        arrayList2.add(a64Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(lgcVar instanceof ngc)) {
                    an.h3(new be2(resultCallback, tL_error, (byte) 11));
                    arrayList = null;
                    if (r2) {
                        an.h3(new fi((Object) ej2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = ej2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                gk2 gk2Var = (gk2) this.c;
                ymd ymdVar = (ymd) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    gk2Var.getMessagesController().f4(updates, false);
                    break;
                } else {
                    gk2Var.getClass();
                    if (tL_error2 != null) {
                        ymdVar.setChecked(z2);
                        w51.b0(gk2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                mg9 mg9Var = (mg9) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                wg9 wg9Var = mg9Var.b;
                if (mg9Var.n == iArr[0] && !mg9Var.I) {
                    mg9Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        lk4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = mg9Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    wg9Var.getClass();
                                    wg9Var.d1(R.drawable.msg_warning, oo6.M0(2131751028, null), null);
                                    break;
                                }
                            }
                        }
                        mg9Var.d = (byte) 0;
                        mg9Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (wg9Var.z0) {
                            wg9Var.U0(str != null ? oo6.M0(2131751028, null) : null);
                            break;
                        } else if (str != null) {
                            wg9Var.d1(R.drawable.msg_warning, oo6.M0(2131751028, null), null);
                            break;
                        }
                    } else {
                        byte b = mg9Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    mg9Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                mg9Var.f = tL_exportedNoPaidMessagesToken;
                                mg9Var.h = SystemClock.elapsedRealtime();
                                wg9Var.setFreeLink(mg9Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
