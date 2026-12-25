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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wk5 extends d6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ ul5 b;

    public wk5(ul5 ul5Var, LaunchActivity launchActivity) {
        this.b = ul5Var;
        this.a = launchActivity;
    }

    @Override // d6
    public final void b(int i) {
        VoIPService sharedInstance;
        int v0;
        ul5 ul5Var = this.b;
        c8 c8Var = ul5Var.h3;
        if (i == -1) {
            ul5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            ul5Var.S2.b.join_muted = false;
            ul5Var.y1();
            return;
        }
        if (i == 2) {
            ul5Var.S2.b.join_muted = true;
            ul5Var.y1();
            return;
        }
        if (i == 3) {
            ul5Var.W0(false);
            return;
        }
        if (i == 12) {
            ul5Var.r1(true);
            return;
        }
        if (i == 13) {
            ul5Var.r1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ul5Var.getContext());
            boolean W = fh2.W(ul5Var.R2);
            ef efVar = alertDialog$Builder.a;
            if (W) {
                efVar.V = uo6.M0(2131742927, null);
                efVar.X = uo6.M0(2131742928, null);
            } else {
                efVar.V = uo6.M0(2131742826, null);
                efVar.X = uo6.M0(2131742827, null);
            }
            efVar.M = d7c.Yg;
            alertDialog$Builder.j(uo6.M0(2131742828, null), new ok5(this));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            efVar.k(d7c.v0(null, d7c.dh, false));
            efVar.show();
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.eh, null);
            }
            efVar.p(d7c.v0(null, d7c.Qg, false));
            return;
        }
        if (i == 9) {
            ul5Var.c3.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            dh2 dh2Var = ul5Var.S2;
            if (!dh2Var.w) {
                rk5 rk5Var = new rk5(this, ul5Var.getContext(), ul5Var.R2, ul5Var.x4);
                if (ul5Var.e1()) {
                    rk5Var.A0(2);
                    return;
                } else {
                    rk5Var.show();
                    return;
                }
            }
            boolean z = dh2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ul5Var.getContext());
            int i2 = d7c.Yg;
            ef efVar2 = alertDialog$Builder2.a;
            efVar2.M = i2;
            efVar2.V = uo6.M0(2131742766, null);
            if (fh2.W(ul5Var.R2)) {
                efVar2.X = uo6.M0(2131742899, null);
            } else {
                efVar2.X = uo6.M0(2131742767, null);
            }
            alertDialog$Builder2.j(uo6.M0(2131744294, null), new r71(b3, this, z));
            alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
            efVar2.k(d7c.v0(null, d7c.dh, false));
            efVar2.show();
            efVar2.p(d7c.v0(null, d7c.Wg, false));
            return;
        }
        if (i == 7) {
            ul5Var.d2 = true;
            ul5Var.o3.setVisibility(0);
            ul5Var.p3.setVisibility(0);
            ul5Var.d3.setVisibility(8);
            ul5Var.r3.setVisibility(8);
            ul5Var.s3.setVisibility(8);
            ul5Var.q3.setVisibility(8);
            ul5Var.l3.setVisibility(8);
            ul5Var.e3.setVisibility(8);
            ul5Var.m3.setVisibility(8);
            ul5Var.n3.setVisibility(8);
            ul5Var.c2.setVisibility(8);
            ul5Var.f3.setVisibility(8);
            ul5Var.g3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = ul5Var.a3;
            o8 o8Var = t7Var.d;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
            Point point = cn.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(k09.g(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            t7Var.W(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            ul5Var.p2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(ul5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(d7c.R(ul5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ul5Var.getContext());
            int i3 = d7c.Yg;
            ef efVar3 = alertDialog$Builder3.a;
            efVar3.M = i3;
            if (fh2.W(ul5Var.R2)) {
                efVar3.V = uo6.M0(2131742898, null);
            } else {
                efVar3.V = uo6.M0(2131742765, null);
            }
            efVar3.B0 = false;
            alertDialog$Builder3.g(uo6.M0(2131752532, null), new um4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(ul5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = d7c.Wg;
            f8c.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = ul5Var.R2;
            editTextBoldCursor.setHint(chat != null ? chat.title : "");
            f8c.D(editTextBoldCursor, d7c.Xg, null);
            f8c.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(cn.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, eff.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new vm4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new ym4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(ul5Var.S2.b.title)) {
                editTextBoldCursor.setText(ul5Var.S2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(uo6.M0(2131745508, null), new cz2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            efVar3.k(d7c.v0(null, d7c.Og, false));
            efVar3.setOnShowListener(new pk5(this, efVar3, editTextBoldCursor, b2));
            efVar3.setOnDismissListener(new xm4(editTextBoldCursor, b));
            efVar3.show();
            efVar3.p(d7c.v0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            a96.A0(ul5Var.getContext(), -ul5Var.V0(), ul5Var.m1, null, 2, ul5Var.t2, new ok5(this));
            return;
        }
        if (i == 14) {
            cq7.g1().edit().putBoolean("asr_live_captions", !yl6.a()).apply();
            boolean a = yl6.a();
            ul5Var.i3.a(a, true);
            c8Var.setSubtext(uo6.M0(a ? 2131744763 : 2131744764, null));
            ul5Var.C1();
            return;
        }
        if (i == 11) {
            xwa.E0 = !xwa.E0;
            SharedPreferences.Editor edit = cq7.g1().edit();
            edit.putBoolean("noiseSupression", xwa.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(xwa.E0);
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
        y50.t(null, 2131742944, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(uo6.M0(sharedInstance.isHeadsetPlugged() ? 2131742946 : 2131742945, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = uo6.M0(2131742948, null);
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
        h01 h01Var = new h01(1, (z6c) null, (Context) this.a, false);
        h01Var.E();
        h01Var.R = uo6.M0(2131742688, null);
        h01Var.S = true;
        jj jjVar = new jj((Object) this, arrayList3, b4);
        h01Var.O = charSequenceArr;
        h01Var.P = iArr;
        h01Var.N = jjVar;
        int i6 = d7c.Tg;
        h01Var.o0(d7c.v0(null, i6, false));
        h01Var.F(d7c.v0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        h01Var.show();
        int v02 = d7c.v0(null, d7c.Wg, false);
        zz0 zz0Var = h01Var.n0;
        if (zz0Var != null) {
            zz0Var.setTextColor(v02);
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList4 = h01Var.y0;
            if (i8 >= arrayList4.size()) {
                return;
            }
            b01 b01Var = (b01) arrayList4.get(i8);
            if (i8 == i7) {
                v0 = d7c.v0(null, d7c.Yg, false);
                b01Var.f = true;
            } else {
                v0 = d7c.v0(null, d7c.Wg, false);
            }
            b01Var.setTextColor(v0);
            b01Var.setIconColor(v0);
            int i9 = d7c.Qg;
            k3a d0 = d7c.d0(mr2.p(d7c.v0(null, i9, false), 12), 2, -1);
            b8c g = f8c.g(i9, 12);
            b01Var.setBackground(d0);
            f8c.j(b01Var, d0, null, g, null);
            i8++;
        }
    }
}
