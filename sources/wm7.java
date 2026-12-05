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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm7 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wm7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:192:0x03eb, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L175;
     */
    @Override // fkc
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
                cn7 cn7Var = (cn7) obj2;
                cn7Var.a2 = (String) obj;
                k97 k97Var = cn7Var.k2;
                pl.r(k97Var);
                pl.f3(k97Var, 100L);
                break;
            case 1:
                zn7 zn7Var = (zn7) obj2;
                View view = (View) obj;
                wa waVar = zn7Var.b;
                if (view instanceof yn7) {
                    waVar.getClass();
                    int S = RecyclerView.S(view);
                    rfc G = waVar.g3.G(S);
                    if (G != null) {
                        yn7 yn7Var = (yn7) view;
                        yn7Var.setPosition(zn7Var.c(S));
                        yn7Var.b(zn7Var.f == G.d, true);
                        boolean contains = zn7Var.e.contains(Integer.valueOf(G.d));
                        if (yn7Var.h != contains) {
                            yn7Var.h = contains;
                            yn7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 2:
                wa waVar2 = (wa) obj2;
                View view2 = (View) obj;
                if (view2 instanceof yn7) {
                    xhb xhbVar = (xhb) waVar2.o3;
                    xhbVar.b.getClass();
                    ((yn7) view2).setPosition(xhbVar.c(RecyclerView.S(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 3:
                eq7 eq7Var = (eq7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    eq7Var.y0();
                    break;
                }
                break;
            case 4:
                ((View) obj2).invalidate();
                break;
            case 5:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    cz7.s(2131749549, tL_starGiftUnique);
                    break;
                }
                break;
            case 6:
                ((b61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 7:
                fib fibVar = (fib) ((j38) obj2);
                bjb bjbVar = fibVar.y2;
                bjbVar.Y0.p((e97) obj);
                lfb lfbVar = bjbVar.L1;
                if (lfbVar != null && bjbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(lfbVar.y);
                    boolean z = !isEmpty;
                    ((zl8) bjbVar.k1.c).a(!bjbVar.Y0.j(), false);
                    bjbVar.k1.setVisibility(0);
                    bjbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new z98((byte) 18, (Object) fibVar, z)).start();
                }
                if (bjbVar.B0.i()) {
                    ArrayList arrayList2 = bjbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r7 < size) {
                            Object obj3 = arrayList2.get(r7);
                            r7++;
                            lfb lfbVar2 = ((an2) obj3).n;
                            if (lfbVar2 != null && lfbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                bjbVar.l0(i, true, true);
                break;
            case 8:
                n58 n58Var = (n58) obj2;
                Integer num = (Integer) obj;
                FrameLayout frameLayout = n58Var.h;
                if (n58Var.getContext() != null) {
                    r7 = n58Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num.intValue() - pl.n;
                    if (tla.p == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= pl.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((n58Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r7 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        j63 j63Var = j63.h;
                        duration.setInterpolator(j63Var).start();
                        n58Var.N.animate().alpha(intValue > pl.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(j63Var);
                        break;
                    }
                }
                break;
            case 9:
                ia8 ia8Var = (ia8) obj2;
                View view3 = (View) obj;
                pa8 pa8Var = ia8Var.q0;
                if (!(view3 instanceof la8)) {
                    if (!(view3 instanceof dsb)) {
                        if (!(view3 instanceof ha8)) {
                            if (!(view3 instanceof pj5)) {
                                if (!(view3 instanceof v98)) {
                                    if (!(view3 instanceof oa8)) {
                                        if (view3 instanceof ga8) {
                                            ((ga8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        ia8Var.l((oa8) view3);
                                        break;
                                    }
                                } else {
                                    ((v98) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(pa8Var.getThemedColor(lvb.d6));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(pa8Var.getThemedColor(lvb.d6));
                            ((ha8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(pa8Var.getThemedColor(lvb.d6));
                        ((dsb) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(pa8Var.getThemedColor(lvb.d6));
                    ((la8) view3).updateColors();
                    break;
                }
                break;
            case 10:
                ((da8) obj2).b((Canvas) obj);
                break;
            case 11:
                ((ga8) obj2).c.d();
                break;
            case 12:
                ujb ujbVar = (ujb) obj2;
                ujbVar.k1 = false;
                ujbVar.U();
                break;
            case 13:
                zd8 zd8Var = (zd8) obj2;
                zd8Var.A1.b(zd8Var.D1, true, 0, ((Long) obj).longValue());
                zd8Var.dismiss();
                break;
            case 14:
                kn8 kn8Var = (kn8) obj2;
                mn8 mn8Var = (mn8) obj;
                kn8Var.h = mn8Var;
                kn8Var.c.a(mn8Var, true);
                pl.f3(new vj8(kn8Var, (byte) 7), 200L);
                break;
            case 15:
                ((is1) obj2).D(((Integer) obj).intValue());
                break;
            case 16:
                xp8 xp8Var = (xp8) obj2;
                xp8Var.r = ((Integer) obj).intValue();
                View H1 = xp8Var.d.H1(4);
                if (H1 instanceof tsb) {
                    tsb tsbVar = (tsb) H1;
                    if (tsbVar.getFixedSize() <= 0 && xp8Var.r > 0) {
                        tsbVar.setText(xp8Var.a0());
                        xp8Var.Z(true);
                        break;
                    }
                }
                xp8Var.d.g3.O(true);
                xp8Var.Z(true);
                break;
            case 17:
                kfb kfbVar = (kfb) obj;
                amc amcVar = ((dt8) obj2).n;
                if (amcVar != null) {
                    amcVar.setHDRInfo(kfbVar);
                    break;
                }
                break;
            case 18:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.Q;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.F0(true);
                break;
            case 19:
                ya6[] ya6VarArr = (ya6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.a7;
                ViewPropertyAnimator scaleY = ya6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                j63 j63Var2 = j63.h;
                xq8.t(scaleY, j63Var2, 600L);
                ya6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(j63Var2).setDuration(600L).start();
                break;
            case 20:
                w59 w59Var = (w59) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (w59Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        w59Var.G = true;
                    } else {
                        w59Var.E = tL_messages_stickerSet;
                    }
                    w59Var.e();
                    break;
                }
                break;
            case 21:
                p69 p69Var = (p69) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                z69 z69Var = p69Var.b;
                if (!p69Var.F && tL_exportedContactToken != null) {
                    p69Var.r = tL_exportedContactToken;
                    p69Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = p69Var.c.b;
                    if (!TextUtils.equals(z69Var.f, str2) || z69Var.h) {
                        z69Var.f = str2;
                        z69Var.h = false;
                        z69Var.I5 = null;
                        z69Var.J5 = 0;
                    }
                    if (!TextUtils.equals(z69Var.d, str)) {
                        z69Var.d = str;
                        Utilities.e.b(new zo3(str, new r69(z69Var, str, (byte) 0)));
                    }
                    z69Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 22:
                z69 z69Var2 = (z69) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    z69Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                z69Var2.invalidate();
                break;
            case 23:
                q79 q79Var = (q79) obj2;
                q79Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", q79Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                bw1 bw1Var = new bw1(bundle);
                bw1Var.ba = true;
                q79Var.presentFragment(bw1Var);
                break;
            case 24:
                pl.v1((n52) obj2);
                pl.f3((Runnable) obj, 80L);
                break;
            case 25:
                b89 b89Var = (b89) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = b89Var.L;
                if (!b89Var.U) {
                    b89Var.J = bitmap;
                    Bitmap bitmap2 = b89Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    b89Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    b89Var.M = paint;
                    paint.setShader(b89Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    pl.i(colorMatrix, lvb.I.o() ? 0.08f : 1.25f);
                    pl.h(colorMatrix, lvb.I.o() ? 0.02f : -0.15f);
                    b89Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    b89Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    b89Var.J.recycle();
                    break;
                }
            case 26:
                ac9 ac9Var = (ac9) obj2;
                ac9Var.R1.setLoading(false);
                wn0.j(ac9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 27:
                ((Boolean) obj).getClass();
                ak9 ak9Var = ((ck9) obj2).d;
                if (ak9Var != null) {
                    ak9Var.run();
                    break;
                }
                break;
            case 28:
                ((nn9) obj2).Q.W1((TL_iv.RichMessage) obj);
                break;
            default:
                dp9 dp9Var = (dp9) obj2;
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str3;
                    dp9Var.T1(pageblockmath);
                    break;
                }
                break;
        }
    }
}
