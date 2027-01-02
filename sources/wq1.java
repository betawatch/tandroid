// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wq1 extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ fq7 c;

    public /* synthetic */ wq1(fq7 fq7Var, Object obj, byte b) {
        this.a = b;
        this.c = fq7Var;
        this.b = obj;
    }

    private final void c(int i) {
        VoIPService sharedInstance;
        int v0;
        vb5 vb5Var = (vb5) this.c;
        c8 c8Var = vb5Var.h3;
        if (i == -1) {
            vb5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            vb5Var.S2.b.join_muted = false;
            vb5Var.y1();
            return;
        }
        if (i == 2) {
            vb5Var.S2.b.join_muted = true;
            vb5Var.y1();
            return;
        }
        if (i == 3) {
            vb5Var.W0(false);
            return;
        }
        if (i == 12) {
            vb5Var.r1(true);
            return;
        }
        if (i == 13) {
            vb5Var.r1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vb5Var.getContext());
            boolean W = lc2.W(vb5Var.R2);
            bf bfVar = alertDialog$Builder.a;
            if (W) {
                bfVar.V = md6.M0(2131742828, null);
                bfVar.X = md6.M0(2131742829, null);
            } else {
                bfVar.V = md6.M0(2131742727, null);
                bfVar.X = md6.M0(2131742728, null);
            }
            bfVar.M = eve.Yg;
            alertDialog$Builder.j(md6.M0(2131742729, null), new wa5(this));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            bfVar.k(eve.v0(null, eve.dh, false));
            bfVar.show();
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                fwe.X(textView, eve.eh, null);
            }
            bfVar.p(eve.v0(null, eve.Qg, false));
            return;
        }
        if (i == 9) {
            vb5Var.c3.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            jc2 jc2Var = vb5Var.S2;
            if (!jc2Var.w) {
                ya5 ya5Var = new ya5(this, vb5Var.getContext(), vb5Var.R2, vb5Var.x4);
                if (vb5Var.e1()) {
                    ya5Var.z0(2);
                    return;
                } else {
                    ya5Var.show();
                    return;
                }
            }
            boolean z = jc2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vb5Var.getContext());
            int i2 = eve.Yg;
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.M = i2;
            bfVar2.V = md6.M0(2131742667, null);
            if (lc2.W(vb5Var.R2)) {
                bfVar2.X = md6.M0(2131742800, null);
            } else {
                bfVar2.X = md6.M0(2131742668, null);
            }
            alertDialog$Builder2.j(md6.M0(2131744224, null), new s51(this, z, b3));
            alertDialog$Builder2.g(md6.M0(2131752532, null), null);
            bfVar2.k(eve.v0(null, eve.dh, false));
            bfVar2.show();
            bfVar2.p(eve.v0(null, eve.Wg, false));
            return;
        }
        if (i == 7) {
            vb5Var.d2 = true;
            vb5Var.o3.setVisibility(0);
            vb5Var.p3.setVisibility(0);
            vb5Var.d3.setVisibility(8);
            vb5Var.r3.setVisibility(8);
            vb5Var.s3.setVisibility(8);
            vb5Var.q3.setVisibility(8);
            vb5Var.l3.setVisibility(8);
            vb5Var.e3.setVisibility(8);
            vb5Var.m3.setVisibility(8);
            vb5Var.n3.setVisibility(8);
            vb5Var.c2.setVisibility(8);
            vb5Var.f3.setVisibility(8);
            vb5Var.g3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = vb5Var.a3;
            o8 o8Var = t7Var.d;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
            Point point = pm.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(qm8.g(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            t7Var.X(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            vb5Var.p2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(vb5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(eve.R(vb5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(vb5Var.getContext());
            int i3 = eve.Yg;
            bf bfVar3 = alertDialog$Builder3.a;
            bfVar3.M = i3;
            if (lc2.W(vb5Var.R2)) {
                bfVar3.V = md6.M0(2131742799, null);
            } else {
                bfVar3.V = md6.M0(2131742666, null);
            }
            bfVar3.B0 = false;
            alertDialog$Builder3.g(md6.M0(2131752532, null), new af4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(vb5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = eve.Wg;
            fwe.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            jlb jlbVar = vb5Var.R2;
            editTextBoldCursor.setHint(jlbVar != null ? jlbVar.title : "");
            fwe.D(editTextBoldCursor, eve.Xg, null);
            fwe.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(pm.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, f2i.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new bf4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new ef4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(vb5Var.S2.b.title)) {
                editTextBoldCursor.setText(vb5Var.S2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(md6.M0(2131745475, null), new st2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            bfVar3.k(eve.v0(null, eve.Og, false));
            bfVar3.setOnShowListener(new xa5(this, bfVar3, editTextBoldCursor, b2));
            bfVar3.setOnDismissListener(new df4(editTextBoldCursor, b));
            bfVar3.show();
            bfVar3.p(eve.v0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            mx5.A0(vb5Var.getContext(), -vb5Var.V0(), vb5Var.m1, null, 2, vb5Var.t2, new wa5(this));
            return;
        }
        if (i == 14) {
            rd7.g1().edit().putBoolean("asr_live_captions", !ca6.a()).apply();
            boolean a = ca6.a();
            vb5Var.i3.a(a, true);
            c8Var.setSubtext(md6.M0(a ? 2131744727 : 2131744728, null));
            vb5Var.C1();
            return;
        }
        if (i == 11) {
            yda.E0 = !yda.E0;
            SharedPreferences.Editor edit = rd7.g1().edit();
            edit.putBoolean("noiseSupression", yda.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(yda.E0);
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
        b50.t(null, 2131742845, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(md6.M0(sharedInstance.isHeadsetPlugged() ? 2131742847 : 2131742846, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = md6.M0(2131742849, null);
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
        ny0 ny0Var = new ny0(1, (ave) null, (Context) this.b, false);
        ny0Var.D();
        ny0Var.R = md6.M0(2131742589, null);
        ny0Var.S = true;
        bj bjVar = new bj((Object) this, arrayList3, b4);
        ny0Var.O = charSequenceArr;
        ny0Var.P = iArr;
        ny0Var.N = bjVar;
        int i6 = eve.Tg;
        ny0Var.p0(eve.v0(null, i6, false));
        ny0Var.E(eve.v0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        ny0Var.show();
        int v02 = eve.v0(null, eve.Wg, false);
        fy0 fy0Var = ny0Var.n0;
        if (fy0Var != null) {
            fy0Var.setTextColor(v02);
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList4 = ny0Var.y0;
            if (i8 >= arrayList4.size()) {
                return;
            }
            hy0 hy0Var = (hy0) arrayList4.get(i8);
            if (i8 == i7) {
                v0 = eve.v0(null, eve.Yg, false);
                hy0Var.f = true;
            } else {
                v0 = eve.v0(null, eve.Wg, false);
            }
            hy0Var.setTextColor(v0);
            hy0Var.setIconColor(v0);
            int i9 = eve.Qg;
            km9 d0 = eve.d0(im2.p(eve.v0(null, i9, false), 12), 2, -1);
            bwe g = fwe.g(i9, 12);
            hy0Var.setBackground(d0);
            fwe.j(hy0Var, d0, null, g, null);
            i8++;
        }
    }

    private final void d(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.c;
        ArrayList arrayList = proxyListActivity.I;
        if (i == -1) {
            if (arrayList.isEmpty()) {
                proxyListActivity.finishFragment();
                return;
            } else {
                proxyListActivity.a.F();
                return;
            }
        }
        if (i == 0) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(proxyListActivity.getParentActivity());
            String M0 = md6.M0(arrayList.size() > 1 ? 2131751433 : 2131751434, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.X = M0;
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            bfVar.V = md6.M0(2131751432, null);
            alertDialog$Builder.j(md6.M0(2131751521, null), new jx8((Object) this, (byte) 2));
            proxyListActivity.showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                fwe.X(textView, eve.k7, null);
                return;
            }
            return;
        }
        if (i == 1) {
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                xda xdaVar = (xda) obj;
                if (sb.length() > 0) {
                    sb.append("\n\n");
                }
                sb.append(xdaVar.a.e());
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", sb.toString());
            Intent createChooser = Intent.createChooser(intent, md6.M0(arrayList.size() > 1 ? 2131744980 : 2131744981, null));
            createChooser.setFlags(TLObject.FLAG_28);
            ((Context) this.b).startActivity(createChooser);
            st stVar = proxyListActivity.a;
            if (stVar != null) {
                stVar.F();
            }
        }
    }

    @Override // e6
    public final void b(int i) {
        int i2;
        w8d w8dVar;
        nlb nlbVar;
        w8d b2;
        int i3;
        ave aveVar;
        int i4;
        int i5;
        long j;
        int i6;
        int i7;
        long j2;
        int i8;
        int i9;
        w8d w8dVar2;
        a aVar;
        d7f d7fVar;
        int i10;
        int i11;
        sja sjaVar;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        xnb xnbVar;
        l6f l6fVar;
        xvb xvbVar;
        xvb xvbVar2;
        byte b = this.a;
        byte b3 = 27;
        byte b4 = 2;
        Object obj = this.b;
        fq7 fq7Var = this.c;
        final byte b5 = 1;
        int i20 = 0;
        switch (b) {
            case 0:
                ku1 ku1Var = (ku1) fq7Var;
                SparseArray[] sparseArrayArr = ku1Var.v6;
                SparseArray[] sparseArrayArr2 = ku1Var.u6;
                SparseArray[] sparseArrayArr3 = ku1Var.t6;
                if (i != -2 && i != 75 && i != -1 && (d7fVar = ku1Var.r0) != null && d7fVar.y > 0.0f) {
                    d7fVar.d();
                }
                if (i == -1) {
                    if (ku1Var.Nd.f) {
                        ku1Var.Ua();
                        break;
                    } else {
                        aVar = ((e) ku1Var).actionBar;
                        if (aVar.D()) {
                            ku1Var.S5(false);
                            break;
                        } else if (ku1Var.k4 != 5 || (!ku1Var.R6.isEmpty() && ku1Var.w4 != 0)) {
                            if (ku1Var.k4 != 6 || !ku1Var.e0.C()) {
                                if (!ku1Var.q5(true, true)) {
                                    ku1Var.finishFragment();
                                    break;
                                }
                            } else {
                                final byte b6 = r10 ? (byte) 1 : (byte) 0;
                                ku1Var.oc(new Runnable(this) { // from class: uq1
                                    public final /* synthetic */ wq1 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b6;
                                        wq1 wq1Var = this.b;
                                        switch (b7) {
                                            case 0:
                                                ((ku1) wq1Var.c).finishFragment();
                                                break;
                                            default:
                                                ku1 ku1Var2 = (ku1) wq1Var.c;
                                                Intent intent = new Intent(ku1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                                intent.setAction("android.intent.action.SEND");
                                                intent.setType("text/plain");
                                                intent.putExtra("android.intent.extra.TEXT", ku1Var2.i4.link);
                                                ku1Var2.startActivityForResult(intent, 500);
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        } else {
                            ku1Var.Kc();
                            break;
                        }
                    }
                } else if (i == 59) {
                    if (ku1Var.getUserConfig().e() == ku1Var.q6) {
                        ku1Var.getMessagesController().g5(true);
                        ku1Var.t1.e(false, true);
                        break;
                    } else {
                        t5f t5fVar = ku1Var.getMessagesController().m4;
                        long j3 = -ku1Var.q6;
                        t5fVar.getClass();
                        c4e c4eVar = new c4e();
                        c4eVar.channel = t5fVar.getMessagesController().j1(j3);
                        c4eVar.enabled = false;
                        t5fVar.getConnectionsManager().sendRequest(c4eVar, new xfa(t5fVar, (byte) 13));
                        n6f.U0(ku1Var);
                        break;
                    }
                } else {
                    byte b7 = 10;
                    if (i == 10) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        long j4 = 0;
                        for (int i21 = 1; i21 >= 0; i21--) {
                            ArrayList arrayList = new ArrayList();
                            for (int i22 = 0; i22 < sparseArrayArr2[i21].size(); i22++) {
                                arrayList.add(Integer.valueOf(sparseArrayArr2[i21].keyAt(i22)));
                            }
                            if (ku1Var.h == null) {
                                Collections.sort(arrayList);
                            } else {
                                Collections.sort(arrayList, Collections.reverseOrder());
                            }
                            for (int i23 = 0; i23 < arrayList.size(); i23++) {
                                n57 n57Var = (n57) sparseArrayArr2[i21].get(((Integer) arrayList.get(i23)).intValue());
                                if (spannableStringBuilder.length() != 0) {
                                    spannableStringBuilder.append((CharSequence) "\n\n");
                                }
                                spannableStringBuilder.append((CharSequence) ku1.i7(j4, n57Var, arrayList.size() != 1 && ((w8dVar2 = ku1Var.f) == null || !w8dVar2.self)));
                                j4 = n57Var.d1();
                            }
                        }
                        if (spannableStringBuilder.length() != 0) {
                            pm.g(spannableStringBuilder);
                            ku1Var.o6();
                            ku1Var.R3.j(58, 0L, null);
                        }
                        ku1Var.S5(false);
                        break;
                    } else if (i == 12) {
                        if (ku1Var.getParentActivity() != null) {
                            ku1Var.a6(null, null, false);
                            break;
                        }
                    } else if (i == 11) {
                        ku1Var.Ba(true);
                        break;
                    } else if (i == 69) {
                        ku1Var.hc();
                        break;
                    } else if (i == 70) {
                        jlb jlbVar = ku1Var.e;
                        if (jlbVar != null) {
                            ku1Var.presentFragment(ku1.ra(-jlbVar.linked_monoforum_id));
                            break;
                        }
                    } else if (i == 72) {
                        long j5 = ku1Var.q6;
                        if (lc2.p0(ku1Var.e)) {
                            i9 = ((e) ku1Var).currentAccount;
                            if (lc2.A(i9, ku1Var.e, 24)) {
                                j5 = ku1Var.w4;
                                j2 = ku1Var.q6;
                                long j6 = j5;
                                i8 = ((e) ku1Var).currentAccount;
                                nva.v(i8, false).h0(j6, j2, false, false);
                                break;
                            }
                        }
                        j2 = 0;
                        long j62 = j5;
                        i8 = ((e) ku1Var).currentAccount;
                        nva.v(i8, false).h0(j62, j2, false, false);
                    } else if (i == 71) {
                        long j7 = ku1Var.q6;
                        if (lc2.p0(ku1Var.e)) {
                            i7 = ((e) ku1Var).currentAccount;
                            if (lc2.A(i7, ku1Var.e, 24)) {
                                j7 = ku1Var.w4;
                                j = ku1Var.q6;
                                long j8 = j7;
                                i6 = ((e) ku1Var).currentAccount;
                                nva.v(i6, false).z(j8, j, new rn1(this, j8, j, (byte) 1));
                                break;
                            }
                        }
                        j = 0;
                        long j82 = j7;
                        i6 = ((e) ku1Var).currentAccount;
                        nva.v(i6, false).z(j82, j, new rn1(this, j82, j, (byte) 1));
                    } else if (i == 28) {
                        if (ku1Var.fc == null) {
                            ku1Var.Oc();
                            break;
                        } else {
                            ku1Var.S7();
                            break;
                        }
                    } else if (i == 25) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i24 = 1; i24 >= 0; i24--) {
                            for (int i25 = 0; i25 < sparseArrayArr3[i24].size(); i25++) {
                                arrayList2.add((n57) sparseArrayArr3[i24].valueAt(i25));
                            }
                            sparseArrayArr3[i24].clear();
                            sparseArrayArr2[i24].clear();
                            sparseArrayArr[i24].clear();
                        }
                        boolean z = ku1Var.C6 > 0;
                        ku1Var.K7();
                        ku1Var.Bd(0, true);
                        ku1Var.be(false);
                        MediaController.d0(ku1Var.getParentActivity(), ku1Var.getAccountInstance(), arrayList2, new vq1(this, z, r10 ? (byte) 1 : (byte) 0));
                        break;
                    } else if (i == 13) {
                        if (ku1Var.getParentActivity() != null) {
                            ku1Var.showDialog(sk.S(ku1Var.getParentActivity(), ku1Var.h, ku1Var.Na).a);
                            break;
                        }
                    } else if (i == 15 || i == 16 || i == 26) {
                        if (ku1Var.getParentActivity() != null) {
                            if (i != 15 || !lc2.p0(ku1Var.e)) {
                                nlb nlbVar2 = ku1Var.y8;
                                boolean z2 = nlbVar2 != null && nlbVar2.can_delete_channel;
                                if (i != 26) {
                                    if (i == 15) {
                                        i2 = (ku1Var.h != null || (((w8dVar = ku1Var.f) == null || hif.D(w8dVar) || hif.z(ku1Var.f)) && ((nlbVar = ku1Var.y8) == null || !nlbVar.can_delete_channel))) ? 15 : 15;
                                    }
                                    sk.r(ku1Var, i == i2, ku1Var.e, ku1Var.f, ku1Var.h != null, true, false, z2, new ri(this, i, z2));
                                    break;
                                }
                                boolean z3 = z2;
                                sk.q(ku1Var, -1, ku1Var.f, ku1Var.e, z3, new n41(this, z3, b4), ku1Var.getResourceProvider());
                                break;
                            } else if (ku1Var.w4 != 0 && (b2 = ku1Var.getMessagesController().b2(Long.valueOf(ku1Var.w4))) != null) {
                                sk.q(ku1Var, -1, b2, ku1Var.e, true, new j11((Object) this, (Object) b2, (byte) 17), ku1Var.getResourceProvider());
                                break;
                            }
                        }
                    } else if (i != 17) {
                        if (i == 18) {
                            ku1Var.Zc(false);
                            break;
                        } else if (i == 24) {
                            try {
                                ut6 mediaDataController = ku1Var.getMediaDataController();
                                long j9 = ku1Var.f.id;
                                Pattern pattern = ut6.X1;
                                mediaDataController.A0(j9, 0, null);
                                break;
                            } catch (Exception e) {
                                xc4.g(e, true);
                                return;
                            }
                        } else if (i == 29) {
                            if (lc2.N(ku1Var.e)) {
                                wp0 wp0Var = new wp0(ku1Var.q6);
                                usd usdVar = ku1Var.W1;
                                wp0Var.X = usdVar;
                                if (usdVar != null) {
                                    wp0Var.getMessagesController().I0().W(wp0Var.V, wp0Var.X, new qp0(wp0Var, r10 ? (byte) 1 : (byte) 0));
                                }
                                ku1Var.presentFragment(wp0Var);
                                break;
                            } else {
                                ku1Var.getNotificationCenter().k(jq7.t3, Long.valueOf(ku1Var.q6));
                                break;
                            }
                        } else if (i == 21) {
                            int i26 = ic9.u1;
                            int currentAccount = ku1Var.getCurrentAccount();
                            Activity parentActivity = ku1Var.getParentActivity();
                            long a = ku1Var.a();
                            if (parentActivity != null) {
                                ic9.z0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                                break;
                            }
                        } else if (i == 22) {
                            for (int i27 = 0; i27 < 2; i27++) {
                                for (int i28 = 0; i28 < sparseArrayArr[i27].size(); i28++) {
                                    n57 n57Var2 = (n57) sparseArrayArr[i27].valueAt(i28);
                                    ku1Var.getMediaDataController().d(2, n57Var2, n57Var2.I0(), (int) (System.currentTimeMillis() / 1000), !ku1Var.w6);
                                }
                            }
                            ku1Var.S5(false);
                            break;
                        } else if (i == 23) {
                            n57 n57Var3 = null;
                            for (int i29 = 1; i29 >= 0; i29--) {
                                if (n57Var3 == null && sparseArrayArr3[i29].size() == 1) {
                                    ArrayList arrayList3 = new ArrayList();
                                    for (int i30 = 0; i30 < sparseArrayArr3[i29].size(); i30++) {
                                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i29].keyAt(i30)));
                                    }
                                    n57Var3 = (n57) ku1Var.L6[i29].get(((Integer) arrayList3.get(0)).intValue());
                                }
                                sparseArrayArr3[i29].clear();
                                sparseArrayArr2[i29].clear();
                                sparseArrayArr[i29].clear();
                            }
                            if (n57Var3 == null || !n57Var3.Q4()) {
                                ku1Var.Uc(n57Var3, false);
                            } else {
                                ku1Var.A5 = n57Var3;
                                ku1Var.eb(jq7.t1);
                            }
                            ku1Var.K7();
                            ku1Var.Bd(0, true);
                            ku1Var.be(false);
                            break;
                        } else if (i == 64) {
                            i4 = ((e) ku1Var).currentAccount;
                            o29 c = p29.f(i4).c(ku1Var.n7());
                            Activity parentActivity2 = ku1Var.getParentActivity();
                            i5 = ((e) ku1Var).currentAccount;
                            l29.n0(parentActivity2, i5, ku1Var.j4, c, ku1Var.getResourceProvider(), new x0(this, c, (byte) 25));
                            break;
                        } else if (i == 14) {
                            c8 c8Var = new c8(0, ku1Var.getResourceProvider(), (Context) obj, true, true);
                            c8Var.k(md6.M0(2131753906, null), R.drawable.input_attach, null);
                            c8Var.setOnClickListener(new x71(this, b7));
                            t7 t7Var = ku1Var.n0;
                            s6 s6Var = ku1Var.k0;
                            s6Var.a();
                            t7Var.V(c8Var, s6Var.m);
                            break;
                        } else if (i == 30) {
                            ku1Var.getSendMessagesHelper().q0(s6a.f("/help", ku1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                            break;
                        } else if (i == 31) {
                            ku1Var.getSendMessagesHelper().q0(s6a.f("/settings", ku1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                            break;
                        } else if (i == 40) {
                            ku1Var.Ma(ku1Var.t8() ? "" : null);
                            break;
                        } else if (i == 62) {
                            ku1Var.getMessagesController().o4.T(ku1Var.a(), false, true);
                            if (!ku1Var.getMessagesController().o4.U(ku1Var.a(), true)) {
                                ku1Var.Ud(true);
                                break;
                            }
                        } else if (i != 32 && i != 33) {
                            if (i == 27) {
                                ku1Var.qc();
                                break;
                            } else if (i == 60) {
                                if (ku1Var.v4 != null) {
                                    t5f t5fVar2 = ku1Var.getMessagesController().m4;
                                    long j10 = ku1Var.e.id;
                                    xvb xvbVar3 = ku1Var.v4;
                                    int i31 = xvbVar3.id;
                                    xvbVar3.closed = true;
                                    t5fVar2.A(i31, j10, true);
                                    ku1Var.Vd();
                                    ku1Var.hd(false);
                                    ku1Var.Ud(true);
                                    break;
                                }
                            } else if (i == 61) {
                                n6f.U0(ku1Var);
                                break;
                            } else if (i == 65) {
                                pm.g(ku1Var.i4.link);
                                d41.b0(LaunchActivity.R()).k(false).j();
                                break;
                            } else if (i == 66) {
                                Runnable runnable = new Runnable(this) { // from class: uq1
                                    public final /* synthetic */ wq1 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b72 = b5;
                                        wq1 wq1Var = this.b;
                                        switch (b72) {
                                            case 0:
                                                ((ku1) wq1Var.c).finishFragment();
                                                break;
                                            default:
                                                ku1 ku1Var2 = (ku1) wq1Var.c;
                                                Intent intent = new Intent(ku1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                                intent.setAction("android.intent.action.SEND");
                                                intent.setType("text/plain");
                                                intent.putExtra("android.intent.extra.TEXT", ku1Var2.i4.link);
                                                ku1Var2.startActivityForResult(intent, 500);
                                                break;
                                        }
                                    }
                                };
                                if (ku1Var.e0.C()) {
                                    ku1Var.oc(runnable);
                                    break;
                                } else {
                                    runnable.run();
                                    break;
                                }
                            } else if (i == 67) {
                                Activity parentActivity3 = ku1Var.getParentActivity();
                                i3 = ((e) ku1Var).currentAccount;
                                cib cibVar = ku1Var.i4;
                                aveVar = ((e) ku1Var).resourceProvider;
                                n51.n0(parentActivity3, i3, cibVar, aveVar);
                                break;
                            } else if (i == 68) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ku1Var.getResourceProvider(), ku1Var.getParentActivity());
                                String M0 = md6.M0(2131752650, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = md6.M0(2131752651, null);
                                alertDialog$Builder.j(md6.M0(2131745852, null), new rc1((Object) this, (byte) 9));
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                ku1Var.showDialog(bfVar);
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    fwe.X(textView, eve.k7, ku1Var.getResourceProvider());
                                    break;
                                }
                            } else if (i != 75) {
                                if (i == 73) {
                                    a5f l0 = a5f.l0(-ku1Var.q6, 0L);
                                    l0.H = ku1Var;
                                    ku1Var.presentFragment(l0);
                                    break;
                                } else if (i == 888) {
                                    ku1Var.dumpCanvas();
                                    break;
                                } else if (i == 889) {
                                    HashSet hashSet = l.g1;
                                    d41.b0(ku1Var).t("No rich message copied", null).j();
                                    break;
                                }
                            } else if (ku1Var.v8() && ku1Var.K6() != null) {
                                pm.x1(ku1Var.q1);
                                ku1Var.r0.requestLayout();
                                d7f d7fVar2 = ku1Var.r0;
                                d7fVar2.n();
                                d7fVar2.a(1.0f, 0.0f);
                                break;
                            }
                        } else if (ku1Var.f != null && ku1Var.getParentActivity() != null) {
                            w8d w8dVar3 = ku1Var.f;
                            boolean z4 = i == 33;
                            x8d x8dVar = ku1Var.z8;
                            efi.m(w8dVar3, z4, x8dVar != null && x8dVar.video_calls_available, ku1Var.getParentActivity(), ku1Var.getMessagesController().c2(ku1Var.f.id), ku1Var.getAccountInstance());
                            break;
                        }
                    } else if (ku1Var.f != null && ku1Var.getParentActivity() != null) {
                        TextView textView2 = ku1Var.e2;
                        if (textView2 != null && textView2.getTag() != null) {
                            ku1Var.ic(((Integer) ku1Var.e2.getTag()).intValue(), null);
                            break;
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", ku1Var.f.id);
                            bundle.putBoolean("addContact", true);
                            ku1Var.presentFragment(new pt2(bundle));
                            break;
                        }
                    }
                }
                break;
            case 1:
                m92 m92Var = (m92) fq7Var;
                if (i == -1) {
                    m92Var.finishFragment();
                    break;
                } else if (i == 1) {
                    vja vjaVar = m92Var.r;
                    if (vjaVar == null || !vjaVar.y.f) {
                        String K = lc2.K(false, m92Var.b0);
                        if (!m92Var.Z || TextUtils.isEmpty(K)) {
                            m92Var.l0();
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, m92Var.getResourceProvider(), (Context) obj);
                            String M02 = md6.M0(m92Var.e0 ? 2131748308 : 2131748306, null);
                            bf bfVar2 = alertDialog$Builder2.a;
                            bfVar2.V = M02;
                            bfVar2.X = pm.X2(md6.a0(null, null, m92Var.e0 ? 2131748309 : 2131748307, tm6.r(m92Var.getMessagesController().S2, "/", K, new StringBuilder())));
                            alertDialog$Builder2.j(md6.M0(2131751694, null), new rc1((Object) this, (byte) 24));
                            alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                            m92Var.showDialog(bfVar2);
                            break;
                        }
                    }
                }
                break;
            case 2:
                c(i);
                break;
            case 3:
                Context context = (Context) obj;
                zs7 zs7Var = (zs7) fq7Var;
                ave aveVar2 = zs7Var.f;
                SparseArray sparseArray = zs7Var.M;
                if (i == -1) {
                    sjaVar = ((e) zs7Var).simpleActionBar;
                    if (sjaVar.N()) {
                        zs7Var.j0();
                        break;
                    } else {
                        zs7Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, aveVar2, zs7Var.getParentActivity());
                    String G = md6.G(sparseArray.size(), "DeleteTones", new Object[0]);
                    bf bfVar3 = alertDialog$Builder3.a;
                    bfVar3.V = G;
                    bfVar3.X = pm.X2(md6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
                    alertDialog$Builder3.g(md6.M0(2131752532, null), new ig7((byte) 11));
                    alertDialog$Builder3.j(md6.M0(2131751521, null), new ws7(this, b5));
                    TextView textView3 = (TextView) alertDialog$Builder3.o().d(-1);
                    if (textView3 != null) {
                        fwe.X(textView3, eve.k7, aveVar2);
                        break;
                    }
                } else if (i == 2) {
                    if (sparseArray.size() == 1) {
                        Intent intent = new Intent(context, (Class<?>) LaunchActivity.class);
                        intent.setAction("android.intent.action.SEND");
                        xs7 xs7Var = (xs7) sparseArray.valueAt(0);
                        i11 = ((e) zs7Var).currentAccount;
                        Uri a2 = xs7Var.a(i11);
                        if (a2 != null) {
                            intent.putExtra("android.intent.extra.STREAM", a2);
                            context.startActivity(intent);
                        }
                    } else {
                        Intent intent2 = new Intent(context, (Class<?>) LaunchActivity.class);
                        intent2.setAction("android.intent.action.SEND_MULTIPLE");
                        ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                        for (int i32 = 0; i32 < sparseArray.size(); i32++) {
                            xs7 xs7Var2 = (xs7) sparseArray.valueAt(i32);
                            i10 = ((e) zs7Var).currentAccount;
                            Uri a3 = xs7Var2.a(i10);
                            if (a3 != null) {
                                arrayList4.add(a3);
                            }
                        }
                        if (!arrayList4.isEmpty()) {
                            intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList4);
                            context.startActivity(intent2);
                        }
                    }
                    zs7Var.j0();
                    zs7Var.p0();
                    zs7Var.e.f();
                    break;
                }
                break;
            case 4:
                PasscodeActivity passcodeActivity = (PasscodeActivity) fq7Var;
                if (i == -1) {
                    passcodeActivity.finishFragment();
                    break;
                } else if (i == 1) {
                    passcodeActivity.H = !passcodeActivity.H;
                    pm.i3(new qo7(this, (c8) obj, (byte) 22), 150L);
                    passcodeActivity.h.setText("");
                    for (zj2 zj2Var : passcodeActivity.n.f) {
                        zj2Var.setText("");
                    }
                    passcodeActivity.G0();
                    break;
                }
                break;
            case 5:
                String str = (String) obj;
                uw8 uw8Var = (uw8) fq7Var;
                long j11 = uw8Var.h;
                long j12 = uw8Var.f;
                if (i == -1) {
                    if (!uw8Var.n && uw8Var.r) {
                        i18 = ((e) uw8Var).currentAccount;
                        rd7.w1(i18).c4.edit().putInt("notify2_" + str, 0).apply();
                    }
                } else if (i == 1) {
                    i12 = ((e) uw8Var).currentAccount;
                    SharedPreferences sharedPreferences = rd7.w1(i12).c4;
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putBoolean("custom_" + str, true);
                    i13 = ((e) uw8Var).currentAccount;
                    krb krbVar = (krb) rd7.w1(i13).W.f(j12);
                    if (uw8Var.r) {
                        edit.putInt("notify2_" + str, 0);
                        if (j11 == 0) {
                            i17 = ((e) uw8Var).currentAccount;
                            hg7.c0(i17).L1(j12, 0L);
                            if (krbVar != null) {
                                krbVar.notify_settings = new imc();
                            }
                        }
                    } else {
                        edit.putInt("notify2_" + str, 2);
                        if (j11 == 0) {
                            i14 = ((e) uw8Var).currentAccount;
                            is7.o(i14).S(j12);
                            i15 = ((e) uw8Var).currentAccount;
                            hg7.c0(i15).L1(j12, 1L);
                            if (krbVar != null) {
                                imc imcVar = new imc();
                                krbVar.notify_settings = imcVar;
                                imcVar.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                        }
                    }
                    edit.apply();
                    i16 = ((e) uw8Var).currentAccount;
                    is7.o(i16).i0(uw8Var.f, uw8Var.h, true);
                    if (uw8Var.s != null) {
                        vs7 vs7Var = new vs7();
                        vs7Var.d = j12;
                        vs7Var.b = true;
                        int j13 = tm6.j("notify2_", str, sharedPreferences, 0);
                        vs7Var.c = j13;
                        if (j13 != 0) {
                            vs7Var.a = tm6.j("notifyuntil_", str, sharedPreferences, 0);
                        }
                        uw8Var.s.v(vs7Var);
                    }
                }
                uw8Var.finishFragment();
                break;
            case 6:
                d(i);
                break;
            default:
                n6f n6fVar = (n6f) fq7Var;
                t5f t5fVar3 = n6fVar.s;
                ArrayList arrayList5 = n6fVar.b;
                HashSet hashSet2 = n6fVar.e0;
                long j14 = n6fVar.a;
                if (i == -1) {
                    if (hashSet2.size() > 0) {
                        n6fVar.L0();
                        break;
                    } else {
                        n6fVar.finishFragment();
                        break;
                    }
                } else {
                    switch (i) {
                        case 1:
                            t5f t5fVar4 = n6fVar.getMessagesController().m4;
                            t5fVar4.getClass();
                            c4e c4eVar2 = new c4e();
                            c4eVar2.channel = t5fVar4.getMessagesController().j1(j14);
                            c4eVar2.enabled = true;
                            t5fVar4.getConnectionsManager().sendRequest(c4eVar2, new xfa(t5fVar4, (byte) 13));
                            n6fVar.M = true;
                            ku1 ku1Var2 = new ku1(s98.i(j14, "chat_id"));
                            ku1Var2.Sa = true;
                            n6fVar.presentFragment(ku1Var2);
                            break;
                        case 2:
                            nlb P0 = n6fVar.getMessagesController().P0(j14);
                            nlb nlbVar3 = n6fVar.N;
                            if (nlbVar3 != null && (xnbVar = nlbVar3.participants) != null) {
                                P0.participants = xnbVar;
                            }
                            if (P0 != null) {
                                xj6 xj6Var = new xj6();
                                if (P0.participants != null) {
                                    for (int i33 = 0; i33 < P0.participants.participants.size(); i33++) {
                                        xj6Var.k(P0.participants.participants.get(i33).user_id, null);
                                    }
                                }
                                long j15 = P0.id;
                                i19 = ((e) n6fVar).currentAccount;
                                c6f c6fVar = new c6f(this, (Context) obj, i19, xj6Var, P0.id, n6fVar, j15);
                                c6fVar.e2 = new tz1((Object) this, j15, (byte) 15);
                                c6fVar.show();
                                break;
                            }
                            break;
                        case 3:
                            a5f l02 = a5f.l0(j14, 0L);
                            n6fVar.presentFragment(l02);
                            pm.i3(new w4f(l02, b5), 200L);
                            break;
                        case 4:
                        case 5:
                            n6f n6fVar2 = n6fVar;
                            if (hashSet2.size() > 0) {
                                n6fVar.G0 = true;
                                n6fVar.R0 = true;
                                n6fVar.s.u(n6fVar.a, ((Integer) hashSet2.iterator().next()).intValue(), i == 4, n6fVar);
                                n6fVar2 = n6fVar;
                            }
                            n6fVar2.L0();
                            break;
                        case 6:
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                n6fVar.getNotificationsController().L(-j14, ((Integer) it.next()).intValue(), n6fVar.F0);
                            }
                            n6fVar.L0();
                            break;
                        case 7:
                            n6fVar.M0(hashSet2, new x7b(this, b3));
                            break;
                        case 8:
                            ArrayList arrayList6 = new ArrayList(hashSet2);
                            for (int i34 = 0; i34 < arrayList6.size(); i34++) {
                                xvb g = t5fVar3.g(j14, ((Integer) arrayList6.get(i34)).intValue());
                                if (g != null) {
                                    n6fVar.getMessagesController().z3(-j14, g.id);
                                    rd7 messagesController = n6fVar.getMessagesController();
                                    long j16 = -j14;
                                    int i35 = g.top_message;
                                    a9c a9cVar = g.topMessage;
                                    messagesController.u3(j16, i35, 0, a9cVar != null ? a9cVar.date : 0, false, g.id, 0, true, 0);
                                    n6fVar.getMessagesStorage().l2(g.top_message, 0, n6fVar.a, g.id);
                                }
                            }
                            n6fVar.L0();
                            break;
                        case 9:
                        case 10:
                            n6fVar.R0 = true;
                            ArrayList arrayList7 = new ArrayList(hashSet2);
                            for (int i36 = 0; i36 < arrayList7.size(); i36++) {
                                t5fVar3.A(((Integer) arrayList7.get(i36)).intValue(), j14, i == 9);
                            }
                            n6fVar.L0();
                            break;
                        case 11:
                            jlb O0 = n6fVar.getMessagesController().O0(Long.valueOf(j14));
                            sk.r(n6fVar, false, O0, null, false, true, false, false, new qo9((Object) this, (Object) O0, (byte) 19));
                            break;
                        case 12:
                        case 13:
                            int i37 = 0;
                            while (true) {
                                if (i37 < n6fVar.R.getChildCount()) {
                                    View childAt = n6fVar.R.getChildAt(i37);
                                    if ((childAt instanceof l6f) && (xvbVar2 = (l6fVar = (l6f) childAt).Q) != null && xvbVar2.id == 1) {
                                        xvbVar = xvbVar2;
                                    } else {
                                        i37++;
                                    }
                                } else {
                                    l6fVar = null;
                                    xvbVar = null;
                                }
                            }
                            if (xvbVar == null) {
                                while (true) {
                                    if (i20 < arrayList5.size()) {
                                        if (arrayList5.get(i20) == null || ((i6f) arrayList5.get(i20)).c == null || ((i6f) arrayList5.get(i20)).c.id != 1) {
                                            i20++;
                                        } else {
                                            xvbVar = ((i6f) arrayList5.get(i20)).c;
                                        }
                                    }
                                }
                            }
                            if (xvbVar != null) {
                                if (n6fVar.y <= 0) {
                                    n6fVar.I = true;
                                    n6fVar.H = (byte) 2;
                                }
                                n6fVar.getMessagesController().m4.B(1, j14, xvbVar.hidden);
                                if (l6fVar != null) {
                                    n6fVar.g1 = l6fVar;
                                }
                                e6f e6fVar = n6fVar.R;
                                boolean z5 = !xvbVar.hidden;
                                int i38 = e6f.s3;
                                e6fVar.K1(z5, l6fVar);
                                n6fVar.h1(true, true);
                                if (l6fVar != null) {
                                    l6fVar.setTopicIcon(l6fVar.g5);
                                }
                            }
                            n6fVar.L0();
                            break;
                        case 14:
                            if (lc2.N(n6fVar.getMessagesController().O0(Long.valueOf(j14)))) {
                                wp0 wp0Var2 = new wp0(-j14);
                                usd usdVar2 = n6fVar.b0;
                                wp0Var2.X = usdVar2;
                                if (usdVar2 != null) {
                                    wp0Var2.getMessagesController().I0().W(wp0Var2.V, wp0Var2.X, new qp0(wp0Var2, r10 ? (byte) 1 : (byte) 0));
                                }
                                n6fVar.presentFragment(wp0Var2);
                                break;
                            } else {
                                n6fVar.getNotificationCenter().k(jq7.t3, Long.valueOf(-j14));
                                break;
                            }
                        case 15:
                            ic9.B0(-j14, n6fVar);
                            break;
                    }
                }
        }
    }
}
