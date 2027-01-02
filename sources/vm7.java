// default package

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class vm7 implements rx2, i14, z02, a68, g33, uu9, v4g, vu7, lze, gw8, z09, sf9, qk, ni2, jg9, cr9, zm4, unf, hga, r53, oia, cda {
    public final /* synthetic */ byte a;
    public Object b;

    public vm7(byte b) {
        this.a = b;
        switch (b) {
            case 20:
                break;
            case 21:
            default:
                this.b = new Paint(2);
                break;
            case 22:
                this.b = new HashSet();
                break;
        }
    }

    @Override // a68
    public final boolean A(String str, String str2, boolean z, p2c p2cVar, xlc xlcVar) {
        return false;
    }

    public final void A0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int Q = recyclerView.e.Q();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < Q; i11++) {
            z89 X = RecyclerView.X(recyclerView.e.P(i11));
            if (X != null && (i9 = X.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    X.n(i2 - i, false);
                } else {
                    X.n(i5, false);
                }
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            z89 z89Var = (z89) arrayList.get(i12);
            if (z89Var != null && (i8 = z89Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    z89Var.n(i2 - i, false);
                } else {
                    z89Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override // sf9
    public final void B0(CharSequence charSequence) {
        ji9 ji9Var = ((kf9) this.b).S;
        if (ji9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        ji9Var.a.D4(charSequence.toString());
    }

    @Override // jg9
    public final void C(kg9 kg9Var, int i, int i2) {
        ai9 ai9Var;
        fte textSelectionHelper;
        wl9 wl9Var = (wl9) this.b;
        if (wl9Var.J || i == i2 || (ai9Var = wl9Var.H) == null || (textSelectionHelper = ai9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        wl9Var.post(new j01((Object) this, (Object) kg9Var, i2, (Object) textSelectionHelper, i, (byte) 6));
    }

    public final laa C0(JSONObject jSONObject) {
        cba kciVar;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            kciVar = new qii((byte) 18);
        } else {
            kciVar = new kci((byte) 27);
        }
        return kciVar.d((asi) this.b, jSONObject);
    }

    @Override // i14
    public final void D0(String str) {
        wse wseVar;
        av3 editText;
        iw3[] iw3VarArr;
        y34 y34Var = ((q08) this.b).n0;
        if (!(y34Var instanceof wse) || (editText = (wseVar = (wse) y34Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = lw3.m(str, wseVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (iw3VarArr = (iw3[]) ((Spanned) m).getSpans(0, m.length(), iw3.class)) != null) {
                for (iw3 iw3Var : iw3VarArr) {
                    iw3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ni2
    public final boolean D1(float f, float f2) {
        yj9 yj9Var = (yj9) this.b;
        xj9 j0 = yj9Var.j0(f, f2);
        if (j0 == null || j0.b) {
            j0 = null;
        }
        yj9Var.g0 = j0;
        return j0 != null;
    }

    public void E0() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
                view2.requestFocus();
                view = view2;
            } else {
                view = view2.getRootView().findFocus();
            }
            if (view == null) {
                view = view2.getRootView().findViewById(R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new fe(view, (byte) 6));
        }
    }

    @Override // jg9
    public final void E1(kg9 kg9Var) {
        int length;
        Spanned spanned;
        boolean z;
        boolean z2;
        byte b;
        int i;
        kg9 editText;
        Editable text;
        wl9 wl9Var = (wl9) this.b;
        if (wl9Var.H == null || wl9Var.y == null) {
            return;
        }
        String obj = kg9Var.getText().toString();
        wl9Var.H.a.s3.b(wl9Var, null);
        String E = wl9.E(obj);
        byte b2 = 0;
        if (E != null) {
            ArrayList a = uf9.a(E);
            if (!a.isEmpty()) {
                wl9Var.C((uf9) a.get(0));
                return;
            }
        }
        int p = wl9.p(kg9Var.getText().toString());
        if (p != 0) {
            wl9Var.H.c(wl9Var.y, p);
            return;
        }
        d66 q = wl9.q(wl9Var.y, kg9Var.getText().toString());
        if (q != null) {
            wl9Var.H.d(wl9Var.y, (oic) q.f, q.b, q.c, q.d, q.e);
            return;
        }
        if ((wl9Var.y.b instanceof ekc) && wl9Var.f.length() > 0) {
            wl9Var.f();
            return;
        }
        ai9 ai9Var = wl9Var.H;
        em0 em0Var = wl9Var.y;
        ni9 ni9Var = ai9Var.a;
        ArrayList arrayList = ni9Var.A4;
        jgf jgfVar = ni9Var.j3;
        ArrayList arrayList2 = ni9Var.w3;
        int indexOf = arrayList2.indexOf(em0Var);
        if (indexOf >= 0) {
            gh9 gh9Var = ni9Var.U3;
            if (gh9Var != null) {
                gh9Var.d();
            }
            View L1 = ni9Var.L1(em0Var);
            boolean z3 = L1 instanceof wl9;
            if (z3) {
                kg9 editText2 = ((wl9) L1).getEditText();
                Spanned text2 = editText2.getText();
                length = editText2.getSelectionEnd();
                spanned = text2;
            } else {
                SpannableStringBuilder z4 = wl9.z(em0Var.b);
                length = z4.length();
                spanned = z4;
            }
            if (length < 0 || length > spanned.length()) {
                length = spanned.length();
            }
            if (spanned.length() == 0) {
                if (!em0Var.k.isEmpty()) {
                    ArrayList arrayList3 = em0Var.k;
                    arrayList3.remove(arrayList3.size() - 1);
                    ni9Var.C4();
                    jgfVar.O(false);
                    gh9 gh9Var2 = ni9Var.U3;
                    if (gh9Var2 != null) {
                        gh9Var2.h();
                    }
                    ni9Var.post(new mh9(ni9Var, em0Var, (byte) 27));
                    return;
                }
                if (em0Var.c > 0) {
                    ni9Var.y2(indexOf);
                    ni9Var.C4();
                    jgfVar.O(false);
                    gh9 gh9Var3 = ni9Var.U3;
                    if (gh9Var3 != null) {
                        gh9Var3.h();
                    }
                    ni9Var.post(new mh9(ni9Var, em0Var, (byte) 28));
                    return;
                }
            }
            CharSequence subSequence = spanned.subSequence(0, length);
            CharSequence subSequence2 = spanned.subSequence(length, spanned.length());
            oic oicVar = em0Var.b;
            ArrayList arrayList4 = em0Var.k;
            if (oicVar instanceof vic) {
                long a2 = xf9.a();
                qrc qrcVar = ((vic) em0Var.b).caption_text;
                if (qrcVar == null || (qrcVar instanceof fsc)) {
                    z = true;
                } else {
                    z = true;
                    ni9Var.x3.put(Long.valueOf(a2), qrcVar);
                }
                arrayList4.add(Long.valueOf(a2));
                oicVar = new akc();
                em0Var.b = oicVar;
                z2 = z;
            } else {
                z = true;
                z2 = false;
            }
            wl9.b(oicVar, subSequence);
            akc akcVar = new akc();
            wl9.b(akcVar, subSequence2);
            int i2 = em0Var.d;
            if (i2 > 0) {
                i2++;
            }
            em0 em0Var2 = new em0(akcVar, em0Var.c, i2);
            em0Var2.e = em0Var.e;
            em0Var2.k.addAll(arrayList4);
            int i3 = indexOf + 1;
            arrayList2.add(i3, em0Var2);
            ni9Var.C4();
            if (z2) {
                jgfVar.O(false);
                gh9 gh9Var4 = ni9Var.U3;
                if (gh9Var4 != null) {
                    gh9Var4.h();
                }
                ni9Var.post(new mh9(ni9Var, em0Var2, (byte) 29));
                return;
            }
            if (z3 && (text = (editText = ((wl9) L1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                editText.m2 = z;
                text.delete(length, text.length());
                editText.m2 = false;
            }
            jgfVar.T();
            ni9Var.z4(i3);
            int indexOf2 = arrayList.indexOf(em0Var2);
            if (indexOf2 < 0) {
                jgfVar.f();
            } else {
                i89 itemAnimator = ni9Var.getItemAnimator();
                ni9Var.setItemAnimator(null);
                jgfVar.i(indexOf2);
                if (em0Var.d <= 0 || (i = indexOf2 + 1) >= arrayList.size()) {
                    b = 1;
                } else {
                    b = 1;
                    jgfVar.m(i, (arrayList.size() - indexOf2) - 1);
                }
                ni9Var.post(new nh9(ni9Var, itemAnimator, b));
            }
            gh9 gh9Var5 = ni9Var.U3;
            if (gh9Var5 != null) {
                gh9Var5.h();
            }
            ni9Var.post(new vh9(ni9Var, em0Var2, b2));
        }
    }

    @Override // cda
    public final void F() {
        ((StickersActivity) this.b).k0();
    }

    @Override // i14
    public final int G() {
        return 0;
    }

    @Override // lze
    public final void G0(float f) {
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null) {
            return;
        }
        s5bVar.P = f;
        ro8Var.b();
    }

    @Override // oia
    public final float G1() {
        return b50.d(9.66f, wh0.h(((oxa) this.b).f0), 0);
    }

    @Override // unf
    public final boolean H() {
        return ((yx9) this.b).a0.i != null;
    }

    @Override // ni2
    public final boolean I1(View view, float f, float f2) {
        yj9 yj9Var = (yj9) this.b;
        if (yj9Var.g0 == null) {
            return false;
        }
        xj9 j0 = yj9Var.j0(f, f2);
        xj9 xj9Var = yj9Var.g0;
        if (j0 != xj9Var) {
            return false;
        }
        al9 al9Var = yj9Var.a;
        gb2 gb2Var = al9Var.F;
        if (gb2Var == null) {
            return true;
        }
        gb2Var.K0(al9Var.E, xj9Var.c);
        return true;
    }

    @Override // z02
    public final void J(o1 o1Var) {
        o1Var.run();
    }

    @Override // jg9
    public final boolean J1(boolean z) {
        em0 em0Var;
        wl9 wl9Var = (wl9) this.b;
        ai9 ai9Var = wl9Var.H;
        if (ai9Var == null || (em0Var = wl9Var.y) == null) {
            return false;
        }
        return ai9Var.a.e4(em0Var, z);
    }

    @Override // i14
    public final boolean J2() {
        return false;
    }

    @Override // jg9
    public final boolean K(kg9 kg9Var) {
        em0 em0Var;
        ClipData primaryClip;
        int indexOf;
        wl9 wl9Var = (wl9) this.b;
        ai9 ai9Var = wl9Var.H;
        if (ai9Var != null && (em0Var = wl9Var.y) != null) {
            ni9 ni9Var = ai9Var.a;
            ClipboardManager clipboardManager = (ClipboardManager) ni9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList G4 = ni9Var.G4(j8i.z(htmlText, hashMap));
                            if (!G4.isEmpty() && ((G4.size() != 1 || !ni9.K3((em0) G4.get(0))) && (indexOf = ni9Var.w3.indexOf(em0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(kg9Var.getSelectionStart(), kg9Var.getSelectionEnd()));
                                boolean U4 = ni9Var.U4(indexOf, indexOf, max, Math.max(max, Math.max(kg9Var.getSelectionStart(), kg9Var.getSelectionEnd())), G4);
                                if (U4 && !hashMap.isEmpty()) {
                                    ni9Var.x3.putAll(hashMap);
                                }
                                return U4;
                            }
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override // sf9
    public final ete K0() {
        return (kf9) this.b;
    }

    @Override // v4g
    public final void L(Canvas canvas, i4g i4gVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(i4gVar.a);
        canvas.save();
        canvas.concat(i4gVar.c);
        canvas.drawBitmap(i4gVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // oia
    public final int L1() {
        return ((oxa) this.b).g0;
    }

    @Override // lze
    public final void M() {
        ro8 ro8Var = (ro8) this.b;
        ro8Var.s(null, null, true);
        e9b e9bVar = ((u8b) ro8Var).G0;
        u8b u8bVar = e9bVar.b1;
        if (u8bVar != null) {
            u8bVar.s(null, null, true);
        }
        j8b j8bVar = e9bVar.z1;
        if (j8bVar != null) {
            j8bVar.h0();
        }
        v8b v8bVar = e9bVar.g1;
        if (v8bVar != null) {
            v8bVar.setHasRoundVideo(false);
        }
        s5b s5bVar = e9bVar.O1;
        if (s5bVar != null) {
            File file = s5bVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                s5bVar = e9bVar.O1;
                s5bVar.o0 = null;
            }
            if (s5bVar.p0 != null) {
                try {
                    new File(e9bVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                e9bVar.O1.p0 = null;
            }
        }
    }

    @Override // oia
    public final void N(boolean z) {
        oxa oxaVar = (oxa) this.b;
        wn0 wn0Var = oxaVar.c0;
        if (wn0Var != null) {
            wn0Var.a(z, true);
        }
        h45 h45Var = oxaVar.s;
        if (h45Var != null) {
            h45Var.invalidate();
        }
    }

    @Override // lze
    public final void N1(float f, int i) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null || (arrayList = s5bVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((s5b) ro8Var.d.T.get(i)).W = f;
    }

    @Override // ni2
    public final boolean N2() {
        return true;
    }

    @Override // hga
    public final void P() {
        ((uv5) this.b).k();
    }

    @Override // ni2
    public final void P0() {
        yj9 yj9Var = (yj9) this.b;
        yj9Var.m0(yj9Var.g0);
    }

    @Override // i14
    public final boolean P2() {
        return false;
    }

    @Override // lze
    public final void Q(boolean z, float f) {
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar != null) {
            s5bVar.Z = f;
            s5bVar.j = true;
            aof aofVar = ro8Var.e;
            if (aofVar == null || aofVar.U() == -9223372036854775807L) {
                return;
            }
            ro8Var.m((long) (f * ro8Var.e.U()));
        }
    }

    @Override // jg9
    public final void Q0(CharSequence charSequence) {
        ai9 ai9Var = ((wl9) this.b).H;
        if (ai9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        ai9Var.a.D4(charSequence.toString());
    }

    @Override // g33
    public final void R0(boolean z) {
        ((xa8) this.b).c.setAspectLock(z);
    }

    @Override // gw8
    public final void S() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // lze
    public final void S1(float f) {
        s5b s5bVar = ((ro8) this.b).d;
        if (s5bVar == null) {
            return;
        }
        s5bVar.a0 = f;
        s5bVar.j = true;
    }

    @Override // g33
    public final void S2() {
        wa8 wa8Var = ((xa8) this.b).a;
        if (wa8Var != null) {
            PhotoViewer photoViewer = ((ud8) wa8Var).a;
            if (photoViewer.g2 == 1) {
                photoViewer.K2 = true;
                photoViewer.C2();
            }
        }
    }

    @Override // r53
    public final long T(long j, long j2) {
        return 0L;
    }

    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f12 f12Var;
        i48 i48Var = (i48) this.b;
        if (i48Var.getParentActivity() == null || (f12Var = i48Var.V0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                f12Var.X(i);
                i48Var.Q1(i);
                return;
            }
            f12Var.V(true);
        }
        HashMap<Object, Object> selectedPhotos = i48Var.V0.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = i48Var.V0.s1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            vp6 vp6Var = (vp6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            t6a t6aVar = new t6a();
            String str = vp6Var.h;
            if (str != null) {
                t6aVar.c = str;
            } else {
                t6aVar.c = vp6Var.I;
            }
            arrayList.add(t6aVar);
            vp6Var.e();
        }
        i48Var.R1(arrayList);
    }

    @Override // lze
    public final void U(float f) {
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null) {
            return;
        }
        s5bVar.s0 = f;
        s5bVar.j = true;
        ro8Var.y(true);
    }

    @Override // sf9
    public final em0 U0() {
        return ((kf9) this.b).a;
    }

    @Override // hga
    public final c8 V(String str) {
        c8 g = ((uv5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override // lze
    public final void V0(long j) {
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null) {
            return;
        }
        s5bVar.r0 = j;
        s5bVar.j = true;
        ro8Var.y(true);
    }

    @Override // cda
    public final boolean W() {
        ((StickersActivity) this.b).k0();
        return true;
    }

    @Override // sf9
    public final boolean W0() {
        ji9 ji9Var = ((kf9) this.b).S;
        return ji9Var != null && ji9Var.a.e5();
    }

    @Override // lze
    public final void X(boolean z) {
        ro8 ro8Var = (ro8) this.b;
        if (ro8Var.i()) {
            ro8Var.I.getClass();
        }
        ro8Var.x(-4, z);
    }

    @Override // lze
    public final void X1() {
        ((ro8) this.b).p(null);
    }

    @Override // jg9
    public final boolean Y(kg9 kg9Var) {
        em0 em0Var;
        wl9 wl9Var = (wl9) this.b;
        ai9 ai9Var = wl9Var.H;
        if (ai9Var == null || (em0Var = wl9Var.y) == null) {
            return false;
        }
        return ai9Var.a.d4(em0Var, false);
    }

    @Override // sf9
    public final void Y0(int i, int i2) {
        gh9 gh9Var;
        ji9 ji9Var = ((kf9) this.b).S;
        if (ji9Var == null || (gh9Var = ji9Var.a.U3) == null) {
            return;
        }
        gh9Var.f(i, i2);
    }

    @Override // a68
    public final void Z(nje njeVar) {
        m mVar = (m) this.b;
        mVar.M0 = njeVar;
        mVar.P0(njeVar.info);
    }

    @Override // lze
    public final void Z1(float f) {
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null) {
            return;
        }
        s5bVar.t0 = f;
        s5bVar.j = true;
        ro8Var.y(true);
    }

    @Override // i14
    public final long a() {
        return 0L;
    }

    @Override // i14
    public final boolean a0() {
        return false;
    }

    @Override // ni2
    public final void a1() {
        yj9 yj9Var = (yj9) this.b;
        yj9Var.m0(null);
        yj9Var.g0 = null;
    }

    @Override // i14, f2b
    public final boolean b() {
        return false;
    }

    @Override // ni2
    public final void b0(float f, float f2) {
        al9 al9Var;
        gb2 gb2Var;
        yj9 yj9Var = (yj9) this.b;
        xj9 xj9Var = yj9Var.g0;
        if (xj9Var == null || (gb2Var = (al9Var = yj9Var.a).F) == null) {
            return;
        }
        gb2Var.p1(al9Var.E, xj9Var.c);
    }

    @Override // lze
    public final void b1(boolean z) {
        np9 np9Var;
        e9b e9bVar = ((u8b) ((ro8) this.b)).G0;
        j8b j8bVar = e9bVar.z1;
        if (j8bVar != null) {
            np9 np9Var2 = null;
            if (!z) {
                if (j8bVar.getSelectedEntity() instanceof np9) {
                    e9bVar.z1.x0(null, true);
                    return;
                }
                return;
            }
            if (j8bVar.getSelectedEntity() instanceof np9) {
                return;
            }
            m08 m08Var = e9bVar.z1.v0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= m08Var.getChildCount()) {
                    np9Var = null;
                    break;
                }
                View childAt = m08Var.getChildAt(i2);
                if (childAt instanceof np9) {
                    np9Var = (np9) childAt;
                    break;
                }
                i2++;
            }
            if (np9Var != null) {
                j8b j8bVar2 = e9bVar.z1;
                m08 m08Var2 = j8bVar2.v0;
                while (true) {
                    if (i >= m08Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = m08Var2.getChildAt(i);
                    if (childAt2 instanceof np9) {
                        np9Var2 = (np9) childAt2;
                        break;
                    }
                    i++;
                }
                j8bVar2.x0(np9Var2, true);
            }
        }
    }

    @Override // r53
    public final long c(long j) {
        return 0L;
    }

    @Override // z09
    public final void c0(a19 a19Var) {
        h19 h19Var = (h19) this.b;
        FrameLayout frameLayout = h19Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(a19Var);
        }
        if (h19Var.J == a19Var) {
            h19Var.J = null;
        }
        v19 v19Var = h19Var.d;
        if (v19Var != null) {
            v19Var.setScanHidden(false);
        }
    }

    @Override // lze
    public final void c1(float f, int i) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null || (arrayList = s5bVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((s5b) ro8Var.d.T.get(i)).V = f;
    }

    @Override // sf9, jg9
    public final void d(kg9 kg9Var) {
        switch (this.a) {
            case 14:
                ji9 ji9Var = ((kf9) this.b).S;
                if (ji9Var != null) {
                    ni9 ni9Var = ji9Var.a;
                    ni9Var.r4(kg9Var);
                    ni9Var.s3.q(kg9Var, true);
                    break;
                }
                break;
            default:
                ai9 ai9Var = ((wl9) this.b).H;
                if (ai9Var != null) {
                    ni9 ni9Var2 = ai9Var.a;
                    ni9Var2.r4(kg9Var);
                    ni9Var2.s3.q(kg9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // rx2
    public final void d0(ox2 ox2Var) {
        xm7 xm7Var = (xm7) this.b;
        xm7Var.w1 = true;
        String str = ox2Var.c;
        xm7Var.G1.setText(str);
        xm7Var.C0(str, ox2Var);
        xm7Var.w1 = false;
        pm.i3(new ht6(this, (byte) 20), 300L);
        xm7Var.I1.requestFocus();
        wm7 wm7Var = xm7Var.I1;
        wm7Var.setSelection(wm7Var.length());
    }

    @Override // z02
    public final void d1() {
        pm.x1(((i48) this.b).fragmentView.findFocus());
    }

    @Override // uu9
    public final void e(float f) {
        ec8 ec8Var = (ec8) this.b;
        dc8[] dc8VarArr = ec8Var.n;
        if (f != 1.0f || dc8VarArr[1].getVisibility() == 0) {
            if (ec8Var.w) {
                dc8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                dc8VarArr[1].setTranslationX(dc8VarArr[0].getMeasuredWidth() - (f * dc8VarArr[0].getMeasuredWidth()));
            } else {
                dc8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                dc8VarArr[1].setTranslationX((f * dc8VarArr[0].getMeasuredWidth()) - dc8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                dc8 dc8Var = dc8VarArr[0];
                dc8VarArr[0] = dc8VarArr[1];
                dc8VarArr[1] = dc8Var;
                dc8Var.setVisibility(8);
            }
        }
    }

    @Override // r53
    public final boolean e0() {
        return true;
    }

    @Override // i14, f2b
    public final boolean f() {
        return false;
    }

    @Override // jg9
    public final void f0() {
        em0 em0Var;
        wl9 wl9Var = (wl9) this.b;
        ai9 ai9Var = wl9Var.H;
        if (ai9Var == null || (em0Var = wl9Var.y) == null) {
            return;
        }
        ai9Var.a.d4(em0Var, true);
    }

    @Override // sf9
    public final void f1() {
        ji9 ji9Var = ((kf9) this.b).S;
        if (ji9Var != null) {
            ni9 ni9Var = ji9Var.a;
            gh9 gh9Var = ni9Var.U3;
            if (gh9Var != null) {
                gh9Var.g();
            }
            ni9Var.s3.onContentChanged();
        }
    }

    @Override // lze
    public final void f2(int i, long j) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null || (arrayList = s5bVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((s5b) ro8Var.d.T.get(i)).X = j;
    }

    @Override // uu9
    public final void g(int i, boolean z) {
        ec8 ec8Var = (ec8) this.b;
        dc8[] dc8VarArr = ec8Var.n;
        if (dc8VarArr[0].e == i) {
            return;
        }
        ec8Var.e = i == ec8Var.h.getFirstTabId();
        dc8 dc8Var = dc8VarArr[1];
        dc8Var.e = i;
        dc8Var.setVisibility(0);
        ec8Var.w0(true);
        ec8Var.w = z;
        t7 t7Var = ec8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(md6.M0(2131745290, null));
        } else {
            t7Var.setSearchFieldHint(md6.M0(2131745293, null));
        }
    }

    @Override // r53
    public final long g0() {
        return 0L;
    }

    @Override // lze
    public final void g1(float f) {
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null) {
            return;
        }
        s5bVar.F = f;
        s5bVar.j = true;
        ro8Var.w(true);
    }

    @Override // ni2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // gw8
    public final void h(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override // r53
    public final long h0(long j) {
        return 1L;
    }

    @Override // g33
    public final void h2(boolean z) {
        wa8 wa8Var = ((xa8) this.b).a;
        if (wa8Var != null) {
            ((ud8) wa8Var).a(z);
        }
    }

    @Override // hga
    public final c8 i0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        uv5 uv5Var = (uv5) this.b;
        int A = uv5Var.A();
        uv5Var.b(i, str, new pq6((Object) runnable, z2, (Object) uv5Var, (byte) 24), z);
        View z3 = uv5Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override // i14
    public final void i1() {
        q08 q08Var = (q08) this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q08Var.m1, q08Var.getContext());
        String M0 = md6.M0(2131751991, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131751992, null);
        alertDialog$Builder.j(md6.M0(2131752022, null), new ws7(this, (byte) 7));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // lze
    public final void j(int i) {
        vk2 vk2Var = ((ro8) this.b).I;
        if (vk2Var != null) {
            ArrayList arrayList = vk2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                uk2 uk2Var = (uk2) obj;
                if (uk2Var.a == i) {
                    uk2Var.b.f(true, 1.0f);
                    vk2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // r53
    public final long j0(long j, long j2) {
        return 1L;
    }

    @Override // lze
    public final void k(float f) {
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null) {
            return;
        }
        s5bVar.u0 = f;
        s5bVar.j = true;
        ro8Var.b();
    }

    public final void k0(da9 da9Var) {
        for (int i = 0; i < da9Var.d; i++) {
            ((HashSet) this.b).add(new m8a(((Integer) da9Var.get(i)).intValue()));
        }
    }

    public final int l0(int[] iArr, int i) {
        int[] iArr2;
        int b;
        vv4 vv4Var;
        int b2;
        short s;
        int[] iArr3;
        int i2;
        int length = iArr.length;
        uv4 uv4Var = (uv4) this.b;
        short s2 = uv4Var.e;
        vv4 vv4Var2 = uv4Var.c;
        boolean z = uv4Var.g;
        short s3 = uv4Var.e;
        if (length >= s2) {
            throw new f99("Received data length exceeds field maximum");
        }
        if (i < 0 || i > iArr.length) {
            throw new f99("Invalid number of error correction codewords");
        }
        int i3 = 0;
        for (int i4 : iArr) {
            if (i4 < 0 || i4 >= s3) {
                throw new f99("Invalid codeword value");
            }
        }
        int i5 = s3 - 1;
        int i6 = (z ? 1 : 0) % i5;
        if (i6 < 0) {
            i6 += i5;
        }
        int[] iArr4 = null;
        for (int i7 = 0; i7 < i; i7++) {
            int b3 = uv4Var.b(iArr, i6);
            if (b3 != 0) {
                if (iArr4 == null) {
                    iArr4 = new int[i];
                }
                iArr4[(i - 1) - i7] = b3;
            }
            i6++;
            if (i6 == i5) {
                i6 = 0;
            }
        }
        if (iArr4 == null) {
            return 0;
        }
        vv4 vv4Var3 = new vv4(uv4Var, iArr4);
        int i8 = 1;
        vv4 a = uv4Var.a(i, 1);
        if (a.c() < vv4Var3.c()) {
            r28.d();
            return 0;
        }
        vv4 vv4Var4 = uv4Var.d;
        vv4 vv4Var5 = vv4Var2;
        while (!vv4Var3.d() && (vv4Var3.c() << i8) >= i) {
            if (vv4Var3.d()) {
                throw new f99("r_{i-1} was zero");
            }
            int c = uv4Var.c(vv4Var3.b(vv4Var3.c()));
            vv4 vv4Var6 = vv4Var2;
            while (a.c() >= vv4Var3.c() && !a.d()) {
                int c2 = a.c() - vv4Var3.c();
                int e = uv4Var.e(a.b(a.c()), c);
                vv4Var6 = vv4Var6.a(uv4Var.a(c2, e));
                a = a.a(vv4Var3.g(c2, e));
                i8 = i8;
            }
            int i9 = i8;
            vv4 a2 = vv4Var6.f(vv4Var4).a(vv4Var5);
            if (!a.d() && a.c() >= vv4Var3.c()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + a + ", rLast: " + vv4Var3);
            }
            vv4 vv4Var7 = a;
            a = vv4Var3;
            vv4Var3 = vv4Var7;
            vv4Var5 = vv4Var4;
            vv4Var4 = a2;
            i8 = i9;
        }
        int i10 = i8;
        int b4 = vv4Var4.b(0);
        if (b4 == 0) {
            throw new f99("sigmaTilde(0) was zero");
        }
        int c3 = uv4Var.c(b4);
        vv4 e2 = vv4Var4.e(c3);
        vv4 e3 = vv4Var3.e(c3);
        if (e3.d() || e3.c() >= e2.c()) {
            throw new f99("Error evaluator degree is not less than error locator degree");
        }
        vv4[] vv4VarArr = new vv4[2];
        vv4VarArr[0] = e2;
        vv4VarArr[i10] = e3;
        vv4 vv4Var8 = vv4VarArr[0];
        vv4 vv4Var9 = vv4VarArr[i10];
        int c4 = vv4Var8.c();
        if (c4 == i10) {
            iArr2 = new int[]{vv4Var8.b(i10)};
        } else {
            int[] iArr5 = new int[c4];
            int i11 = 0;
            for (int i12 = 1; i12 < s3 && i11 < c4; i12++) {
                if (i12 == 0) {
                    b = vv4Var8.b(0);
                } else {
                    uv4 uv4Var2 = vv4Var8.a;
                    b = uv4Var2.b(vv4Var8.b, uv4Var2.d(i12));
                }
                if (b == 0) {
                    iArr5[i11] = uv4Var.c(i12);
                    i11++;
                }
            }
            if (i11 != c4) {
                throw new f99("Error locator degree does not match number of roots");
            }
            iArr2 = iArr5;
        }
        int length2 = iArr2.length;
        int[] iArr6 = new int[length2];
        for (int i13 = 0; i13 < iArr2.length; i13++) {
            int length3 = (iArr.length - 1) - uv4Var.d(iArr2[i13]);
            if (length3 < 0) {
                throw new f99("Bad error location");
            }
            iArr6[i13] = length3;
        }
        int length4 = iArr2.length;
        int[] iArr7 = new int[length4];
        int i14 = s3 - 1;
        int i15 = (z ? 1 : 0) % i14;
        if (i15 < 0) {
            i15 += i14;
        }
        int i16 = 0;
        while (i16 < length4) {
            int c5 = uv4Var.c(iArr2[i16]);
            int d = uv4Var.d(c5);
            int i17 = 1;
            while (i3 < length4) {
                if (i16 != i3) {
                    i17 = uv4Var.e(i17, uv4Var.f(iArr2[i3], d) ^ 1);
                }
                i3++;
            }
            if (c5 == 0) {
                b2 = vv4Var9.b(0);
                vv4Var = vv4Var9;
            } else {
                uv4 uv4Var3 = vv4Var9.a;
                vv4Var = vv4Var9;
                b2 = uv4Var3.b(vv4Var9.b, uv4Var3.d(c5));
            }
            int e4 = uv4Var.e(b2, uv4Var.c(i17));
            iArr7[i16] = e4;
            if (i15 != 0) {
                if (i15 == 1) {
                    s = s3;
                    iArr3 = iArr6;
                } else {
                    s = s3;
                    iArr3 = iArr6;
                    int i18 = (int) ((d * i15) % i14);
                    int[] iArr8 = uv4Var.a;
                    if (i18 < 0 || i18 >= iArr8.length) {
                        int i19 = s - 1;
                        int i20 = i18 % i19;
                        if (i20 < 0) {
                            i20 += i19;
                        }
                        i2 = iArr8[i20];
                    } else {
                        i2 = iArr8[i18];
                    }
                    c5 = i2;
                }
                iArr7[i16] = uv4Var.e(e4, c5);
            } else {
                s = s3;
                iArr3 = iArr6;
            }
            i16++;
            s3 = s;
            iArr6 = iArr3;
            i3 = 0;
            vv4Var9 = vv4Var;
        }
        int[] iArr9 = iArr6;
        for (int i21 = 0; i21 < length2; i21++) {
            int i22 = iArr9[i21];
            iArr[i22] = iArr[i22] ^ iArr7[i21];
        }
        return iArr2.length;
    }

    @Override // i14
    public final void l1(long j, dsb dsbVar, String str, boolean z) {
        pn pnVar;
        av3 editText = ((wse) ((q08) this.b).n0).getEditText();
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (dsbVar != null) {
                pnVar = new pn(dsbVar.id, 1.0f, editText.getPaint().getFontMetricsInt());
                pnVar.document = dsbVar;
            } else {
                pnVar = new pn(j, 1.0f, editText.getPaint().getFontMetricsInt());
            }
            spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // lze
    public final void l2(long j) {
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null) {
            return;
        }
        s5bVar.D = j;
        s5bVar.j = true;
        ro8Var.w(true);
    }

    @Override // jg9
    public final void m1(Editable editable) {
        em0 em0Var;
        wl9 wl9Var = (wl9) this.b;
        if (wl9Var.y != null) {
            wl9Var.D(editable);
            wl9Var.K();
            wl9.b(wl9Var.y.b, editable);
            wl9Var.B();
            wl9Var.G();
            int i = 0;
            if (wl9Var.m() && !wl9Var.j()) {
                ((vic) wl9Var.y.b).collapsed = false;
            }
            wl9Var.H();
            ai9 ai9Var = wl9Var.H;
            if (ai9Var != null) {
                ni9 ni9Var = ai9Var.a;
                gh9 gh9Var = ni9Var.U3;
                if (gh9Var != null) {
                    gh9Var.g();
                }
                ni9Var.s3.onContentChanged();
            }
            ai9 ai9Var2 = wl9Var.H;
            if (ai9Var2 != null) {
                ai9Var2.a.s3.b(wl9Var, wl9.E(editable.toString()));
            }
            String obj = editable.toString();
            em0 em0Var2 = wl9Var.y;
            if (em0Var2 != null && obj != null && em0Var2.c == 0 && (em0Var2.b instanceof akc) && obj.equals("> ")) {
                i = 6;
            }
            if (i == 0 || wl9Var.H == null) {
                d66 r = wl9.r(wl9Var.y, editable.toString());
                if (r != null && wl9Var.H != null) {
                    wl9Var.post(new qv8(this, wl9Var.y, r, (byte) 12));
                }
            } else {
                wl9Var.post(new oc4((Object) this, (Object) wl9Var.y, i, (byte) 14));
            }
            if (wl9Var.c0 || ((em0Var = wl9Var.y) != null && (em0Var.b instanceof ekc))) {
                wl9Var.invalidate();
            }
        }
    }

    @Override // r53
    public final long n(long j, long j2) {
        return 0L;
    }

    public final void n0(ka kaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = kaVar.a;
        if (b == 1) {
            recyclerView.y.U(recyclerView, kaVar.b, kaVar.d);
            return;
        }
        if (b == 2) {
            recyclerView.y.X(recyclerView, kaVar.b, kaVar.d);
        } else if (b == 4) {
            recyclerView.y.Z(recyclerView, kaVar.b, kaVar.d, kaVar.c);
        } else {
            if (b != 8) {
                return;
            }
            recyclerView.y.W(recyclerView, kaVar.b, kaVar.d);
        }
    }

    @Override // jg9
    public final boolean o() {
        wl9 wl9Var = (wl9) this.b;
        ai9 ai9Var = wl9Var.H;
        if (ai9Var == null || wl9Var.y == null) {
            return false;
        }
        return ai9Var.a.e5();
    }

    @Override // lze
    public final void o0(float f, int i) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null || (arrayList = s5bVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((s5b) ro8Var.d.T.get(i)).P = f;
    }

    @Override // lze
    public final void o1(float f) {
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null) {
            return;
        }
        s5bVar.E = f;
        s5bVar.j = true;
        ro8Var.w(true);
    }

    @Override // cr9
    public final void onRejoinRequested() {
        pm.h3(new vf9(this, (byte) 13));
    }

    @Override // cr9
    public final void onStreamChannels(ArrayList arrayList) {
        pm.h3(new hf9(this, arrayList, (byte) 19));
    }

    @Override // r53
    public final long p(long j, long j2) {
        return -9223372036854775807L;
    }

    public void p0() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // zm4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(an4 an4Var, iw2 iw2Var) {
        f2 f2Var;
        int i;
        wr9 wr9Var;
        if (iw2Var instanceof f2) {
            f2Var = (f2) iw2Var;
            int i2 = f2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                f2Var.d = i2 - TLObject.FLAG_31;
                Object obj = f2Var.b;
                i = f2Var.d;
                egf egfVar = egf.a;
                if (i != 0) {
                    d8i.b(obj);
                    wr9 wr9Var2 = new wr9(an4Var, f2Var.getContext());
                    try {
                        f2Var.a = wr9Var2;
                        f2Var.d = 1;
                        try {
                            Object invoke = ((bt4) this.b).invoke(wr9Var2, f2Var);
                            dx2 dx2Var = dx2.a;
                            if (invoke != dx2Var) {
                                invoke = egfVar;
                            }
                            if (invoke == dx2Var) {
                                return dx2Var;
                            }
                            wr9Var = wr9Var2;
                        } catch (Throwable th) {
                            th = th;
                            wr9Var = wr9Var2;
                            wr9Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wr9Var = f2Var.a;
                    try {
                        d8i.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        wr9Var.releaseIntercepted();
                        throw th;
                    }
                }
                wr9Var.releaseIntercepted();
                return egfVar;
            }
        }
        f2Var = new f2(this, iw2Var);
        Object obj2 = f2Var.b;
        i = f2Var.d;
        egf egfVar2 = egf.a;
        if (i != 0) {
        }
        wr9Var.releaseIntercepted();
        return egfVar2;
    }

    @Override // sf9
    public final void r() {
        kf9 kf9Var = (kf9) this.b;
        ji9 ji9Var = kf9Var.S;
        if (ji9Var != null) {
            ji9Var.a.c4(kf9Var.a);
        }
    }

    @Override // g33
    public final void r0() {
        wa8 wa8Var = ((xa8) this.b).a;
        if (wa8Var != null) {
            ((ud8) wa8Var).a.i0.invalidate();
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        tk8 tk8Var = (tk8) this.b;
        wr5 g = mbgVar.a.g(519);
        tk8Var.r = g;
        tk8Var.d.setPadding(g.a, g.b, g.c, g.d);
        tk8Var.c.requestLayout();
        return mbg.b;
    }

    @Override // r53
    public final z39 s(long j) {
        return (z39) this.b;
    }

    @Override // i14
    public final boolean s0() {
        return false;
    }

    @Override // z02
    public final boolean s2() {
        return false;
    }

    @Override // lze
    public final void t(float f) {
        ro8 ro8Var = (ro8) this.b;
        s5b s5bVar = ro8Var.d;
        if (s5bVar == null) {
            return;
        }
        s5bVar.G = f;
        s5bVar.j = true;
        ro8Var.b();
    }

    @Override // unf
    public final void t0(boolean z, float[] fArr) {
        ((yx9) this.b).a0.d(z, fArr);
    }

    @Override // sf9
    public final void t1() {
        ji9 ji9Var = ((kf9) this.b).S;
        if (ji9Var != null) {
            ji9Var.a.f4();
        }
    }

    @Override // jg9
    public final void u(int i, int i2) {
        gh9 gh9Var;
        wl9 wl9Var = (wl9) this.b;
        ai9 ai9Var = wl9Var.H;
        if (ai9Var == null || wl9Var.y == null || (gh9Var = ai9Var.a.U3) == null) {
            return;
        }
        gh9Var.f(i, i2);
    }

    @Override // sf9
    public final fte u0() {
        ji9 ji9Var = ((kf9) this.b).S;
        if (ji9Var != null) {
            return ji9Var.a.getTextSelectionHelper();
        }
        return null;
    }

    @Override // z09
    public final void v(String str) {
        h19 h19Var = (h19) this.b;
        if (h19Var.getParentActivity() != null) {
            i4h.u(h19Var.getParentActivity(), str);
        }
    }

    public final void v0(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int Q = recyclerView.e.Q();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < Q; i6++) {
            View P = recyclerView.e.P(i6);
            z89 X = RecyclerView.X(P);
            if (X != null && !X.r() && (i4 = X.c) >= i && i4 < i5) {
                X.a(2);
                if (obj == null) {
                    X.a(1024);
                } else if ((X.l & 1024) == 0) {
                    if (X.m == null) {
                        ArrayList arrayList = new ArrayList();
                        X.m = arrayList;
                        X.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    X.m.add(obj);
                }
                ((l89) P.getLayoutParams()).c = true;
            }
        }
        bh2 bh2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) bh2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            z89 z89Var = (z89) arrayList2.get(size);
            if (z89Var != null && (i3 = z89Var.c) >= i && i3 < i5) {
                z89Var.a(2);
                bh2Var.g(size);
            }
        }
        recyclerView.C0 = true;
    }

    @Override // ni2
    public final void w(float f, float f2) {
        yj9 yj9Var = (yj9) this.b;
        xj9 j0 = yj9Var.j0(f, f2);
        xj9 xj9Var = yj9Var.g0;
        if (j0 != xj9Var) {
            xj9Var = null;
        }
        yj9Var.m0(xj9Var);
    }

    public final void w0(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int Q = recyclerView.e.Q();
        for (int i3 = 0; i3 < Q; i3++) {
            z89 X = RecyclerView.X(recyclerView.e.P(i3));
            if (X != null && !X.r() && X.c >= i) {
                X.n(i2, false);
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            z89 z89Var = (z89) arrayList.get(i4);
            if (z89Var != null && z89Var.c >= i) {
                z89Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override // uu9
    public final boolean w1(int i, View view) {
        return false;
    }

    @Override // lze
    public final void x(long j, boolean z) {
        ro8 ro8Var = (ro8) this.b;
        if (!z) {
            ro8Var.m(j);
            return;
        }
        aof aofVar = ro8Var.e;
        if (aofVar != null) {
            aofVar.p0(j, true);
            return;
        }
        if (ro8Var.i()) {
            ro8Var.I.m(j, true);
            return;
        }
        aof aofVar2 = ro8Var.H;
        if (aofVar2 != null) {
            aofVar2.p0(j, false);
        }
    }

    @Override // z02
    public final boolean x0() {
        return false;
    }

    @Override // i14
    public final float x1() {
        return 0.0f;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        ch9 ch9Var = (ch9) this.b;
        ch9Var.E0(i, i2, z);
        h77 h77Var = ch9Var.S0;
        if (h77Var != null) {
            h77Var.g();
            ch9Var.S0 = null;
        }
    }

    @Override // ni2
    public final boolean y0() {
        return true;
    }

    @Override // i14
    public final boolean z0() {
        av3 editText = ((wse) ((q08) this.b).n0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // i14
    public final void B1() {
    }

    @Override // z02
    public final void O0() {
    }

    @Override // i14
    public final void Y1() {
    }

    @Override // uu9
    public final void i() {
    }

    @Override // i14
    public final void o2() {
    }

    @Override // a68
    public final void z() {
    }

    @Override // a68
    public final void D(oed oedVar) {
    }

    @Override // i14
    public final void H1(int i) {
    }

    @Override // i14
    public final void H2(long j) {
    }

    @Override // i14
    public final void M2(vzc vzcVar) {
    }

    @Override // i14
    public final void R(ddf ddfVar) {
    }

    @Override // i14
    public final void W1(ArrayList arrayList) {
    }

    @Override // i14
    public final void e1(vzc vzcVar) {
    }

    @Override // z02
    public final void k1(Object obj) {
    }

    @Override // i14
    public final void m0(int i) {
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
    }

    public /* synthetic */ vm7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ vm7(dk8 dk8Var) {
        this.a = (byte) 11;
        this.b = (msg) dk8Var.b;
    }

    @Override // i14
    public final void E(Object obj, Object obj2) {
    }

    @Override // r53
    public final long l(long j, long j2) {
        return j2;
    }

    @Override // ni2
    public final void B(View view, float f, float f2) {
    }

    @Override // i14
    public final void G2(uzc uzcVar, a5c a5cVar, boolean z) {
    }

    @Override // ni2
    public final void m(View view, float f, float f2) {
    }

    @Override // ni2
    public final void u2(View view, float f, float f2) {
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // i14
    public final void O(View view, dsb dsbVar, String str, Object obj, j57 j57Var, boolean z, int i) {
    }

    @Override // i14
    public final void k2(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }
}
