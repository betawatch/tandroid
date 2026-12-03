// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ xo3(a61 a61Var, boolean z, int i, o71 o71Var, Runnable runnable, Context context, stb stbVar) {
        this.d = a61Var;
        this.b = z;
        this.c = i;
        this.e = o71Var;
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
                cp3 cp3Var = (cp3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                iz4 iz4Var = (iz4) obj;
                cp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String q0 = DictationAsr.q0((lo3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new k7(cp3Var.h, cp3.R(str2), null, this.c, (z2 && str2.equals(q0)) ? true : z));
                    arrayList2.add(new dx2(cp3Var, str, str2, (byte) 10));
                    i++;
                    z = false;
                }
                iz4Var.h(arrayList, arrayList2);
                break;
            default:
                a61 a61Var = (a61) obj5;
                o71 o71Var = (o71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                stb stbVar = (stb) obj;
                a61Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                    TLRPC.GlobalPrivacySettings globalPrivacySettings = ix2.r(i2).Y;
                    setglobalprivacysettings.settings = globalPrivacySettings;
                    if (globalPrivacySettings == null) {
                        globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                        setglobalprivacysettings.settings = globalPrivacySettings;
                    }
                    globalPrivacySettings.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new fo0(context, stbVar, a61Var, o71Var, runnable, (byte) 9));
                    break;
                } else {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new fa5(a61Var, o71Var, runnable, (byte) 13));
                    break;
                }
        }
    }

    public /* synthetic */ xo3(cp3 cp3Var, lo3 lo3Var, String str, String[] strArr, int i, boolean z, iz4 iz4Var) {
        this.d = cp3Var;
        this.e = lo3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = iz4Var;
    }
}
