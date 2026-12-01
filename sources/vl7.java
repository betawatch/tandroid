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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl7 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vl7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x03d5, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L171;
     */
    @Override // shc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        float height;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 2;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bm7 bm7Var = (bm7) obj2;
                bm7Var.a2 = (String) obj;
                g87 g87Var = bm7Var.k2;
                gl.r(g87Var);
                gl.e3(g87Var, 100L);
                break;
            case 1:
                ym7 ym7Var = (ym7) obj2;
                View view = (View) obj;
                va vaVar = ym7Var.b;
                if (view instanceof xm7) {
                    vaVar.getClass();
                    int S = RecyclerView.S(view);
                    fdc G = vaVar.g3.G(S);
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
                    qfb qfbVar = (qfb) vaVar2.o3;
                    qfbVar.b.getClass();
                    ((xm7) view2).setPosition(qfbVar.c(RecyclerView.S(view2)));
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
                gq7 gq7Var = (gq7) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = gq7Var.d;
                if (!hashSet.remove(num)) {
                    hashSet.add(num);
                }
                gq7.c1(gq7Var.b[0]);
                gq7Var.d1(true);
                break;
            case 5:
                ((View) obj2).invalidate();
                break;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    cx7.s(2131749549, tL_starGiftUnique);
                    break;
                }
                break;
            case 7:
                ((o51) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 8:
                yfb yfbVar = (yfb) ((l18) obj2);
                ugb ugbVar = yfbVar.u2;
                ugbVar.Y0.p((a87) obj);
                cdb cdbVar = ugbVar.L1;
                if (cdbVar != null && ugbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(cdbVar.y);
                    boolean z = !isEmpty;
                    ((ak8) ugbVar.k1.c).a(!ugbVar.Y0.j(), false);
                    ugbVar.k1.setVisibility(0);
                    ugbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new a88((byte) 21, (Object) yfbVar, z)).start();
                }
                if (ugbVar.B0.i()) {
                    ArrayList arrayList2 = ugbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r7 < size) {
                            Object obj3 = arrayList2.get(r7);
                            r7++;
                            cdb cdbVar2 = ((mm2) obj3).n;
                            if (cdbVar2 != null && cdbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                ugbVar.l0(i, true, true);
                break;
            case 9:
                o38 o38Var = (o38) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = o38Var.h;
                if (o38Var.getContext() != null) {
                    r7 = o38Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - gl.n;
                    if (vja.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= gl.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((o38Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r7 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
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
                j88 j88Var = (j88) obj2;
                View view3 = (View) obj;
                q88 q88Var = j88Var.q0;
                if (!(view3 instanceof m88)) {
                    if (!(view3 instanceof vpb)) {
                        if (!(view3 instanceof i88)) {
                            if (!(view3 instanceof mi5)) {
                                if (!(view3 instanceof w78)) {
                                    if (!(view3 instanceof p88)) {
                                        if (view3 instanceof h88) {
                                            ((h88) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        j88Var.l((p88) view3);
                                        break;
                                    }
                                } else {
                                    ((w78) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(q88Var.getThemedColor(ctb.d6));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(q88Var.getThemedColor(ctb.d6));
                            ((i88) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(q88Var.getThemedColor(ctb.d6));
                        ((vpb) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(q88Var.getThemedColor(ctb.d6));
                    ((m88) view3).updateColors();
                    break;
                }
                break;
            case 11:
                ((e88) obj2).b((Canvas) obj);
                break;
            case 12:
                ((h88) obj2).c.d();
                break;
            case 13:
                nhb nhbVar = (nhb) obj2;
                nhbVar.k1 = false;
                nhbVar.U();
                break;
            case 14:
                ac8 ac8Var = (ac8) obj2;
                ac8Var.A1.b(ac8Var.D1, true, 0, ((Long) obj).longValue());
                ac8Var.dismiss();
                break;
            case 15:
                ml8 ml8Var = (ml8) obj2;
                ol8 ol8Var = (ol8) obj;
                ml8Var.h = ol8Var;
                ml8Var.c.a(ol8Var, true);
                gl.e3(new dl8(ml8Var, b2), 200L);
                break;
            case 16:
                ((vr1) obj2).E(((Integer) obj).intValue());
                break;
            case 17:
                yn8 yn8Var = (yn8) obj2;
                yn8Var.r = ((Integer) obj).intValue();
                View H1 = yn8Var.d.H1(4);
                if (H1 instanceof lqb) {
                    lqb lqbVar = (lqb) H1;
                    if (lqbVar.getFixedSize() <= 0 && yn8Var.r > 0) {
                        lqbVar.setText(yn8Var.Z());
                        yn8Var.Y(true);
                        break;
                    }
                }
                yn8Var.d.g3.O(true);
                yn8Var.Y(true);
                break;
            case 18:
                bdb bdbVar = (bdb) obj;
                ojc ojcVar = ((dr8) obj2).n;
                if (ojcVar != null) {
                    ojcVar.setHDRInfo(bdbVar);
                    break;
                }
                break;
            case 19:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.Q;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.E0(true);
                break;
            case 20:
                t96[] t96VarArr = (t96[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.Z6;
                ViewPropertyAnimator scaleY = t96VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                q53 q53Var2 = q53.h;
                yo8.t(scaleY, q53Var2, 600L);
                t96VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(q53Var2).setDuration(600L).start();
                break;
            case 21:
                u39 u39Var = (u39) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (u39Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        u39Var.G = true;
                    } else {
                        u39Var.E = tL_messages_stickerSet;
                    }
                    u39Var.e();
                    break;
                }
                break;
            case 22:
                n49 n49Var = (n49) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                x49 x49Var = n49Var.b;
                if (!n49Var.F && tL_exportedContactToken != null) {
                    n49Var.r = tL_exportedContactToken;
                    n49Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = n49Var.c.b;
                    if (!TextUtils.equals(x49Var.f, str2) || x49Var.h) {
                        x49Var.f = str2;
                        x49Var.h = false;
                        x49Var.I5 = null;
                        x49Var.J5 = 0;
                    }
                    if (!TextUtils.equals(x49Var.d, str)) {
                        x49Var.d = str;
                        Utilities.e.c(new eo3(str, new p49(x49Var, str, (byte) 0)));
                    }
                    x49Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 23:
                x49 x49Var2 = (x49) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    x49Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                x49Var2.invalidate();
                break;
            case 24:
                n59 n59Var = (n59) obj2;
                n59Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", n59Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                ov1 ov1Var = new ov1(bundle);
                ov1Var.ba = true;
                n59Var.presentFragment(ov1Var);
                break;
            case 25:
                gl.u1((a52) obj2);
                gl.e3((Runnable) obj, 80L);
                break;
            case 26:
                y59 y59Var = (y59) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = y59Var.L;
                if (!y59Var.U) {
                    y59Var.J = bitmap;
                    Bitmap bitmap2 = y59Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    y59Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    y59Var.M = paint;
                    paint.setShader(y59Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    gl.i(colorMatrix, ctb.I.o() ? 0.08f : 1.25f);
                    gl.h(colorMatrix, ctb.I.o() ? 0.02f : -0.15f);
                    y59Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    y59Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    y59Var.J.recycle();
                    break;
                }
            case 27:
                z99 z99Var = (z99) obj2;
                z99Var.R1.setLoading(false);
                jn0.j(z99Var.getContext(), (TLRPC.TL_error) obj);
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
                ((ql9) obj2).Q.W1((TL_iv.RichMessage) obj);
                break;
        }
    }
}
