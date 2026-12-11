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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zd5 extends d6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ xe5 b;

    public zd5(xe5 xe5Var, LaunchActivity launchActivity) {
        this.b = xe5Var;
        this.a = launchActivity;
    }

    @Override // d6
    public final void b(int i) {
        VoIPService sharedInstance;
        int x0;
        xe5 xe5Var = this.b;
        c8 c8Var = xe5Var.e3;
        if (i == -1) {
            xe5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            xe5Var.P2.b.join_muted = false;
            xe5Var.x1();
            return;
        }
        if (i == 2) {
            xe5Var.P2.b.join_muted = true;
            xe5Var.x1();
            return;
        }
        if (i == 3) {
            xe5Var.V0(false);
            return;
        }
        if (i == 12) {
            xe5Var.q1(true);
            return;
        }
        if (i == 13) {
            xe5Var.q1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xe5Var.getContext());
            boolean W = ve2.W(xe5Var.O2);
            ce ceVar = alertDialog$Builder.a;
            if (W) {
                ceVar.S = jh6.M0(2131743053, null);
                ceVar.U = jh6.M0(2131743054, null);
            } else {
                ceVar.S = jh6.M0(2131742952, null);
                ceVar.U = jh6.M0(2131742953, null);
            }
            ceVar.J = jwb.eh;
            alertDialog$Builder.j(jh6.M0(2131742954, null), new sd5(this));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            ceVar.k(jwb.x0(null, jwb.jh, false));
            ceVar.show();
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.kh, null);
            }
            ceVar.p(jwb.x0(null, jwb.Wg, false));
            return;
        }
        if (i == 9) {
            xe5Var.Z2.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            te2 te2Var = xe5Var.P2;
            if (!te2Var.w) {
                ud5 ud5Var = new ud5(this, xe5Var.getContext(), xe5Var.O2, xe5Var.u4);
                if (xe5Var.d1()) {
                    ud5Var.z0(2);
                    return;
                } else {
                    ud5Var.show();
                    return;
                }
            }
            boolean z = te2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xe5Var.getContext());
            int i2 = jwb.eh;
            ce ceVar2 = alertDialog$Builder2.a;
            ceVar2.J = i2;
            ceVar2.S = jh6.M0(2131742892, null);
            if (ve2.W(xe5Var.O2)) {
                ceVar2.U = jh6.M0(2131743025, null);
            } else {
                ceVar2.U = jh6.M0(2131742893, null);
            }
            alertDialog$Builder2.j(jh6.M0(2131744417, null), new c61(b3, this, z));
            alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
            ceVar2.k(jwb.x0(null, jwb.jh, false));
            ceVar2.show();
            ceVar2.p(jwb.x0(null, jwb.ch, false));
            return;
        }
        if (i == 7) {
            xe5Var.a2 = true;
            xe5Var.l3.setVisibility(0);
            xe5Var.m3.setVisibility(0);
            xe5Var.a3.setVisibility(8);
            xe5Var.o3.setVisibility(8);
            xe5Var.p3.setVisibility(8);
            xe5Var.n3.setVisibility(8);
            xe5Var.i3.setVisibility(8);
            xe5Var.b3.setVisibility(8);
            xe5Var.j3.setVisibility(8);
            xe5Var.k3.setVisibility(8);
            xe5Var.Z1.setVisibility(8);
            xe5Var.c3.setVisibility(8);
            xe5Var.d3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = xe5Var.X2;
            o8 o8Var = t7Var.d;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
            Point point = am.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(zr8.f(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            t7Var.W(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            xe5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(xe5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(jwb.T(xe5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(xe5Var.getContext());
            int i3 = jwb.eh;
            ce ceVar3 = alertDialog$Builder3.a;
            ceVar3.J = i3;
            if (ve2.W(xe5Var.O2)) {
                ceVar3.S = jh6.M0(2131743024, null);
            } else {
                ceVar3.S = jh6.M0(2131742891, null);
            }
            ceVar3.y0 = false;
            alertDialog$Builder3.g(jh6.M0(2131752564, null), new nh4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(xe5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = jwb.ch;
            hxb.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = xe5Var.O2;
            editTextBoldCursor.setHint(chat != null ? chat.title : "");
            hxb.D(editTextBoldCursor, jwb.dh, null);
            hxb.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(am.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, am.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, b1f.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new oh4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new rh4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(xe5Var.P2.b.title)) {
                editTextBoldCursor.setText(xe5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(jh6.M0(2131745602, null), new jw2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            ceVar3.k(jwb.x0(null, jwb.Ug, false));
            ceVar3.setOnShowListener(new td5(this, ceVar3, editTextBoldCursor, b2));
            ceVar3.setOnDismissListener(new qh4(editTextBoldCursor, b));
            ceVar3.show();
            ceVar3.p(jwb.x0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            p16.z0(xe5Var.getContext(), -xe5Var.U0(), xe5Var.j1, null, 2, xe5Var.q2, new sd5(this));
            return;
        }
        if (i == 14) {
            li7.e1().edit().putBoolean("asr_live_captions", !me6.a()).apply();
            boolean a = me6.a();
            xe5Var.f3.a(a, true);
            c8Var.setSubtext(jh6.M0(a ? 2131744886 : 2131744887, null));
            xe5Var.B1();
            return;
        }
        if (i == 11) {
            uma.D0 = !uma.D0;
            SharedPreferences.Editor edit = li7.e1().edit();
            edit.putBoolean("noiseSupression", uma.D0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(uma.D0);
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
        j10.s(null, 2131743070, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(jh6.M0(sharedInstance.isHeadsetPlugged() ? 2131743072 : 2131743071, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = jh6.M0(2131743074, null);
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
        vy0 vy0Var = new vy0(1, (ewb) null, (Context) this.a, false);
        vy0Var.F();
        vy0Var.O = jh6.M0(2131742814, null);
        vy0Var.P = true;
        hi hiVar = new hi((Object) this, arrayList3, b4);
        vy0Var.L = charSequenceArr;
        vy0Var.M = iArr;
        vy0Var.K = hiVar;
        int i6 = jwb.Zg;
        vy0Var.o0(jwb.x0(null, i6, false));
        vy0Var.G(jwb.x0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        vy0Var.show();
        int x02 = jwb.x0(null, jwb.ch, false);
        ny0 ny0Var = vy0Var.k0;
        if (ny0Var != null) {
            ny0Var.setTextColor(x02);
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList4 = vy0Var.v0;
            if (i8 >= arrayList4.size()) {
                return;
            }
            py0 py0Var = (py0) arrayList4.get(i8);
            if (i8 == i7) {
                x0 = jwb.x0(null, jwb.eh, false);
                py0Var.f = true;
            } else {
                x0 = jwb.x0(null, jwb.ch, false);
            }
            py0Var.setTextColor(x0);
            py0Var.setIconColor(x0);
            int i9 = jwb.Wg;
            pg0 f0 = jwb.f0(vo2.o(jwb.x0(null, i9, false), 12), 2, -1);
            dxb g = hxb.g(i9, 12);
            py0Var.setBackground(f0);
            hxb.j(py0Var, f0, null, g, null);
            i8++;
        }
    }
}
