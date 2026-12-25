// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class yw9 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yw9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cxc
    public final void a(Object obj) {
        String str;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((kx9) obj2).T.Z1((TL_iv.RichMessage) obj);
                break;
            case 1:
                az9 az9Var = (az9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    az9Var.W1(pageblockmath);
                    break;
                }
                break;
            case 2:
                e7a e7aVar = (e7a) obj2;
                if (((Boolean) obj).booleanValue() && !e7aVar.w) {
                    e7aVar.n = true;
                    e7aVar.U = true;
                    e7aVar.E(false);
                    cn6.Q = e7aVar;
                    e7aVar.V = NativeInstance.createVideoCapturer(e7aVar.T, e7aVar.U ? 1 : 0);
                    e7aVar.M();
                    e7aVar.I();
                    e7aVar.n();
                    v28.f(e7aVar.e).k(v28.H2, Long.valueOf(e7aVar.f.id));
                    break;
                }
                break;
            case 3:
                vwc vwcVar = (vwc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                cn.i(colorMatrix, d7c.I.o() ? 0.04f : 0.25f);
                cn.h(colorMatrix, d7c.I.o() ? -0.04f : -0.07f);
                Bitmap l = cn.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(d7c.I.o() ? 2.0f : 3.0f);
                if (!d7c.I.o()) {
                    cn.h(colorMatrix2, d7c.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = cn.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                vwcVar.a(l, l2);
                break;
            case 4:
                cja cjaVar = (cja) obj2;
                Long l3 = (Long) obj;
                cjaVar.x2 = false;
                TLRPC.User b2 = l3 != null ? cq7.w1(cjaVar.a).b2(l3) : null;
                cjaVar.w2 = b2;
                cjaVar.y2 = b2 == null;
                if (b2 != null) {
                    cjaVar.X0();
                    break;
                }
                break;
            case 5:
                HashMap hashMap = ((yja) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                mla mlaVar = (mla) obj;
                tla tlaVar = ((qla) obj2).e;
                while (true) {
                    ArrayList arrayList = tlaVar.K;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (mlaVar != arrayList.get(i)) {
                            ((mla) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 7:
                wp0.j(((nma) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 8:
                e3b e3bVar = (e3b) obj2;
                Integer num = (Integer) obj;
                e3bVar.h = false;
                d81 d81Var = e3bVar.d;
                if (d81Var != null) {
                    d81Var.setLoading(false);
                }
                if (num.intValue() == 1) {
                    e3bVar.k0();
                    break;
                }
                break;
            case 9:
                cn.g3(new yka(obj2, obj, (byte) 19));
                break;
            case 10:
                cn.g3(new yka(obj2, obj, (byte) 20));
                break;
            case 11:
                q9b q9bVar = (q9b) obj2;
                q9bVar.c2.g();
                q9bVar.e2.O(true);
                break;
            case 12:
                xbb xbbVar = (xbb) obj2;
                xbbVar.s = new Matrix();
                xbbVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                xbbVar.r = bitmapShader;
                Paint paint = xbbVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                cn.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 13:
                udb udbVar = (udb) obj2;
                boolean e = ml6.e(131072);
                if (udbVar.e != e) {
                    udbVar.e = e;
                    udbVar.invalidate();
                    break;
                }
                break;
            case 14:
                ((zfb) obj2).T((TL_stars.StarGifts) obj);
                break;
            case 15:
                ((Boolean) obj).getClass();
                ((h01) obj2).dismiss();
                break;
            case 16:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? uo6.H(',', "Gift2Availability2ValueNone", i3) : uo6.K("Gift2Availability4Value", i2, ',', uo6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? uo6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : uo6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(uo6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 17:
                ((StickersActivity) obj2).y0((View) obj);
                break;
            case 18:
                tpb tpbVar = (tpb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                tpbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    tpbVar.m = true;
                    tpbVar.l = str;
                    tpbVar.f = TextUtils.isEmpty(str);
                    View view = tpbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = tpbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 19:
                mrb mrbVar = (mrb) obj2;
                mrbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                mrbVar.s = paint2;
                Bitmap bitmap2 = mrbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                mrbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                cn.i(colorMatrix4, d7c.I.o() ? 0.08f : 0.25f);
                cn.h(colorMatrix4, d7c.I.o() ? -0.02f : -0.07f);
                mrbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                mrbVar.w = new Matrix();
                break;
            case 20:
                srb srbVar = (srb) obj2;
                kj6 kj6Var = (kj6) obj;
                if (kj6Var != null) {
                    srbVar.i2 = kj6Var.e;
                    srbVar.h2 = kj6Var.f;
                    break;
                } else {
                    srbVar.V0();
                    break;
                }
            case 21:
                ((osb) obj2).n.d0.A1 = ((Integer) obj).intValue();
                break;
            case 22:
                ((utb) obj2).h((cxc) obj);
                break;
            case 23:
                xxb xxbVar = (xxb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
                int i4 = xxbVar.a;
                TLRPC.UserFull c2 = cq7.w1(i4).c2(yuc.h(i4).e());
                if (c2 != null) {
                    tL_birthday = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = tL_birthday2;
                    qs7.a0(i4).p2(c2, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod_account_updateBirthday, new q39(xxbVar, c2, tL_birthday, (byte) 26), 1024);
                cq7.w1(i4).n2();
                cq7.w1(i4).B4(0L, "BIRTHDAY_SETUP");
                v28.f(i4).k(v28.u1, new Object[0]);
                break;
            case 24:
                ((ThemeActivity) obj2).J0((TL_account.contentSettings) obj);
                break;
            case 25:
                ((eu1) obj2).E(((Integer) obj).intValue());
                break;
            case 26:
                ((gjc) obj2).b0 = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 27:
                ptc ptcVar = (ptc) obj2;
                ptcVar.j3.R(ptcVar.W((View) obj), ptcVar.n3);
                break;
            case 28:
                ((h6d) obj2).v(true);
                break;
            default:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
        }
    }
}
