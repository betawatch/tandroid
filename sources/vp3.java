// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ vp3(o61 o61Var, boolean z, int i, c81 c81Var, Runnable runnable, Context context, ayb aybVar) {
        this.d = o61Var;
        this.b = z;
        this.c = i;
        this.e = c81Var;
        this.f = runnable;
        this.h = context;
        this.n = aybVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        boolean z2 = this.b;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                zp3 zp3Var = (zp3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                p15 p15Var = (p15) obj;
                zp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String A0 = DictationAsr.A0((jp3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new m7(zp3Var.h, zp3.R(str2), null, this.c, (z2 && str2.equals(A0)) ? true : z));
                    arrayList2.add(new g33(zp3Var, str, str2, (byte) 8));
                    i++;
                    z = false;
                }
                p15Var.h(arrayList, arrayList2);
                break;
            default:
                o61 o61Var = (o61) obj5;
                c81 c81Var = (c81) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                ayb aybVar = (ayb) obj;
                o61Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                    TLRPC.GlobalPrivacySettings globalPrivacySettings = by2.r(i2).Y;
                    setglobalprivacysettings.settings = globalPrivacySettings;
                    if (globalPrivacySettings == null) {
                        globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                        setglobalprivacysettings.settings = globalPrivacySettings;
                    }
                    globalPrivacySettings.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new ro0(context, aybVar, o61Var, c81Var, runnable, (byte) 9));
                    break;
                } else {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new xc5(o61Var, c81Var, runnable, (byte) 13));
                    break;
                }
        }
    }

    public /* synthetic */ vp3(zp3 zp3Var, jp3 jp3Var, String str, String[] strArr, int i, boolean z, p15 p15Var) {
        this.d = zp3Var;
        this.e = jp3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = p15Var;
    }
}
