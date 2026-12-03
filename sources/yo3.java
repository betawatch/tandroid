// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ yo3(b61 b61Var, boolean z, int i, p71 p71Var, Runnable runnable, Context context, stb stbVar) {
        this.d = b61Var;
        this.b = z;
        this.c = i;
        this.e = p71Var;
        this.f = runnable;
        this.h = context;
        this.n = stbVar;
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
                dp3 dp3Var = (dp3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                jz4 jz4Var = (jz4) obj;
                dp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String r0 = DictationAsr.r0((mo3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new k7(dp3Var.h, dp3.R(str2), null, this.c, (z2 && str2.equals(r0)) ? true : z));
                    arrayList2.add(new ex2(dp3Var, str, str2, (byte) 10));
                    i++;
                    z = false;
                }
                jz4Var.h(arrayList, arrayList2);
                break;
            default:
                b61 b61Var = (b61) obj5;
                p71 p71Var = (p71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                stb stbVar = (stb) obj;
                b61Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                    TLRPC.GlobalPrivacySettings globalPrivacySettings = jx2.r(i2).Y;
                    setglobalprivacysettings.settings = globalPrivacySettings;
                    if (globalPrivacySettings == null) {
                        globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                        setglobalprivacysettings.settings = globalPrivacySettings;
                    }
                    globalPrivacySettings.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new go0(context, stbVar, b61Var, p71Var, runnable, (byte) 9));
                    break;
                } else {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new ga5(b61Var, p71Var, runnable, (byte) 13));
                    break;
                }
        }
    }

    public /* synthetic */ yo3(dp3 dp3Var, mo3 mo3Var, String str, String[] strArr, int i, boolean z, jz4 jz4Var) {
        this.d = dp3Var;
        this.e = mo3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = jz4Var;
    }
}
