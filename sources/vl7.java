// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl7 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vl7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x03d5, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L171;
     */
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        float height;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        byte b2 = 4;
        int i = 2;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bm7 bm7Var = (bm7) obj2;
                bm7Var.a2 = (String) obj;
                f87 f87Var = bm7Var.k2;
                gl.r(f87Var);
                gl.e3(f87Var, 100L);
                break;
            case 1:
                ym7 ym7Var = (ym7) obj2;
                View view = (View) obj;
                va vaVar = ym7Var.b;
                if (view instanceof xm7) {
                    vaVar.getClass();
                    int S = RecyclerView.S(view);
                    hdc G = vaVar.g3.G(S);
                    if (G != null) {
                        xm7 xm7Var = (xm7) view;
                        xm7Var.setPosition(ym7Var.c(S));
                        xm7Var.b(ym7Var.f == G.d, true);
                        boolean contains = ym7Var.e.contains(Integer.valueOf(G.d));
                        if (xm7Var.h != contains) {
                            xm7Var.h = contains;
                            xm7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 2:
                va vaVar2 = (va) obj2;
                View view2 = (View) obj;
                if (view2 instanceof xm7) {
                    rfb rfbVar = (rfb) vaVar2.o3;
                    rfbVar.b.getClass();
                    ((xm7) view2).setPosition(rfbVar.c(RecyclerView.S(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 3:
                ep7 ep7Var = (ep7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    ep7Var.y0();
                    break;
                }
                break;
            case 4:
                hq7 hq7Var = (hq7) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = hq7Var.d;
                if (!hashSet.remove(num)) {
                    hashSet.add(num);
                }
                hq7.p1(hq7Var.b[0]);
                hq7Var.q1(true);
                break;
            case 5:
                ((View) obj2).invalidate();
                break;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    dx7.s(2131749549, tL_starGiftUnique);
                    break;
                }
                break;
            case 7:
                ((o51) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 8:
                zfb zfbVar = (zfb) ((m18) obj2);
                vgb vgbVar = zfbVar.u2;
                vgbVar.Y0.p((z77) obj);
                ddb ddbVar = vgbVar.L1;
                if (ddbVar != null && vgbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(ddbVar.y);
                    boolean z = !isEmpty;
                    ((ck8) vgbVar.k1.c).a(!vgbVar.Y0.j(), false);
                    vgbVar.k1.setVisibility(0);
                    vgbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new b88((byte) 21, (Object) zfbVar, z)).start();
                }
                if (vgbVar.B0.i()) {
                    ArrayList arrayList2 = vgbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            ddb ddbVar2 = ((mm2) obj3).n;
                            if (ddbVar2 != null && ddbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                vgbVar.l0(i, true, true);
                break;
            case 9:
                o38 o38Var = (o38) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = o38Var.h;
                if (o38Var.getContext() != null) {
                    r8 = o38Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - gl.n;
                    if (wja.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= gl.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((o38Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        q53 q53Var = q53.h;
                        duration.setInterpolator(q53Var).start();
                        o38Var.N.animate().alpha(intValue > gl.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(q53Var);
                        break;
                    }
                }
                break;
            case 10:
                k88 k88Var = (k88) obj2;
                View view3 = (View) obj;
                r88 r88Var = k88Var.q0;
                if (!(view3 instanceof n88)) {
                    if (!(view3 instanceof xpb)) {
                        if (!(view3 instanceof j88)) {
                            if (!(view3 instanceof li5)) {
                                if (!(view3 instanceof x78)) {
                                    if (!(view3 instanceof q88)) {
                                        if (view3 instanceof i88) {
                                            ((i88) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        k88Var.l((q88) view3);
                                        break;
                                    }
                                } else {
                                    ((x78) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(r88Var.getThemedColor(etb.d6));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(r88Var.getThemedColor(etb.d6));
                            ((j88) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(r88Var.getThemedColor(etb.d6));
                        ((xpb) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(r88Var.getThemedColor(etb.d6));
                    ((n88) view3).updateColors();
                    break;
                }
                break;
            case 11:
                ((f88) obj2).b((Canvas) obj);
                break;
            case 12:
                ((i88) obj2).c.d();
                break;
            case 13:
                ohb ohbVar = (ohb) obj2;
                ohbVar.k1 = false;
                ohbVar.U();
                break;
            case 14:
                bc8 bc8Var = (bc8) obj2;
                bc8Var.A1.b(bc8Var.D1, true, 0, ((Long) obj).longValue());
                bc8Var.dismiss();
                break;
            case 15:
                nl8 nl8Var = (nl8) obj2;
                pl8 pl8Var = (pl8) obj;
                nl8Var.h = pl8Var;
                nl8Var.c.a(pl8Var, true);
                gl.e3(new bj8(nl8Var, b2), 200L);
                break;
            case 16:
                ((vr1) obj2).E(((Integer) obj).intValue());
                break;
            case 17:
                zn8 zn8Var = (zn8) obj2;
                zn8Var.r = ((Integer) obj).intValue();
                View H1 = zn8Var.d.H1(4);
                if (H1 instanceof nqb) {
                    nqb nqbVar = (nqb) H1;
                    if (nqbVar.getFixedSize() <= 0 && zn8Var.r > 0) {
                        nqbVar.setText(zn8Var.a0());
                        zn8Var.Z(true);
                        break;
                    }
                }
                zn8Var.d.g3.O(true);
                zn8Var.Z(true);
                break;
            case 18:
                cdb cdbVar = (cdb) obj;
                rjc rjcVar = ((er8) obj2).n;
                if (rjcVar != null) {
                    rjcVar.setHDRInfo(cdbVar);
                    break;
                }
                break;
            case 19:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.Q;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.F0(true);
                break;
            case 20:
                t96[] t96VarArr = (t96[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.Z6;
                ViewPropertyAnimator scaleY = t96VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                q53 q53Var2 = q53.h;
                zo8.t(scaleY, q53Var2, 600L);
                t96VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(q53Var2).setDuration(600L).start();
                break;
            case 21:
                v39 v39Var = (v39) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (v39Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        v39Var.G = true;
                    } else {
                        v39Var.E = tL_messages_stickerSet;
                    }
                    v39Var.e();
                    break;
                }
                break;
            case 22:
                p49 p49Var = (p49) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                z49 z49Var = p49Var.b;
                if (!p49Var.F && tL_exportedContactToken != null) {
                    p49Var.r = tL_exportedContactToken;
                    p49Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = p49Var.c.b;
                    if (!TextUtils.equals(z49Var.f, str2) || z49Var.h) {
                        z49Var.f = str2;
                        z49Var.h = false;
                        z49Var.I5 = null;
                        z49Var.J5 = 0;
                    }
                    if (!TextUtils.equals(z49Var.d, str)) {
                        z49Var.d = str;
                        Utilities.e.c(new do3(str, new r49(z49Var, str, (byte) 0)));
                    }
                    z49Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 23:
                z49 z49Var2 = (z49) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    z49Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                z49Var2.invalidate();
                break;
            case 24:
                p59 p59Var = (p59) obj2;
                p59Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", p59Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                ov1 ov1Var = new ov1(bundle);
                ov1Var.ba = true;
                p59Var.presentFragment(ov1Var);
                break;
            case 25:
                gl.u1((a52) obj2);
                gl.e3((Runnable) obj, 80L);
                break;
            case 26:
                a69 a69Var = (a69) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = a69Var.L;
                if (!a69Var.U) {
                    a69Var.J = bitmap;
                    Bitmap bitmap2 = a69Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    a69Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    a69Var.M = paint;
                    paint.setShader(a69Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    gl.i(colorMatrix, etb.I.o() ? 0.08f : 1.25f);
                    gl.h(colorMatrix, etb.I.o() ? 0.02f : -0.15f);
                    a69Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    a69Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    a69Var.J.recycle();
                    break;
                }
            case 27:
                ba9 ba9Var = (ba9) obj2;
                ba9Var.R1.setLoading(false);
                jn0.j(ba9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 28:
                ((Boolean) obj).getClass();
                ei9 ei9Var = ((gi9) obj2).d;
                if (ei9Var != null) {
                    ei9Var.run();
                    break;
                }
                break;
            default:
                ((rl9) obj2).Q.W1((TL_iv.RichMessage) obj);
                break;
        }
    }
}
