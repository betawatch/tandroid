// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v75 implements qjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ v75(e85 e85Var, byte[] bArr, b85 b85Var, m55 m55Var, boolean z, z55 z55Var) {
        this.c = e85Var;
        this.d = bArr;
        this.e = b85Var;
        this.f = m55Var;
        this.b = z;
        this.g = z55Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        switch (this.a) {
            case 0:
                e85 e85Var = (e85) this.c;
                byte[] bArr = (byte[]) this.d;
                b85 b85Var = (b85) this.e;
                m55 m55Var = (m55) this.f;
                boolean z = this.b;
                z55 z55Var = (z55) this.g;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                bvb bvbVar = (bvb) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (bvbVar == null) {
                    if (dja.b(xfb.b, tLEnumObject)) {
                        b85Var.o = true;
                        if (!z && b85Var.l < 0) {
                            if (!"disconnect".equals(b85Var.e)) {
                                if (!"signData".equals(b85Var.e)) {
                                    if (!"signMessage".equals(b85Var.e)) {
                                        e85Var.B(b85Var, z55Var, m55Var);
                                        break;
                                    } else {
                                        WalletEngine2 walletEngine2 = e85Var.b.b;
                                        if (walletEngine2 != null && e85Var.A(b85Var) && !e85Var.i(b85Var)) {
                                            walletEngine2.signMessage(z55Var, b85Var.f, "ton-connect:" + b85Var.a.id + ":" + b85Var.b, new pv0(e85Var, b85Var, z55Var, m55Var, (byte) 8));
                                            break;
                                        } else {
                                            e85Var.y(b85Var, z55Var, null, 0, "Wallet unavailable or request expired", m55Var);
                                            break;
                                        }
                                    }
                                } else if (e85Var.A(b85Var) && !e85Var.i(b85Var)) {
                                    Utilities.e.b(new po1(e85Var, z55Var, b85Var, m55Var, (byte) 25));
                                    break;
                                } else {
                                    e85Var.y(b85Var, z55Var, null, 0, "Request expired or wallet changed", m55Var);
                                    break;
                                }
                            } else {
                                e85Var.y(b85Var, z55Var, new JSONObject(), -1, null, m55Var);
                                break;
                            }
                        } else {
                            if (z) {
                                i = jq7.W4;
                                str = "User declined the request";
                            } else {
                                i = b85Var.l;
                                str = b85Var.j;
                            }
                            e85Var.y(b85Var, z55Var, null, i, str, m55Var);
                            break;
                        }
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(bvbVar.text) || "TONCONNECT_REQUEST_EXPIRED".equals(bvbVar.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(bvbVar.text)) {
                    b85Var.n = true;
                }
                m55Var.a(e85.z(bvbVar, "claimRequest"));
                break;
            default:
                boolean[] zArr = (boolean[]) this.c;
                bf bfVar = (bf) this.d;
                boolean z2 = this.b;
                yif yifVar = (yif) this.e;
                String str2 = yifVar.d;
                int i2 = yifVar.b;
                TLObject tLObject = (TLObject) this.f;
                String str3 = (String) this.g;
                TLObject tLObject2 = (TLObject) obj;
                bvb bvbVar2 = (bvb) obj2;
                if (!zArr[0]) {
                    bfVar.dismiss();
                    if (!z2 || !(tLObject2 instanceof jjd)) {
                        if (!(tLObject2 instanceof ijd)) {
                            ajf.j(ajf.k(), bvbVar2 != null ? bvbVar2.text : null);
                            break;
                        } else {
                            if (z2) {
                                bjf.a(i2, str2);
                            } else if (bjf.c(i2, str2)) {
                                bjf.h(i2, str2, 0L);
                            }
                            ajf.i(yifVar.b, yifVar.c, yifVar.d, tLObject instanceof w8d ? ((w8d) tLObject).id : -((jlb) tLObject).id, md6.a0(null, null, 2131750428, str3, ajf.e(tLObject)));
                            break;
                        }
                    } else {
                        w8d w8dVar = (w8d) tLObject;
                        jjd jjdVar = (jjd) tLObject2;
                        if (!bjf.c(i2, str2)) {
                            if (!c.F(i2).R()) {
                                ajf.j(ajf.k(), "WALLET_UNAVAILABLE");
                                break;
                            } else {
                                Activity activity = yifVar.a;
                                int i3 = yifVar.b;
                                String str4 = yifVar.d;
                                ave aveVar = yifVar.f;
                                String i4 = b50.i("@", str4);
                                String r = hif.r(w8dVar);
                                x55 x55Var = new x55(jjdVar.nft_address, jjdVar.amount, jjdVar.payload, null, 3);
                                boolean[] zArr2 = new boolean[1];
                                WeakReference weakReference = bjf.c;
                                vv7 vv7Var = weakReference == null ? null : (vv7) weakReference.get();
                                if (vv7Var == null || !vv7Var.isShowing()) {
                                    vv7 vv7Var2 = new vv7(activity, i3, null, aveVar);
                                    rqe rqeVar = vv7Var2.X1;
                                    bjf.c = new WeakReference(vv7Var2);
                                    vv7Var2.c1(pm.X2(md6.a0(null, null, 2131750420, i4)), md6.M0(2131750419, null));
                                    rqeVar.g(md6.M0(2131750418, null), i4, null, null);
                                    rqeVar.g(md6.M0(2131750421, null), r, null, null);
                                    rqeVar.g(md6.M0(2131749396, null), ww7.l(jjdVar.amount), null, null);
                                    vv7Var2.Z0(md6.M0(2131750426, null));
                                    vv7Var2.o2 = 2131750424;
                                    vv7Var2.a1(x55Var);
                                    vv7Var2.w2 = new lo2(i3, str4, vv7Var2, x55Var, (byte) 11);
                                    vv7Var2.p2 = new m0f(i3, str4, w8dVar, (byte) 4);
                                    vv7Var2.s2 = new yba(zArr2, i3, str4, w8dVar, (byte) 21);
                                    vv7Var2.Y0(new mif(i4, r, (byte) 6), new q97(i3, str4, zArr2, x55Var, w8dVar, i4), new lo2(i3, str4, w8dVar, vv7Var2, (byte) 12));
                                    vv7Var2.show();
                                    break;
                                }
                            }
                        } else {
                            bjf.h(i2, str2, w8dVar.id);
                            b50.w(md6.a0(null, null, 2131750417, "@".concat(str2), ajf.e(w8dVar)), ajf.k(), R.raw.contact_check, 36);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ v75(boolean[] zArr, bf bfVar, boolean z, yif yifVar, TLObject tLObject, String str) {
        this.c = zArr;
        this.d = bfVar;
        this.b = z;
        this.e = yifVar;
        this.f = tLObject;
        this.g = str;
    }
}
