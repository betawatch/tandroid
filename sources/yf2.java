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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf2 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yf2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01a6  */
    @Override // kfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                gg2 gg2Var = (gg2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                TL_account.Themes themes = (TL_account.Themes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (themes instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) themes;
                    gg2Var.c = tL_themes.hash;
                    gg2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = gg2Var.f().edit();
                    edit.clear();
                    edit.putLong("hash", gg2Var.c);
                    edit.putLong("lastReload", gg2Var.d);
                    edit.putInt("count", tL_themes.themes.size());
                    ArrayList arrayList2 = new ArrayList(tL_themes.themes.size());
                    for (int i = 0; i < tL_themes.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i);
                        uw3.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        j04 j04Var = new j04(gg2Var.currentAccount, tL_theme);
                        j04Var.p(0, null);
                        j04Var.p(1, null);
                        j04Var.n(0, null);
                        j04Var.n(1, null);
                        arrayList2.add(j04Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(themes instanceof TL_account.TL_themesNotModified)) {
                    hm.c3(new hb2(resultCallback, tL_error, (byte) 12));
                    arrayList = null;
                    if (r2) {
                        hm.c3(new lh((Object) gg2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = gg2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                hh2 hh2Var = (hh2) this.c;
                tnb tnbVar = (tnb) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    hh2Var.getMessagesController().Z3(updates, false);
                    break;
                } else {
                    hh2Var.getClass();
                    if (tL_error2 != null) {
                        tnbVar.setChecked(z2);
                        d41.b0(hh2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                m29 m29Var = (m29) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                w29 w29Var = m29Var.b;
                if (m29Var.n == iArr[0] && !m29Var.F) {
                    m29Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        fd4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = m29Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    w29Var.getClass();
                                    w29Var.d1(R.drawable.msg_warning, nd6.M0(2131751038, null), null);
                                    break;
                                }
                            }
                        }
                        m29Var.d = (byte) 0;
                        m29Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (w29Var.w0) {
                            w29Var.U0(str != null ? nd6.M0(2131751038, null) : null);
                            break;
                        } else if (str != null) {
                            w29Var.d1(R.drawable.msg_warning, nd6.M0(2131751038, null), null);
                            break;
                        }
                    } else {
                        byte b = m29Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    m29Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                m29Var.f = tL_exportedNoPaidMessagesToken;
                                m29Var.h = SystemClock.elapsedRealtime();
                                w29Var.setFreeLink(m29Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
