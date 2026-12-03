// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z9b implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        kfc kfcVar;
        String str;
        byte b = this.a;
        byte b2 = 3;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                mab mabVar = (mab) obj3;
                CharSequence charSequence = (CharSequence) obj;
                mabVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = gw6.b0(mabVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(xgc.t0).sendRequest(tL_stickers_renameStickerSet, new vh1((pic) obj2, b2));
                break;
            case 1:
                leb lebVar = (leb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                if (lebVar.Y1 || lebVar.X1 != null) {
                    TLRPC.WebPage webPage = lebVar.X1;
                    feb febVar = new feb(lebVar, (byte) 0);
                    int i = jeb.b;
                    bec L = bec.L(jeb.class);
                    L.H = webPage;
                    L.E = febVar;
                    arrayList.add(L);
                }
                arrayList.add(bec.k(lebVar.P1));
                arrayList.add(bec.C(1, null));
                bec i2 = bec.i(2, of6.M0(2131744277, null));
                i2.M(lebVar.d2);
                arrayList.add(i2);
                if (lebVar.d2) {
                    arrayList.add(bec.k(lebVar.Q1));
                }
                arrayList.add(bec.C(3, null));
                arrayList.add(bec.k(lebVar.R1));
                break;
            case 2:
                nhb nhbVar = (nhb) obj3;
                Float f = (Float) obj2;
                long duration = nhbVar.Y0.getDuration() < 100 ? nhbVar.L1.h0 : nhbVar.Y0.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                vdb vdbVar = nhbVar.L1;
                float f2 = vdbVar.a0;
                float f3 = vdbVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j = (long) (f4 * f5);
                chb chbVar = nhbVar.Y0;
                long j2 = (long) ((f3 * f5) + j);
                nhbVar.N1 = j2;
                chbVar.m(j2);
                rgb rgbVar = nhbVar.w1;
                if (rgbVar != null) {
                    rgbVar.setCoverTime(nhbVar.N1);
                }
                vdb vdbVar2 = nhbVar.L1;
                if (vdbVar2 != null && vdbVar2.g) {
                    vdbVar2.j = true;
                    break;
                }
                break;
            case 3:
                ((wkb) obj3).Z((ArrayList) obj, (kfc) obj2);
                break;
            case 4:
                ((onb) obj3).D0((ArrayList) obj, (kfc) obj2);
                break;
            case 5:
                nnb nnbVar = (nnb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(bec.k(nnbVar.P1));
                arrayList2.add(bec.k(nnbVar.Q1));
                break;
            case 6:
                ((zxb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 7:
                ((syb) obj3).Z((ArrayList) obj, (kfc) obj2);
                break;
            case 8:
                izb izbVar = (izb) obj3;
                w25 w25Var = izbVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                izbVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                izbVar.w = paint;
                Bitmap bitmap2 = izbVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                izbVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                ol.i(colorMatrix, wtb.I.o() ? 0.05f : 0.25f);
                ol.h(colorMatrix, wtb.I.o() ? -0.02f : -0.04f);
                izbVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                izbVar.x = new Matrix();
                w25Var.a(bitmap);
                rl0.d(w25Var, izbVar.b);
                izbVar.G.d();
                break;
            case 9:
                o9c o9cVar = (o9c) obj3;
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                y8c y8cVar = o9cVar.u1;
                n9c n9cVar = o9cVar.D1;
                if (str2 == null) {
                    if (!o9cVar.I) {
                        if (!o9cVar.K1) {
                            ttb.x(null, bool.booleanValue() ? 2131743588 : 2131743587, new b41((FrameLayout) o9cVar.b, o9cVar.H0), null);
                            j9c j9cVar = o9cVar.s1.e;
                            String str3 = o9cVar.r1;
                            o9cVar.q1 = str3;
                            j9cVar.setText(o9c.E0(str3, null, null));
                            n9cVar.D(y8cVar);
                            break;
                        } else {
                            o9cVar.dismiss();
                            ds7.e().k(ds7.S4, 1, of6.M0(bool.booleanValue() ? 2131743588 : 2131743587, null));
                            break;
                        }
                    }
                } else {
                    o9cVar.K1 = false;
                    o9cVar.v1.setText(o9cVar.H0(str2));
                    n9cVar.D(y8cVar);
                    break;
                }
                break;
            case 10:
                ((mfc) obj3).Z((ArrayList) obj, (kfc) obj2);
                break;
            case 11:
                xwc xwcVar = (xwc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    xwcVar.a1 = true;
                    xwcVar.b1 = password.has_password;
                    wa waVar = xwcVar.a;
                    if (waVar != null && (kfcVar = waVar.g3) != null) {
                        kfcVar.O(true);
                        break;
                    }
                }
                break;
            case 12:
                nvc nvcVar = (nvc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    nvcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        k11.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    nvcVar.a(str);
                    break;
                }
                break;
            case 13:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 14:
                ((r0d) obj3).h = false;
                break;
            default:
                ((xn3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
