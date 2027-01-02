// default package

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wi(int i, qh0 qh0Var, e eVar, vge vgeVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = qh0Var;
        this.e = eVar;
        this.d = vgeVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x011b, code lost:
    
        if (r2.restricted == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0149, code lost:
    
        if (r2.restricted == false) goto L38;
     */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, bvb bvbVar) {
        String str;
        String str2;
        long j;
        boolean z;
        long j2;
        long j3;
        String str3;
        byte b = this.a;
        byte b2 = 11;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                bf bfVar = (bf) obj2;
                e eVar = (e) obj;
                if (bvbVar != null) {
                    pm.h3(new ee(bfVar, (byte) 3));
                    break;
                } else {
                    pm.h3(new h87((Object) sharedPreferences, tLObject, (Object) bfVar, this.b, (Object) eVar, (byte) 1));
                    break;
                }
            case 1:
                pm.h3(new ug(obj3, obj2, (Object) bvbVar, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                pm.h3(new ug(obj3, (Object) tLObject, this.b, obj2, obj, (Object) bvbVar, (byte) 3));
                break;
            case 3:
                pm.h3(new h87(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str4 = LaunchActivity.I1;
                pm.i3(new h87(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 19), 2L);
                break;
            case 5:
                ut6 ut6Var = (ut6) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (tLObject == null) {
                    pm.h3(new mr6(ut6Var, str6, (byte) 2));
                    break;
                } else {
                    ttb ttbVar = (ttb) tLObject;
                    if (i != -1 && !ttbVar.lang_code.equals(str5)) {
                        ut6Var.getMessagesStorage().a.b(new mr6(ut6Var, str6, (byte) 1));
                        break;
                    } else {
                        ut6Var.getMessagesStorage().a.b(new yh6(ut6Var, ttbVar, str6, b2));
                        pm.h3(new kt6(ut6Var, (byte) 12));
                        break;
                    }
                }
                break;
            case 6:
                rd7 rd7Var = (rd7) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                int i2 = rd7Var.u2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str9 = "proxyDialogAddress";
                    if (tLObject instanceof okd) {
                        rd7Var.r2 = ((okd) tLObject).expires;
                        pm.h3(new i87(rd7Var, b2));
                        z = true;
                        str = "proxyDialogAddress";
                        str2 = "proxy_dialog";
                        j = 0;
                    } else if (tLObject instanceof nkd) {
                        nkd nkdVar = (nkd) tLObject;
                        ylc ylcVar = nkdVar.peer;
                        if (ylcVar == null) {
                            str3 = "proxyDialogAddress";
                            z = false;
                            j3 = 0;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            j3 = ylcVar.user_id;
                            if (j3 == 0) {
                                long j4 = ylcVar.chat_id;
                                if (j4 != 0) {
                                    j3 = -j4;
                                    int i4 = 0;
                                    while (i4 < nkdVar.chats.size()) {
                                        jlb jlbVar = nkdVar.chats.get(i4);
                                        str3 = str9;
                                        if (jlbVar.id == nkdVar.peer.chat_id) {
                                            if (!jlbVar.kicked) {
                                                break;
                                            }
                                            z = true;
                                        } else {
                                            i4++;
                                            str9 = str3;
                                        }
                                    }
                                } else {
                                    str3 = "proxyDialogAddress";
                                    j3 = -ylcVar.channel_id;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < nkdVar.chats.size()) {
                                            jlb jlbVar2 = nkdVar.chats.get(i5);
                                            if (jlbVar2.id != nkdVar.peer.channel_id) {
                                                i5++;
                                            } else if (!jlbVar2.kicked) {
                                                break;
                                            }
                                        }
                                    }
                                    z = false;
                                }
                            }
                            str3 = str9;
                            z = false;
                        }
                        rd7Var.x2 = j3;
                        if (nkdVar.proxy) {
                            rd7Var.y2 = 0;
                        } else if (TextUtils.isEmpty(nkdVar.psa_type)) {
                            rd7Var.y2 = 2;
                        } else {
                            rd7Var.y2 = 1;
                            rd7Var.A2 = nkdVar.psa_type;
                        }
                        rd7Var.B2 = vd4.r(str7, str8);
                        rd7Var.z2 = nkdVar.psa_message;
                        rd7Var.r2 = nkdVar.expires;
                        SharedPreferences.Editor edit = rd7.g1().edit();
                        edit.putLong("proxy_dialog", rd7Var.x2);
                        str = str3;
                        edit.putString(str, rd7Var.B2);
                        edit.putInt("promo_dialog_type", rd7Var.y2);
                        String str10 = rd7Var.z2;
                        if (str10 != null) {
                            edit.putString("promo_psa_message", str10);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str11 = rd7Var.A2;
                        if (str11 != null) {
                            edit.putString("promo_psa_type", str11);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", rd7Var.r2);
                        edit.commit();
                        pm.h3(new tz6(rd7Var, nkdVar, (byte) 14));
                        str2 = "proxy_dialog";
                        if (z) {
                            j = j2;
                        } else {
                            j = j2;
                            pm.h3(new o87((Object) rd7Var, j3, (Object) nkdVar, i3, (byte) 9));
                        }
                    } else {
                        str = "proxyDialogAddress";
                        str2 = "proxy_dialog";
                        j = 0;
                        rd7Var.r2 = rd7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z = true;
                    }
                    if (z) {
                        rd7Var.x2 = j;
                        rd7.g1().edit().putLong(str2, rd7Var.x2).remove(str).putInt("nextPromoInfoCheckTime", rd7Var.r2).commit();
                        rd7Var.t2 = 0;
                        rd7Var.s2 = false;
                        pm.h3(new vb7(rd7Var, (byte) 15));
                        break;
                    }
                }
                break;
            case 7:
                qh0 qh0Var = (qh0) obj3;
                e eVar2 = (e) obj;
                vge vgeVar = (vge) obj2;
                if (!(tLObject instanceof k8d)) {
                    if (bvbVar != null) {
                        pm.h3(new g56(i, bvbVar, eVar2, vgeVar));
                        break;
                    }
                } else {
                    rd7.w1(i).d4((k8d) tLObject, false);
                    pm.h3(qh0Var);
                    break;
                }
                break;
            case 8:
                pm.h3(new h87((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                yga ygaVar = (yga) obj3;
                d9e d9eVar = (d9e) obj;
                pm.h3(new pj0((bf[]) obj2, (byte) 9));
                int i6 = this.b;
                if (bvbVar != null) {
                    pm.h3(new yba((Object) ygaVar, i6, (Object) bvbVar, (Object) d9eVar, (byte) 2));
                    break;
                } else {
                    rd7.w1(i6).d4((k8d) tLObject, false);
                    break;
                }
            default:
                o9e o9eVar = (o9e) obj2;
                gv0 gv0Var = (gv0) obj;
                if (bvbVar != null && ud4.r(bvbVar.text) && obj3 != null) {
                    ud4.n(i).u(new Object[]{o9eVar, gv0Var}, obj3);
                    break;
                } else {
                    gv0Var.run(tLObject, bvbVar);
                    break;
                }
        }
    }

    public /* synthetic */ wi(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ wi(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ wi(LaunchActivity launchActivity, Uri uri, int i, bf bfVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = bfVar;
    }
}
