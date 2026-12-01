// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf2 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vf2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01a6  */
    @Override // lhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                dg2 dg2Var = (dg2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                TL_account.Themes themes = (TL_account.Themes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (themes instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) themes;
                    dg2Var.c = tL_themes.hash;
                    dg2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = dg2Var.f().edit();
                    edit.clear();
                    edit.putLong("hash", dg2Var.c);
                    edit.putLong("lastReload", dg2Var.d);
                    edit.putInt("count", tL_themes.themes.size());
                    ArrayList arrayList2 = new ArrayList(tL_themes.themes.size());
                    for (int i = 0; i < tL_themes.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i);
                        zw3.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        n04 n04Var = new n04(dg2Var.currentAccount, tL_theme);
                        n04Var.p(0, null);
                        n04Var.p(1, null);
                        n04Var.n(0, null);
                        n04Var.n(1, null);
                        arrayList2.add(n04Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(themes instanceof TL_account.TL_themesNotModified)) {
                    gl.d3(new kb2(resultCallback, tL_error, (byte) 10));
                    arrayList = null;
                    if (r2) {
                        gl.d3(new kg((Object) dg2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = dg2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                eh2 eh2Var = (eh2) this.c;
                vpb vpbVar = (vpb) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    eh2Var.getMessagesController().Y3(updates, false);
                    break;
                } else {
                    eh2Var.getClass();
                    if (tL_error2 != null) {
                        vpbVar.setChecked(z2);
                        p31.b0(eh2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                n49 n49Var = (n49) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                x49 x49Var = n49Var.b;
                if (n49Var.n == iArr[0] && !n49Var.F) {
                    n49Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        ae4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = n49Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    x49Var.getClass();
                                    x49Var.d1(R.drawable.msg_warning, ve6.M0(2131751062, null), null);
                                    break;
                                }
                            }
                        }
                        n49Var.d = (byte) 0;
                        n49Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (x49Var.w0) {
                            x49Var.U0(str != null ? ve6.M0(2131751062, null) : null);
                            break;
                        } else if (str != null) {
                            x49Var.d1(R.drawable.msg_warning, ve6.M0(2131751062, null), null);
                            break;
                        }
                    } else {
                        byte b = n49Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    n49Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                n49Var.f = tL_exportedNoPaidMessagesToken;
                                n49Var.h = SystemClock.elapsedRealtime();
                                x49Var.setFreeLink(n49Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
