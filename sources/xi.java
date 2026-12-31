// default package

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xi(int i, rh0 rh0Var, e eVar, nge ngeVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = rh0Var;
        this.e = eVar;
        this.d = ngeVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0129, code lost:
    
        r0 = false;
     */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, jxb jxbVar) {
        String str;
        long j;
        boolean z;
        long j2;
        long j3;
        String str2;
        String str3;
        boolean z2;
        byte b = this.a;
        int i = this.b;
        boolean z3 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                bf bfVar = (bf) obj2;
                e eVar = (e) obj;
                if (jxbVar != null) {
                    pm.h3(new ee(bfVar, (byte) 3));
                    break;
                } else {
                    pm.h3(new ua7((Object) sharedPreferences, tLObject, (Object) bfVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                pm.h3(new rg(obj3, obj2, (Object) jxbVar, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                pm.h3(new rg(obj3, (Object) tLObject, this.b, obj2, obj, (Object) jxbVar, (byte) 3));
                break;
            case 3:
                pm.h3(new ua7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str4 = LaunchActivity.I1;
                pm.i3(new ua7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 19), 2L);
                break;
            case 5:
                cw6 cw6Var = (cw6) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (tLObject == null) {
                    pm.h3(new ut6(cw6Var, str6, (byte) 2));
                    break;
                } else {
                    nwb nwbVar = (nwb) tLObject;
                    if (i != -1 && !nwbVar.lang_code.equals(str5)) {
                        cw6Var.getMessagesStorage().a.b(new ut6(cw6Var, str6, (byte) 1));
                        break;
                    } else {
                        byte b2 = 12;
                        cw6Var.getMessagesStorage().a.b(new dk6(cw6Var, nwbVar, str6, b2));
                        pm.h3(new rv6(cw6Var, b2));
                        break;
                    }
                }
                break;
            case 6:
                gg7 gg7Var = (gg7) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                int i2 = gg7Var.u2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str9 = "proxy_dialog";
                    if (tLObject instanceof kkd) {
                        gg7Var.r2 = ((kkd) tLObject).expires;
                        pm.h3(new xa7(gg7Var, (byte) 11));
                        z = true;
                        str = "proxy_dialog";
                        j = 0;
                    } else if (tLObject instanceof jkd) {
                        jkd jkdVar = (jkd) tLObject;
                        bnc bncVar = jkdVar.peer;
                        if (bncVar == null) {
                            str2 = "proxy_dialog";
                            str3 = str8;
                            j3 = 0;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            j3 = bncVar.user_id;
                            if (j3 != 0) {
                                str2 = "proxy_dialog";
                            } else {
                                long j4 = bncVar.chat_id;
                                if (j4 != 0) {
                                    j3 = -j4;
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= jkdVar.chats.size()) {
                                            str2 = str9;
                                            break;
                                        } else {
                                            iqb iqbVar = jkdVar.chats.get(i4);
                                            str2 = str9;
                                            if (iqbVar.id != jkdVar.peer.chat_id) {
                                                i4++;
                                                str9 = str2;
                                            } else if (iqbVar.kicked || iqbVar.restricted) {
                                                z2 = true;
                                            }
                                        }
                                    }
                                    z3 = z2;
                                } else {
                                    str2 = "proxy_dialog";
                                    j3 = -bncVar.channel_id;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < jkdVar.chats.size()) {
                                            iqb iqbVar2 = jkdVar.chats.get(i5);
                                            str3 = str8;
                                            if (iqbVar2.id != jkdVar.peer.channel_id) {
                                                i5++;
                                                str8 = str3;
                                            } else if (iqbVar2.kicked || iqbVar2.restricted) {
                                                z3 = true;
                                            }
                                        } else {
                                            str3 = str8;
                                        }
                                    }
                                    z3 = false;
                                }
                            }
                            str3 = str8;
                        }
                        gg7Var.x2 = j3;
                        if (jkdVar.proxy) {
                            gg7Var.y2 = 0;
                        } else if (TextUtils.isEmpty(jkdVar.psa_type)) {
                            gg7Var.y2 = 2;
                        } else {
                            gg7Var.y2 = 1;
                            gg7Var.A2 = jkdVar.psa_type;
                        }
                        gg7Var.B2 = of4.r(str7, str3);
                        gg7Var.z2 = jkdVar.psa_message;
                        gg7Var.r2 = jkdVar.expires;
                        SharedPreferences.Editor edit = gg7.g1().edit();
                        str = str2;
                        edit.putLong(str, gg7Var.x2);
                        edit.putString("proxyDialogAddress", gg7Var.B2);
                        edit.putInt("promo_dialog_type", gg7Var.y2);
                        String str10 = gg7Var.z2;
                        if (str10 != null) {
                            edit.putString("promo_psa_message", str10);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str11 = gg7Var.A2;
                        if (str11 != null) {
                            edit.putString("promo_psa_type", str11);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", gg7Var.r2);
                        edit.commit();
                        pm.h3(new a27(gg7Var, jkdVar, (byte) 14));
                        if (z3) {
                            j = j2;
                        } else {
                            j = j2;
                            pm.h3(new bb7((Object) gg7Var, j3, (Object) jkdVar, i3, (byte) 9));
                        }
                        z = z3;
                    } else {
                        str = "proxy_dialog";
                        j = 0;
                        gg7Var.r2 = gg7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z = true;
                    }
                    if (z) {
                        gg7Var.x2 = j;
                        gg7.g1().edit().putLong(str, gg7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", gg7Var.r2).commit();
                        gg7Var.t2 = 0;
                        gg7Var.s2 = false;
                        pm.h3(new je7(gg7Var, (byte) 15));
                        break;
                    }
                }
                break;
            case 7:
                rh0 rh0Var = (rh0) obj3;
                e eVar2 = (e) obj;
                nge ngeVar = (nge) obj2;
                if (!(tLObject instanceof g8d)) {
                    if (jxbVar != null) {
                        pm.h3(new l76(i, jxbVar, eVar2, ngeVar));
                        break;
                    }
                } else {
                    gg7.w1(i).d4((g8d) tLObject, false);
                    pm.h3(rh0Var);
                    break;
                }
                break;
            case 8:
                pm.h3(new ua7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                tla tlaVar = (tla) obj3;
                y8e y8eVar = (y8e) obj;
                pm.h3(new qj0((bf[]) obj2, (byte) 9));
                int i6 = this.b;
                if (jxbVar != null) {
                    pm.h3(new mga((Object) tlaVar, i6, (Object) jxbVar, (Object) y8eVar, (byte) 2));
                    break;
                } else {
                    gg7.w1(i6).d4((g8d) tLObject, false);
                    break;
                }
            default:
                j9e j9eVar = (j9e) obj2;
                kv0 kv0Var = (kv0) obj;
                if (jxbVar != null && nf4.r(jxbVar.text) && obj3 != null) {
                    nf4.n(i).u(new Object[]{j9eVar, kv0Var}, obj3);
                    break;
                } else {
                    kv0Var.run(tLObject, jxbVar);
                    break;
                }
        }
    }

    public /* synthetic */ xi(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ xi(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ xi(LaunchActivity launchActivity, Uri uri, int i, bf bfVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = bfVar;
    }
}
