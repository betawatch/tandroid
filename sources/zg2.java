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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg2 implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zg2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3  */
    @Override // smc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                hh2 hh2Var = (hh2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                TL_account.Themes themes = (TL_account.Themes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (themes instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) themes;
                    hh2Var.c = tL_themes.hash;
                    hh2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = hh2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", hh2Var.getUserConfig().e());
                    edit.putLong("hash", hh2Var.c);
                    edit.putLong("lastReload", hh2Var.d);
                    edit.putInt("count", tL_themes.themes.size());
                    ArrayList arrayList2 = new ArrayList(tL_themes.themes.size());
                    for (int i = 0; i < tL_themes.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i);
                        ry3.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        f24 f24Var = new f24(hh2Var.currentAccount, tL_theme);
                        f24Var.p(0, null);
                        f24Var.p(1, null);
                        f24Var.n(0, null);
                        f24Var.n(1, null);
                        arrayList2.add(f24Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(themes instanceof TL_account.TL_themesNotModified)) {
                    bm.f3(new kc2(resultCallback, tL_error, (byte) 9));
                    arrayList = null;
                    if (r2) {
                        bm.f3(new fh((Object) hh2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = hh2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                ji2 ji2Var = (ji2) this.c;
                yub yubVar = (yub) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ji2Var.getMessagesController().Z3(updates, false);
                    break;
                } else {
                    ji2Var.getClass();
                    if (tL_error2 != null) {
                        yubVar.setChecked(z2);
                        m41.b0(ji2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                a99 a99Var = (a99) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                k99 k99Var = a99Var.b;
                if (a99Var.n == iArr[0] && !a99Var.F) {
                    a99Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        cg4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = a99Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    k99Var.getClass();
                                    k99Var.d1(R.drawable.msg_warning, ii6.M0(2131751064, null), null);
                                    break;
                                }
                            }
                        }
                        a99Var.d = (byte) 0;
                        a99Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (k99Var.w0) {
                            k99Var.U0(str != null ? ii6.M0(2131751064, null) : null);
                            break;
                        } else if (str != null) {
                            k99Var.d1(R.drawable.msg_warning, ii6.M0(2131751064, null), null);
                            break;
                        }
                    } else {
                        byte b = a99Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    a99Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                a99Var.f = tL_exportedNoPaidMessagesToken;
                                a99Var.h = SystemClock.elapsedRealtime();
                                k99Var.setFreeLink(a99Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
