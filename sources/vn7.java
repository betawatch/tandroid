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
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn7 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vn7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:192:0x03ec, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L175;
     */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        float height;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 2;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                co7 co7Var = (co7) obj2;
                co7Var.a2 = (String) obj;
                ic7 ic7Var = co7Var.k2;
                am.r(ic7Var);
                am.g3(ic7Var, 100L);
                break;
            case 1:
                zo7 zo7Var = (zo7) obj2;
                View view = (View) obj;
                ya yaVar = zo7Var.b;
                if (view instanceof yo7) {
                    yaVar.getClass();
                    int S = RecyclerView.S(view);
                    ggc G = yaVar.h3.G(S);
                    if (G != null) {
                        yo7 yo7Var = (yo7) view;
                        yo7Var.setPosition(zo7Var.c(S));
                        yo7Var.b(zo7Var.f == G.d, true);
                        boolean contains = zo7Var.e.contains(Integer.valueOf(G.d));
                        if (yo7Var.h != contains) {
                            yo7Var.h = contains;
                            yo7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 2:
                ya yaVar2 = (ya) obj2;
                View view2 = (View) obj;
                if (view2 instanceof yo7) {
                    xib xibVar = (xib) yaVar2.p3;
                    xibVar.b.getClass();
                    ((yo7) view2).setPosition(xibVar.c(RecyclerView.S(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 3:
                fr7 fr7Var = (fr7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    fr7Var.y0();
                    break;
                }
                break;
            case 4:
                ((View) obj2).invalidate();
                break;
            case 5:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    b08.s(2131749533, tL_starGiftUnique);
                    break;
                }
                break;
            case 6:
                ((l61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 7:
                fjb fjbVar = (fjb) ((m48) obj2);
                bkb bkbVar = fjbVar.e2;
                bkbVar.Y0.p((ca7) obj);
                kgb kgbVar = bkbVar.L1;
                if (kgbVar != null && bkbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(kgbVar.y);
                    boolean z = !isEmpty;
                    ((dn8) bkbVar.k1.c).a(!bkbVar.Y0.j(), false);
                    bkbVar.k1.setVisibility(0);
                    bkbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new cb8((byte) 18, (Object) fjbVar, z)).start();
                }
                if (bkbVar.B0.i()) {
                    ArrayList arrayList2 = bkbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r7 < size) {
                            Object obj3 = arrayList2.get(r7);
                            r7++;
                            kgb kgbVar2 = ((jn2) obj3).n;
                            if (kgbVar2 != null && kgbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                bkbVar.l0(i, true, true);
                break;
            case 8:
                q68 q68Var = (q68) obj2;
                Integer num = (Integer) obj;
                FrameLayout frameLayout = q68Var.h;
                if (q68Var.getContext() != null) {
                    r7 = q68Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num.intValue() - am.n;
                    if (uma.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= am.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((q68Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r7 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        r63 r63Var = r63.h;
                        duration.setInterpolator(r63Var).start();
                        q68Var.N.animate().alpha(intValue > am.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(r63Var);
                        break;
                    }
                }
                break;
            case 9:
                lb8 lb8Var = (lb8) obj2;
                View view3 = (View) obj;
                sb8 sb8Var = lb8Var.q0;
                if (!(view3 instanceof ob8)) {
                    if (!(view3 instanceof btb)) {
                        if (!(view3 instanceof kb8)) {
                            if (!(view3 instanceof yk5)) {
                                if (!(view3 instanceof ya8)) {
                                    if (!(view3 instanceof rb8)) {
                                        if (view3 instanceof jb8) {
                                            ((jb8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        lb8Var.l((rb8) view3);
                                        break;
                                    }
                                } else {
                                    ((ya8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(sb8Var.getThemedColor(jwb.d6));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(sb8Var.getThemedColor(jwb.d6));
                            ((kb8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(sb8Var.getThemedColor(jwb.d6));
                        ((btb) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(sb8Var.getThemedColor(jwb.d6));
                    ((ob8) view3).updateColors();
                    break;
                }
                break;
            case 10:
                ((gb8) obj2).b((Canvas) obj);
                break;
            case 11:
                ((jb8) obj2).c.d();
                break;
            case 12:
                ukb ukbVar = (ukb) obj2;
                ukbVar.k1 = false;
                ukbVar.U();
                break;
            case 13:
                cf8 cf8Var = (cf8) obj2;
                cf8Var.A1.b(cf8Var.D1, true, 0, ((Long) obj).longValue());
                cf8Var.dismiss();
                break;
            case 14:
                oo8 oo8Var = (oo8) obj2;
                qo8 qo8Var = (qo8) obj;
                oo8Var.h = qo8Var;
                oo8Var.c.a(qo8Var, true);
                am.g3(new ok8(oo8Var, (byte) 10), 200L);
                break;
            case 15:
                ((rs1) obj2).C(((Integer) obj).intValue());
                break;
            case 16:
                zq8 zq8Var = (zq8) obj2;
                zq8Var.r = ((Integer) obj).intValue();
                View I1 = zq8Var.d.I1(4);
                if (I1 instanceof rtb) {
                    rtb rtbVar = (rtb) I1;
                    if (rtbVar.getFixedSize() <= 0 && zq8Var.r > 0) {
                        rtbVar.setText(zq8Var.b0());
                        zq8Var.a0(true);
                        break;
                    }
                }
                zq8Var.d.h3.O(true);
                zq8Var.a0(true);
                break;
            case 17:
                jgb jgbVar = (jgb) obj;
                smc smcVar = ((gu8) obj2).n;
                if (smcVar != null) {
                    smcVar.setHDRInfo(jgbVar);
                    break;
                }
                break;
            case 18:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.Q;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.G0(true);
                break;
            case 19:
                hc6[] hc6VarArr = (hc6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.s7;
                ViewPropertyAnimator scaleY = hc6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                r63 r63Var2 = r63.h;
                zr8.t(scaleY, r63Var2, 600L);
                hc6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(r63Var2).setDuration(600L).start();
                break;
            case 20:
                c79 c79Var = (c79) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (c79Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        c79Var.G = true;
                    } else {
                        c79Var.E = tL_messages_stickerSet;
                    }
                    c79Var.e();
                    break;
                }
                break;
            case 21:
                v79 v79Var = (v79) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                f89 f89Var = v79Var.b;
                if (!v79Var.F && tL_exportedContactToken != null) {
                    v79Var.r = tL_exportedContactToken;
                    v79Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = v79Var.c.b;
                    if (!TextUtils.equals(f89Var.f, str2) || f89Var.h) {
                        f89Var.f = str2;
                        f89Var.h = false;
                        f89Var.I5 = null;
                        f89Var.J5 = 0;
                    }
                    if (!TextUtils.equals(f89Var.d, str)) {
                        f89Var.d = str;
                        Utilities.e.b(new hp3(str, new x79(f89Var, str, (byte) 0)));
                    }
                    f89Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 22:
                f89 f89Var2 = (f89) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    f89Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                f89Var2.invalidate();
                break;
            case 23:
                v89 v89Var = (v89) obj2;
                v89Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", v89Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                hw1 hw1Var = new hw1(bundle);
                hw1Var.fa = true;
                v89Var.presentFragment(hw1Var);
                break;
            case 24:
                am.w1((s52) obj2);
                am.g3((Runnable) obj, 80L);
                break;
            case 25:
                g99 g99Var = (g99) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = g99Var.L;
                if (!g99Var.U) {
                    g99Var.J = bitmap;
                    Bitmap bitmap2 = g99Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    g99Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    g99Var.M = paint;
                    paint.setShader(g99Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    am.i(colorMatrix, jwb.I.o() ? 0.08f : 1.25f);
                    am.h(colorMatrix, jwb.I.o() ? 0.02f : -0.15f);
                    g99Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    g99Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    g99Var.J.recycle();
                    break;
                }
            case 26:
                fd9 fd9Var = (fd9) obj2;
                fd9Var.R1.setLoading(false);
                ho0.j(fd9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 27:
                ((Boolean) obj).getClass();
                xk9 xk9Var = ((zk9) obj2).d;
                if (xk9Var != null) {
                    xk9Var.run();
                    break;
                }
                break;
            case 28:
                ((ko9) obj2).Q.X1((TL_iv.RichMessage) obj);
                break;
            default:
                cq9 cq9Var = (cq9) obj2;
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str3;
                    cq9Var.U1(pageblockmath);
                    break;
                }
                break;
        }
    }
}
