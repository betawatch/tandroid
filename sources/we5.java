// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class we5 extends d6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ uf5 b;

    public we5(uf5 uf5Var, LaunchActivity launchActivity) {
        this.b = uf5Var;
        this.a = launchActivity;
    }

    @Override // d6
    public final void b(int i) {
        VoIPService sharedInstance;
        int v0;
        uf5 uf5Var = this.b;
        c8 c8Var = uf5Var.e3;
        if (i == -1) {
            uf5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            uf5Var.P2.b.join_muted = false;
            uf5Var.x1();
            return;
        }
        if (i == 2) {
            uf5Var.P2.b.join_muted = true;
            uf5Var.x1();
            return;
        }
        if (i == 3) {
            uf5Var.V0(false);
            return;
        }
        if (i == 12) {
            uf5Var.q1(true);
            return;
        }
        if (i == 13) {
            uf5Var.q1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uf5Var.getContext());
            boolean W = bf2.W(uf5Var.O2);
            de deVar = alertDialog$Builder.a;
            if (W) {
                deVar.S = hi6.M0(2131743036, null);
                deVar.U = hi6.M0(2131743037, null);
            } else {
                deVar.S = hi6.M0(2131742935, null);
                deVar.U = hi6.M0(2131742936, null);
            }
            deVar.J = cyb.Yg;
            alertDialog$Builder.j(hi6.M0(2131742937, null), new pe5(this));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            deVar.k(cyb.v0(null, cyb.dh, false));
            deVar.show();
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.eh, null);
            }
            deVar.p(cyb.v0(null, cyb.Qg, false));
            return;
        }
        if (i == 9) {
            uf5Var.Z2.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            ze2 ze2Var = uf5Var.P2;
            if (!ze2Var.w) {
                re5 re5Var = new re5(this, uf5Var.getContext(), uf5Var.O2, uf5Var.u4);
                if (uf5Var.d1()) {
                    re5Var.z0(2);
                    return;
                } else {
                    re5Var.show();
                    return;
                }
            }
            boolean z = ze2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(uf5Var.getContext());
            int i2 = cyb.Yg;
            de deVar2 = alertDialog$Builder2.a;
            deVar2.J = i2;
            deVar2.S = hi6.M0(2131742875, null);
            if (bf2.W(uf5Var.O2)) {
                deVar2.U = hi6.M0(2131743008, null);
            } else {
                deVar2.U = hi6.M0(2131742876, null);
            }
            alertDialog$Builder2.j(hi6.M0(2131744401, null), new c61(b3, this, z));
            alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
            deVar2.k(cyb.v0(null, cyb.dh, false));
            deVar2.show();
            deVar2.p(cyb.v0(null, cyb.Wg, false));
            return;
        }
        if (i == 7) {
            uf5Var.a2 = true;
            uf5Var.l3.setVisibility(0);
            uf5Var.m3.setVisibility(0);
            uf5Var.a3.setVisibility(8);
            uf5Var.o3.setVisibility(8);
            uf5Var.p3.setVisibility(8);
            uf5Var.n3.setVisibility(8);
            uf5Var.i3.setVisibility(8);
            uf5Var.b3.setVisibility(8);
            uf5Var.j3.setVisibility(8);
            uf5Var.k3.setVisibility(8);
            uf5Var.Z1.setVisibility(8);
            uf5Var.c3.setVisibility(8);
            uf5Var.d3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = uf5Var.X2;
            o8 o8Var = t7Var.d;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
            Point point = bm.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(ct8.f(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            t7Var.W(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            uf5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(uf5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(cyb.Q(uf5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(uf5Var.getContext());
            int i3 = cyb.Yg;
            de deVar3 = alertDialog$Builder3.a;
            deVar3.J = i3;
            if (bf2.W(uf5Var.O2)) {
                deVar3.S = hi6.M0(2131743007, null);
            } else {
                deVar3.S = hi6.M0(2131742874, null);
            }
            deVar3.y0 = false;
            alertDialog$Builder3.g(hi6.M0(2131752564, null), new ci4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(uf5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = cyb.Wg;
            ezb.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = uf5Var.O2;
            editTextBoldCursor.setHint(chat != null ? chat.title : "");
            ezb.D(editTextBoldCursor, cyb.Xg, null);
            ezb.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(bm.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, h3f.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new di4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new gi4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(uf5Var.P2.b.title)) {
                editTextBoldCursor.setText(uf5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(hi6.M0(2131745586, null), new ww2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            deVar3.k(cyb.v0(null, cyb.Og, false));
            deVar3.setOnShowListener(new qe5(this, deVar3, editTextBoldCursor, b2));
            deVar3.setOnDismissListener(new fi4(editTextBoldCursor, b));
            deVar3.show();
            deVar3.p(cyb.v0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            n26.z0(uf5Var.getContext(), -uf5Var.U0(), uf5Var.j1, null, 2, uf5Var.q2, new pe5(this));
            return;
        }
        if (i == 14) {
            lj7.e1().edit().putBoolean("asr_live_captions", !kf6.a()).apply();
            boolean a = kf6.a();
            uf5Var.f3.a(a, true);
            c8Var.setSubtext(hi6.M0(a ? 2131744870 : 2131744871, null));
            uf5Var.B1();
            return;
        }
        if (i == 11) {
            goa.E0 = !goa.E0;
            SharedPreferences.Editor edit = lj7.e1().edit();
            edit.putBoolean("noiseSupression", goa.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(goa.E0);
                return;
            }
            return;
        }
        if (i != 10 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        o40.t(null, 2131743053, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(hi6.M0(sharedInstance.isHeadsetPlugged() ? 2131743055 : 2131743054, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = hi6.M0(2131743057, null);
            }
            arrayList.add(str);
            arrayList2.add(Integer.valueOf(R.drawable.msg_voice_bluetooth));
            arrayList3.add(2);
        }
        int size = arrayList.size();
        CharSequence[] charSequenceArr = new CharSequence[size];
        int[] iArr = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            charSequenceArr[i5] = (CharSequence) arrayList.get(i5);
            iArr[i5] = ((Integer) arrayList2.get(i5)).intValue();
        }
        vy0 vy0Var = new vy0(1, (yxb) null, (Context) this.a, false);
        vy0Var.G();
        vy0Var.O = hi6.M0(2131742797, null);
        vy0Var.P = true;
        ii iiVar = new ii((Object) this, arrayList3, b4);
        vy0Var.L = charSequenceArr;
        vy0Var.M = iArr;
        vy0Var.K = iiVar;
        int i6 = cyb.Tg;
        vy0Var.o0(cyb.v0(null, i6, false));
        vy0Var.H(cyb.v0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        vy0Var.show();
        int v02 = cyb.v0(null, cyb.Wg, false);
        ny0 ny0Var = vy0Var.k0;
        if (ny0Var != null) {
            ny0Var.setTextColor(v02);
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList4 = vy0Var.v0;
            if (i8 >= arrayList4.size()) {
                return;
            }
            py0 py0Var = (py0) arrayList4.get(i8);
            if (i8 == i7) {
                v0 = cyb.v0(null, cyb.Yg, false);
                py0Var.f = true;
            } else {
                v0 = cyb.v0(null, cyb.Wg, false);
            }
            py0Var.setTextColor(v0);
            py0Var.setIconColor(v0);
            int i9 = cyb.Qg;
            wv9 c0 = cyb.c0(hp2.o(cyb.v0(null, i9, false), 12), 2, -1);
            azb g = ezb.g(i9, 12);
            py0Var.setBackground(c0);
            ezb.j(py0Var, c0, null, g, null);
            i8++;
        }
    }
}
