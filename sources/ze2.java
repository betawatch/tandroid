// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze2 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ze2(boolean z, z77 z77Var, fbf fbfVar) {
        this.a = (byte) 3;
        this.b = z;
        this.c = z77Var;
        this.d = fbfVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01cd  */
    @Override // rjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                gf2 gf2Var = (gf2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                ifd ifdVar = (ifd) obj;
                jxb jxbVar = (jxb) obj2;
                if (ifdVar instanceof jfd) {
                    jfd jfdVar = (jfd) ifdVar;
                    gf2Var.c = jfdVar.hash;
                    gf2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = gf2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", gf2Var.getUserConfig().e());
                    edit.putLong("hash", gf2Var.c);
                    edit.putLong("lastReload", gf2Var.d);
                    edit.putInt("count", jfdVar.themes.size());
                    ArrayList arrayList2 = new ArrayList(jfdVar.themes.size());
                    for (int i = 0; i < jfdVar.themes.size(); i++) {
                        c1d c1dVar = jfdVar.themes.get(i);
                        wx3.k(c1dVar.emoticon);
                        SerializedData serializedData = new SerializedData(c1dVar.getObjectSize());
                        c1dVar.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        e14 e14Var = new e14(gf2Var.currentAccount, c1dVar);
                        e14Var.q(0, null);
                        e14Var.q(1, null);
                        e14Var.o(0, null);
                        e14Var.o(1, null);
                        arrayList2.add(e14Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(ifdVar instanceof kfd)) {
                    pm.h3(new sa2(resultCallback, jxbVar, (byte) 11));
                    arrayList = null;
                    if (r2) {
                        pm.h3(new gi((Object) gf2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = gf2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                ig2 ig2Var = (ig2) this.c;
                rre rreVar = (rre) this.d;
                boolean z2 = this.b;
                g8d g8dVar = (g8d) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (g8dVar != null) {
                    ig2Var.getMessagesController().d4(g8dVar, false);
                    break;
                } else {
                    ig2Var.getClass();
                    if (jxbVar2 != null) {
                        rreVar.setChecked(z2);
                        j41.b0(ig2Var).f0(jxbVar2, false);
                        break;
                    }
                }
                break;
            case 2:
                x49 x49Var = (x49) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                rxb rxbVar = (rxb) obj;
                jxb jxbVar3 = (jxb) obj2;
                h59 h59Var = x49Var.b;
                if (x49Var.n == iArr[0] && !x49Var.I) {
                    x49Var.n = 0;
                    if (rxbVar == null) {
                        String str = jxbVar3 != null ? jxbVar3.text : null;
                        qe4.d("QrShare: exportNoPaidMessagesToken " + str);
                        rxb rxbVar2 = x49Var.f;
                        if (rxbVar2 != null) {
                            if ((rxbVar2.expires != 0) == z3) {
                                if (str != null) {
                                    h59Var.getClass();
                                    h59Var.d1(R.drawable.msg_warning, rf6.M0(2131751028, null), null);
                                    break;
                                }
                            }
                        }
                        x49Var.d = (byte) 0;
                        x49Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (h59Var.z0) {
                            h59Var.U0(str != null ? rf6.M0(2131751028, null) : null);
                            break;
                        } else if (str != null) {
                            h59Var.d1(R.drawable.msg_warning, rf6.M0(2131751028, null), null);
                            break;
                        }
                    } else {
                        byte b = x49Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (rxbVar.expires == 0) {
                                    x49Var.f().edit().putString("qrNoPaidToken", rxbVar.token).putString("qrNoPaidUrl", rxbVar.url).apply();
                                }
                                x49Var.f = rxbVar;
                                x49Var.h = SystemClock.elapsedRealtime();
                                h59Var.setFreeLink(x49Var.d(rxbVar));
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                boolean z4 = this.b;
                z77 z77Var = (z77) this.c;
                fbf fbfVar = (fbf) this.d;
                String str2 = (String) obj;
                Float f = (Float) obj2;
                if (str2 != null && !z4) {
                    z77Var.k.originalLanguage = str2;
                }
                fbfVar.a(str2, f);
                break;
        }
    }

    public /* synthetic */ ze2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }
}
