// default package

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vi(int i, xh0 xh0Var, e eVar, p4e p4eVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = xh0Var;
        this.e = eVar;
        this.d = p4eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0129, code lost:
    
        r0 = false;
     */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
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
                ze zeVar = (ze) obj2;
                e eVar = (e) obj;
                if (tL_error != null) {
                    nm.h3(new ce(zeVar, (byte) 3));
                    break;
                } else {
                    nm.h3(new qd7((Object) sharedPreferences, tLObject, (Object) zeVar, this.b, (Object) eVar, (byte) 3));
                    break;
                }
            case 1:
                nm.h3(new pg(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                nm.h3(new pg(obj3, (Object) tLObject, this.b, obj2, obj, (Object) tL_error, (byte) 3));
                break;
            case 3:
                nm.h3(new qd7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str4 = LaunchActivity.I1;
                nm.i3(new qd7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                sy6 sy6Var = (sy6) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (tLObject == null) {
                    nm.h3(new jw6(sy6Var, str6, (byte) 2));
                    break;
                } else {
                    hzb hzbVar = (hzb) tLObject;
                    if (i != -1 && !hzbVar.lang_code.equals(str5)) {
                        sy6Var.getMessagesStorage().a.b(new jw6(sy6Var, str6, (byte) 1));
                        break;
                    } else {
                        sy6Var.getMessagesStorage().a.b(new in6((Object) sy6Var, (Object) hzbVar, (Object) str6, (byte) 13));
                        nm.h3(new fy6(sy6Var, (byte) 10));
                        break;
                    }
                }
                break;
            case 6:
                gj7 gj7Var = (gj7) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                int i2 = gj7Var.u2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str9 = "proxy_dialog";
                    if (tLObject instanceof l9d) {
                        gj7Var.r2 = ((l9d) tLObject).expires;
                        nm.h3(new sd7(gj7Var, (byte) 15));
                        z = true;
                        str = "proxy_dialog";
                        j = 0;
                    } else if (tLObject instanceof k9d) {
                        k9d k9dVar = (k9d) tLObject;
                        cic cicVar = k9dVar.peer;
                        if (cicVar == null) {
                            str2 = "proxy_dialog";
                            str3 = str8;
                            j3 = 0;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            j3 = cicVar.user_id;
                            if (j3 != 0) {
                                str2 = "proxy_dialog";
                            } else {
                                long j4 = cicVar.chat_id;
                                if (j4 != 0) {
                                    j3 = -j4;
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= k9dVar.chats.size()) {
                                            str2 = str9;
                                            break;
                                        } else {
                                            tub tubVar = k9dVar.chats.get(i4);
                                            str2 = str9;
                                            if (tubVar.id != k9dVar.peer.chat_id) {
                                                i4++;
                                                str9 = str2;
                                            } else if (tubVar.kicked || tubVar.restricted) {
                                                z2 = true;
                                            }
                                        }
                                    }
                                    z3 = z2;
                                } else {
                                    str2 = "proxy_dialog";
                                    j3 = -cicVar.channel_id;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < k9dVar.chats.size()) {
                                            tub tubVar2 = k9dVar.chats.get(i5);
                                            str3 = str8;
                                            if (tubVar2.id != k9dVar.peer.channel_id) {
                                                i5++;
                                                str8 = str3;
                                            } else if (tubVar2.kicked || tubVar2.restricted) {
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
                        gj7Var.x2 = j3;
                        if (k9dVar.proxy) {
                            gj7Var.y2 = 0;
                        } else if (TextUtils.isEmpty(k9dVar.psa_type)) {
                            gj7Var.y2 = 2;
                        } else {
                            gj7Var.y2 = 1;
                            gj7Var.A2 = k9dVar.psa_type;
                        }
                        gj7Var.B2 = rh4.q(str7, str3);
                        gj7Var.z2 = k9dVar.psa_message;
                        gj7Var.r2 = k9dVar.expires;
                        SharedPreferences.Editor edit = gj7.g1().edit();
                        str = str2;
                        edit.putLong(str, gj7Var.x2);
                        edit.putString("proxyDialogAddress", gj7Var.B2);
                        edit.putInt("promo_dialog_type", gj7Var.y2);
                        String str10 = gj7Var.z2;
                        if (str10 != null) {
                            edit.putString("promo_psa_message", str10);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str11 = gj7Var.A2;
                        if (str11 != null) {
                            edit.putString("promo_psa_type", str11);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", gj7Var.r2);
                        edit.commit();
                        nm.h3(new d77(gj7Var, k9dVar, (byte) 12));
                        if (z3) {
                            j = j2;
                        } else {
                            j = j2;
                            nm.h3(new xd7((Object) gj7Var, j3, (Object) k9dVar, i3, (byte) 9));
                        }
                        z = z3;
                    } else {
                        str = "proxy_dialog";
                        j = 0;
                        gj7Var.r2 = gj7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z = true;
                    }
                    if (z) {
                        gj7Var.x2 = j;
                        gj7.g1().edit().putLong(str, gj7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", gj7Var.r2).commit();
                        gj7Var.t2 = 0;
                        gj7Var.s2 = false;
                        nm.h3(new yg7(gj7Var, (byte) 19));
                        break;
                    }
                }
                break;
            case 7:
                xh0 xh0Var = (xh0) obj3;
                e eVar2 = (e) obj;
                p4e p4eVar = (p4e) obj2;
                if (!(tLObject instanceof ezc)) {
                    if (tL_error != null) {
                        nm.h3(new ua6(i, tL_error, eVar2, p4eVar));
                        break;
                    }
                } else {
                    gj7.w1(i).f4((ezc) tLObject, false);
                    nm.h3(xh0Var);
                    break;
                }
                break;
            case 8:
                nm.h3(new qd7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                uqa uqaVar = (uqa) obj3;
                cxd cxdVar = (cxd) obj;
                nm.h3(new wj0((ze[]) obj2, (byte) 9));
                int i6 = this.b;
                if (tL_error != null) {
                    nm.h3(new yma((Object) uqaVar, i6, (Object) tL_error, (Object) cxdVar, (byte) 1));
                    break;
                } else {
                    gj7.w1(i6).f4((ezc) tLObject, false);
                    break;
                }
            default:
                mxd mxdVar = (mxd) obj2;
                vv0 vv0Var = (vv0) obj;
                if (tL_error != null && qh4.r(tL_error.text) && obj3 != null) {
                    qh4.n(i).u(new Object[]{mxdVar, vv0Var}, obj3);
                    break;
                } else {
                    vv0Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ vi(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ vi(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ vi(LaunchActivity launchActivity, Uri uri, int i, ze zeVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = zeVar;
    }
}
