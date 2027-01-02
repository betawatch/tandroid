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
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w57 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w57(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x03cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.O1.y) != false) goto L169;
     */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        float height;
        ArrayList<dsb> arrayList;
        byte b = this.a;
        int i = 2;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                f67 f67Var = (f67) obj2;
                f67Var.n.y(f67Var.f.W((View) obj));
                break;
            case 1:
                h77 h77Var = (h77) obj2;
                Integer num = (Integer) obj;
                h77Var.getClass();
                boolean z = num.intValue() - h77Var.d.d > pm.M(20.0f);
                h77Var.e0 = z;
                float f = h77Var.f0;
                if (z) {
                    f = Math.min(f, (h77Var.I.getHeight() - num.intValue()) - h77Var.g0.getMeasuredHeight());
                }
                h77Var.g0.animate().translationY(f - h77Var.g0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 2:
                mj7 mj7Var = (mj7) obj2;
                mj7Var.d2 = (String) obj;
                ci6 ci6Var = mj7Var.n2;
                pm.r(ci6Var);
                pm.i3(ci6Var, 100L);
                break;
            case 3:
                ok7 ok7Var = (ok7) obj2;
                View view = (View) obj;
                za zaVar = ok7Var.b;
                if (view instanceof nk7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    zef G = zaVar.j3.G(U);
                    if (G != null) {
                        nk7 nk7Var = (nk7) view;
                        nk7Var.setPosition(ok7Var.c(U));
                        nk7Var.b(ok7Var.f == G.d, true);
                        boolean contains = ok7Var.e.contains(Integer.valueOf(G.d));
                        if (nk7Var.h != contains) {
                            nk7Var.h = contains;
                            nk7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 4:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof nk7) {
                    b8b b8bVar = (b8b) zaVar2.r3;
                    b8bVar.b.getClass();
                    ((nk7) view2).setPosition(b8bVar.c(RecyclerView.U(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 5:
                xm7 xm7Var = (xm7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    xm7Var.z0();
                    break;
                }
                break;
            case 6:
                ((View) obj2).invalidate();
                break;
            case 7:
                kxc kxcVar = (kxc) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    ew7.s(2131749457, kxcVar);
                    break;
                }
                break;
            case 8:
                ((e61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 9:
                j8b j8bVar = (j8b) ((q08) obj2);
                e9b e9bVar = j8bVar.k2;
                e9bVar.b1.p((n57) obj);
                s5b s5bVar = e9bVar.O1;
                if (s5bVar != null && e9bVar.S1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(s5bVar.y);
                    boolean z2 = !isEmpty;
                    ((bi8) e9bVar.n1.c).a(!e9bVar.b1.j(), false);
                    e9bVar.n1.setVisibility(0);
                    e9bVar.n1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new hu7((Object) j8bVar, z2, (byte) 19)).start();
                }
                if (e9bVar.E0.i()) {
                    ArrayList arrayList2 = e9bVar.E0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            s5b s5bVar2 = ((uk2) obj3).n;
                            if (s5bVar2 != null && s5bVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                e9bVar.l0(i, true, true);
                break;
            case 10:
                q28 q28Var = (q28) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = q28Var.h;
                if (q28Var.getContext() != null) {
                    r8 = q28Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - pm.n;
                    if (yda.p == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= pm.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((q28Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        q33 q33Var = q33.h;
                        duration.setInterpolator(q33Var).start();
                        q28Var.Q.animate().alpha(intValue > pm.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(q33Var);
                        break;
                    }
                }
                break;
            case 11:
                v68 v68Var = (v68) obj2;
                View view3 = (View) obj;
                d78 d78Var = v68Var.t0;
                if (!(view3 instanceof y68)) {
                    if (!(view3 instanceof wre)) {
                        if (!(view3 instanceof u68)) {
                            if (!(view3 instanceof bh5)) {
                                if (!(view3 instanceof n68)) {
                                    if (!(view3 instanceof c78)) {
                                        if (view3 instanceof t68) {
                                            ((t68) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        v68Var.l((c78) view3);
                                        break;
                                    }
                                } else {
                                    ((n68) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(d78Var.getThemedColor(eve.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(d78Var.getThemedColor(eve.X5));
                            ((u68) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(d78Var.getThemedColor(eve.X5));
                        ((wre) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(d78Var.getThemedColor(eve.X5));
                    ((y68) view3).updateColors();
                    break;
                }
                break;
            case 12:
                ((r68) obj2).c((Canvas) obj);
                break;
            case 13:
                ((t68) obj2).c.d();
                break;
            case 14:
                v9b v9bVar = (v9b) obj2;
                v9bVar.n1 = false;
                v9bVar.U();
                break;
            case 15:
                ea8 ea8Var = (ea8) obj2;
                ea8Var.D1.o(ea8Var.G1, true, 0, ((Long) obj).longValue());
                ea8Var.dismiss();
                break;
            case 16:
                nj8 nj8Var = (nj8) obj2;
                pj8 pj8Var = (pj8) obj;
                nj8Var.h = pj8Var;
                nj8Var.c.a(pj8Var, true);
                pm.i3(new rb8(nj8Var, (byte) 20), 200L);
                break;
            case 17:
                ((lr1) obj2).E(((Integer) obj).intValue());
                break;
            case 18:
                ql8 ql8Var = (ql8) obj2;
                ql8Var.r = ((Integer) obj).intValue();
                View K1 = ql8Var.d.K1(4);
                if (K1 instanceof mse) {
                    mse mseVar = (mse) K1;
                    if (mseVar.getFixedSize() <= 0 && ql8Var.r > 0) {
                        mseVar.setText(ql8Var.g0());
                        ql8Var.e0(true);
                        break;
                    }
                }
                ql8Var.d.j3.O(true);
                ql8Var.e0(true);
                break;
            case 19:
                r5b r5bVar = (r5b) obj;
                xlf xlfVar = ((ro8) obj2).n;
                if (xlfVar != null) {
                    xlfVar.setHDRInfo(r5bVar);
                    break;
                }
                break;
            case 20:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.T;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.N0(true);
                break;
            case 21:
                x76[] x76VarArr = (x76[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.o7;
                ViewPropertyAnimator scaleY = x76VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                q33 q33Var2 = q33.h;
                qm8.u(scaleY, q33Var2, 600L);
                x76VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(q33Var2).setDuration(600L).start();
                break;
            case 22:
                t09 t09Var = (t09) obj2;
                jpd jpdVar = (jpd) obj;
                if (t09Var.H == null) {
                    if (jpdVar == null || jpdVar.documents == null) {
                        t09Var.J = true;
                    } else {
                        t09Var.H = jpdVar;
                    }
                    t09Var.e();
                    break;
                }
                break;
            case 23:
                l19 l19Var = (l19) obj2;
                ivb ivbVar = (ivb) obj;
                v19 v19Var = l19Var.b;
                if (!l19Var.I && ivbVar != null) {
                    l19Var.r = ivbVar;
                    l19Var.s = 0L;
                    String str = ivbVar.url;
                    String str2 = l19Var.c.b;
                    if (!TextUtils.equals(v19Var.f, str2) || v19Var.h) {
                        v19Var.f = str2;
                        v19Var.h = false;
                        v19Var.Q5 = null;
                        v19Var.R5 = 0;
                    }
                    if (!TextUtils.equals(v19Var.d, str)) {
                        v19Var.d = str;
                        Utilities.e.b(new ln3(str, new n19(v19Var, str, (byte) 0)));
                    }
                    v19Var.setLinkExpires(ivbVar.expires);
                    break;
                }
                break;
            case 24:
                v19 v19Var2 = (v19) obj2;
                jpd jpdVar2 = (jpd) obj;
                if (jpdVar2 != null && (arrayList = jpdVar2.documents) != null && !arrayList.isEmpty()) {
                    v19Var2.y8 = jpdVar2.documents.get(0);
                }
                v19Var2.invalidate();
                break;
            case 25:
                l29 l29Var = (l29) obj2;
                l29Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", l29Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                ku1 ku1Var = new ku1(bundle);
                ku1Var.la = true;
                l29Var.presentFragment(ku1Var);
                break;
            case 26:
                pm.x1((k51) obj2);
                pm.i3((Runnable) obj, 80L);
                break;
            case 27:
                v29 v29Var = (v29) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = v29Var.O;
                if (!v29Var.X) {
                    v29Var.M = bitmap;
                    Bitmap bitmap2 = v29Var.M;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    v29Var.N = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    v29Var.P = paint;
                    paint.setShader(v29Var.N);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    pm.i(colorMatrix, eve.I.o() ? 0.08f : 1.25f);
                    pm.h(colorMatrix, eve.I.o() ? 0.02f : -0.15f);
                    v29Var.P.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    v29Var.N.setLocalMatrix(matrix);
                    break;
                } else {
                    v29Var.M.recycle();
                    break;
                }
            case 28:
                j69 j69Var = (j69) obj2;
                j69Var.U1.setLoading(false);
                q3h.j(j69Var.getContext(), (bvb) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                ud9 ud9Var = ((xd9) obj2).h;
                if (ud9Var != null) {
                    ud9Var.run();
                    break;
                }
                break;
        }
    }
}
