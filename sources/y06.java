// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.util.SparseArray;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y06(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04e9 A[Catch: all -> 0x0582, InterruptedException -> 0x05c4, TryCatch #3 {InterruptedException -> 0x05c4, all -> 0x0582, blocks: (B:66:0x03c9, B:68:0x03cd, B:70:0x03d7, B:71:0x03e1, B:73:0x03e9, B:75:0x03ff, B:77:0x0406, B:80:0x040c, B:83:0x0412, B:85:0x041a, B:87:0x0430, B:89:0x0434, B:90:0x0442, B:91:0x044b, B:98:0x0483, B:99:0x0485, B:105:0x0490, B:107:0x0494, B:109:0x049d, B:111:0x04a8, B:113:0x04b0, B:115:0x04cf, B:117:0x04de, B:118:0x04e5, B:120:0x04e9, B:124:0x04f1, B:126:0x04fc, B:127:0x0503, B:136:0x0456, B:138:0x046e, B:146:0x0509, B:148:0x0513, B:151:0x0518, B:153:0x051e, B:157:0x0532, B:162:0x0547, B:164:0x054b, B:166:0x0553, B:159:0x055a, B:173:0x055d), top: B:65:0x03c9 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        float sqrt;
        long j;
        String nativeSessionPush;
        int i5;
        String nativeSessionPush2;
        VoIPService sharedInstance;
        gb6 gb6Var;
        byte b = 2;
        String str = null;
        switch (this.a) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.b;
                String str2 = (String) this.c;
                byte b2 = 29;
                if (str2.trim().toLowerCase().length() == 0) {
                    pm.h3(new f65(languageSelectActivity, new ArrayList(), b2));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                int size = languageSelectActivity.h.size();
                for (int i6 = 0; i6 < size; i6++) {
                    jd6 jd6Var = (jd6) languageSelectActivity.h.get(i6);
                    if (jd6Var.a.toLowerCase().startsWith(str2) || jd6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(jd6Var);
                    }
                }
                int size2 = languageSelectActivity.f.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    jd6 jd6Var2 = (jd6) languageSelectActivity.f.get(i7);
                    if (jd6Var2.a.toLowerCase().startsWith(str2) || jd6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList.add(jd6Var2);
                    }
                }
                pm.h3(new f65(languageSelectActivity, arrayList, b2));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                yld yldVar = (yld) this.c;
                String str3 = LaunchActivity.I1;
                rd7.w1(launchActivity.S).o4(yldVar.users, false);
                mr0 b3 = mr0.b(launchActivity.S);
                long j2 = yldVar.bot_id;
                b3.c(j2, j2, yldVar.query_id, false);
                return;
            case 2:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str4 = LaunchActivity.I1;
                if (!(tLObject instanceof yed)) {
                    launchActivity2.G0(sk.K(launchActivity2, md6.M0(2131752659, null), md6.M0(2131752655, null)));
                    return;
                }
                yed yedVar = (yed) tLObject;
                rd7.w1(launchActivity2.S).o4(yedVar.users, false);
                rd7.w1(launchActivity2.S).h4(yedVar.chats, false);
                hg7.c0(launchActivity2.S).s1(yedVar.users, yedVar.chats, true, true);
                Bundle bundle = new Bundle();
                ylc ylcVar = yedVar.peer;
                if (ylcVar instanceof umc) {
                    bundle.putLong("user_id", ylcVar.user_id);
                } else if ((ylcVar instanceof smc) || (ylcVar instanceof qmc)) {
                    bundle.putLong("chat_id", ylcVar.channel_id);
                }
                ku1 ku1Var = new ku1(bundle);
                ku1Var.Ra = yedVar;
                launchActivity2.v0(ku1Var, false, true);
                return;
            case 3:
                x8 x8Var = (x8) this.b;
                bvb bvbVar = (bvb) this.c;
                String str5 = LaunchActivity.I1;
                sk.r0(x8Var, md6.M0(2131753848, null), md6.M0(2131751028, null) + "\n" + bvbVar.text, null);
                return;
            case 4:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                w31 w31Var = (w31) this.c;
                String str6 = LaunchActivity.I1;
                if (launchActivity3.U || !LaunchActivity.M1) {
                    return;
                }
                w31Var.j();
                return;
            case 5:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                oed oedVar = (oed) this.c;
                String str7 = LaunchActivity.I1;
                launchActivity4.l0(oedVar);
                return;
            case 6:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                la3 la3Var = (la3) this.c;
                String str8 = LaunchActivity.I1;
                launchActivity5.s0.getView().setVisibility(4);
                if (pm.S1()) {
                    ActionBarLayout actionBarLayout = launchActivity5.t0;
                    if (actionBarLayout == null || actionBarLayout.getView() == null || launchActivity5.t0.getView().getVisibility() != 0) {
                        i = 4;
                    } else {
                        i = 4;
                        launchActivity5.t0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity5.u0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity5.u0.getView().setVisibility(i);
                    }
                }
                if (la3Var != null) {
                    la3Var.run();
                    return;
                }
                return;
            case 7:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                oxe oxeVar = (oxe) this.c;
                String str9 = LaunchActivity.I1;
                launchActivity6.u0(oxeVar);
                return;
            case 8:
                LaunchActivity launchActivity7 = (LaunchActivity) this.b;
                o11 o11Var = (o11) this.c;
                String str10 = LaunchActivity.I1;
                launchActivity7.S0 = null;
                launchActivity7.T0 = null;
                launchActivity7.U0 = null;
                launchActivity7.V0 = null;
                launchActivity7.Y0 = null;
                launchActivity7.W0 = null;
                if (o11Var != null) {
                    o11Var.b();
                    return;
                }
                return;
            case 9:
                o11 o11Var2 = (o11) this.b;
                bf bfVar = (bf) this.c;
                String str11 = LaunchActivity.I1;
                if (o11Var2 != null) {
                    o11Var2.b();
                }
                bfVar.dismiss();
                return;
            case 10:
                LaunchActivity launchActivity8 = (LaunchActivity) this.b;
                String str12 = (String) this.c;
                String str13 = LaunchActivity.I1;
                if (launchActivity8.s0.getFragmentStack().isEmpty()) {
                    return;
                }
                launchActivity8.s0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str12).getQueryParameter("ref")));
                return;
            case 11:
                u56 u56Var = (u56) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList2 = u56Var.c2;
                a89 a89Var = u56Var.m1;
                if (tLObject2 != null) {
                    arrayList2.clear();
                    arrayList2.addAll(((amd) tLObject2).chats);
                    u56Var.C2 = false;
                    u56Var.D2.b(u56Var.h2 + 4);
                    int i8 = 0;
                    while (true) {
                        if (i8 >= a89Var.getChildCount()) {
                            i2 = 0;
                        } else if (a89Var.getChildAt(i8) instanceof s56) {
                            i2 = a89Var.getChildAt(i8).getTop();
                        } else {
                            i8++;
                        }
                    }
                    u56Var.t1();
                    if (u56Var.f2 >= 0 && i2 != 0) {
                        ((h66) a89Var.getLayoutManager()).g1(u56Var.f2 + 1, i2);
                    }
                }
                int max = Math.max(arrayList2.size(), u56Var.G2.b);
                u56Var.r2.j(max, false);
                u56Var.r2.setBagePosition(max / u56Var.G2.c);
                r56 r56Var = u56Var.r2;
                r56Var.L = true;
                r56Var.requestLayout();
                return;
            case 12:
                ((u56) this.b).U0((tb6) this.c, true);
                return;
            case 13:
                m76 m76Var = (m76) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                m76Var.c();
                if (tLObject3 != null) {
                    m76Var.a.l0((oed) tLObject3);
                    return;
                }
                return;
            case 14:
                m76 m76Var2 = (m76) this.b;
                if (((l65) this.c).j()) {
                    sr2.u(null, 2131742274, m76.d(), R.raw.error, 36);
                    return;
                } else {
                    m76Var2.v(new q3g(false), false);
                    return;
                }
            case 15:
                ((FiltersSetupActivity) this.c).i0(((m76) this.b).a.O());
                return;
            case 16:
                s76 s76Var = (s76) this.b;
                if (s76Var.T0 == ((y76) this.c)) {
                    s76Var.performLongClick();
                    s76Var.T0 = null;
                    s76Var.R0.f(true);
                    return;
                }
                return;
            case 17:
                ((u76) this.b).n((ec6) this.c, false);
                return;
            case 18:
                ca6 ca6Var = (ca6) this.b;
                qg2 qg2Var = (qg2) this.c;
                ca6Var.getClass();
                DictationAsr.n0();
                SparseArray sparseArray = new SparseArray();
                int i9 = 0;
                while (ca6Var.d) {
                    try {
                        byte[] readIncomingAudio = NativeInstance.readIncomingAudio();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (readIncomingAudio != null) {
                            ByteBuffer order = ByteBuffer.wrap(readIncomingAudio).order(ByteOrder.LITTLE_ENDIAN);
                            while (order.remaining() >= 8) {
                                int i10 = order.getInt();
                                int i11 = order.getInt() << 1;
                                int position = order.position();
                                if (i11 <= order.remaining()) {
                                    order.position(position + i11);
                                    if (i10 != 0 || ((sharedInstance = VoIPService.getSharedInstance()) != null && !sharedInstance.isMicMute())) {
                                        ba6 ba6Var = (ba6) sparseArray.get(i10);
                                        if (ba6Var == null) {
                                            ba6Var = new ba6(ca6Var, i10);
                                            i4 = i11;
                                            long j3 = ca6Var.f;
                                            i3 = i9;
                                            ca6Var.f = j3 + 1;
                                            ba6Var.f = j3;
                                            if (i10 == 0 && ca6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                ba6Var.k = rd7.g1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i10, ba6Var);
                                        } else {
                                            i3 = i9;
                                            i4 = i11;
                                        }
                                        int i12 = i4 / 2;
                                        if (i12 == 0) {
                                            sqrt = 0.0f;
                                        } else {
                                            double d = 0.0d;
                                            for (int i13 = 0; i13 < i12; i13++) {
                                                int i14 = (i13 << 1) + position;
                                                double d2 = d;
                                                double d3 = (short) ((readIncomingAudio[i14] & 255) | (readIncomingAudio[i14 + 1] << 8));
                                                d = (d3 * d3) + d2;
                                            }
                                            sqrt = (float) Math.sqrt(d / i12);
                                        }
                                        boolean z = sqrt >= 400.0f;
                                        if (z) {
                                            ba6Var.e = currentTimeMillis;
                                        }
                                        if (ba6Var.d == null) {
                                            i9 = i3;
                                            if (z && i9 < 4) {
                                                String str14 = ba6Var.k;
                                                qg2 z0 = str14 != null ? DictationAsr.z0(str14, qg2Var, false) : null;
                                                if (z0 == null || !DictationAsr.R((ym3) z0.b)) {
                                                    z0 = qg2Var;
                                                }
                                                dn3 c = dn3.c(z0, ba6Var);
                                                ba6Var.d = c;
                                                if (c != null) {
                                                    int i15 = i9 + 1;
                                                    ba6Var.h = 0;
                                                    ba6Var.g = 0;
                                                    ba6Var.e();
                                                    ba6Var.c(0, ba6Var.c, ba6Var.b);
                                                    dn3 dn3Var = ba6Var.d;
                                                    byte[] bArr = ba6Var.b;
                                                    int i16 = ba6Var.c;
                                                    j = 0;
                                                    long j4 = dn3Var.c;
                                                    if (j4 != 0) {
                                                        i5 = i15;
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j4, bArr, 0, i16);
                                                        dn3Var.b(nativeSessionPush2);
                                                    } else {
                                                        i5 = i15;
                                                    }
                                                    ba6Var.c = 0;
                                                    i9 = i5;
                                                    if (ba6Var.d == null) {
                                                        ba6Var.d(position, i4, readIncomingAudio);
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (ba6Var.d == null) {
                                            }
                                        } else {
                                            i9 = i3;
                                            j = 0;
                                        }
                                        ba6Var.c(position, i4, readIncomingAudio);
                                        dn3 dn3Var2 = ba6Var.d;
                                        long j5 = dn3Var2.c;
                                        if (j5 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j5, readIncomingAudio, position, i4);
                                            dn3Var2.b(nativeSessionPush);
                                        }
                                        ba6Var.a();
                                        str = null;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) ca6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i17 = 0; i17 < sparseArray.size(); i17++) {
                                    ba6 ba6Var2 = (ba6) sparseArray.valueAt(i17);
                                    long j6 = currentTimeMillis - ba6Var2.e;
                                    dn3 dn3Var3 = ba6Var2.d;
                                    if (dn3Var3 != null) {
                                        if (j6 > 6000) {
                                            dn3Var3.a();
                                            ba6Var2.d = null;
                                            i9--;
                                            ba6Var2.b();
                                            ba6Var2.e();
                                        } else if (j6 > 1600 && ba6Var2.i && !ba6Var2.j.isEmpty()) {
                                            ba6Var2.b();
                                            ba6Var2.g = ba6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                str = null;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                            ba6 ba6Var3 = (ba6) sparseArray.valueAt(i18);
                            dn3 dn3Var4 = ba6Var3.d;
                            if (dn3Var4 != null) {
                                dn3Var4.a();
                                ba6Var3.d = null;
                            }
                            ba6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            xc4.e("Dictation: live captions", th);
                            for (int i19 = 0; i19 < sparseArray.size(); i19++) {
                                ba6 ba6Var4 = (ba6) sparseArray.valueAt(i19);
                                dn3 dn3Var5 = ba6Var4.d;
                                if (dn3Var5 != null) {
                                    dn3Var5.a();
                                    ba6Var4.d = null;
                                }
                                ba6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i20 = 0; i20 < sparseArray.size(); i20++) {
                                ba6 ba6Var5 = (ba6) sparseArray.valueAt(i20);
                                dn3 dn3Var6 = ba6Var5.d;
                                if (dn3Var6 != null) {
                                    dn3Var6.a();
                                    ba6Var5.d = null;
                                }
                                ba6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i21 = 0; i21 < sparseArray.size(); i21++) {
                    ba6 ba6Var6 = (ba6) sparseArray.valueAt(i21);
                    dn3 dn3Var7 = ba6Var6.d;
                    if (dn3Var7 != null) {
                        dn3Var7.a();
                        ba6Var6.d = null;
                    }
                    ba6Var6.b();
                }
                return;
            case 19:
                ((v9b) this.b).L(ProfileActivity.m3(((wa6) this.c).c));
                return;
            case 20:
                y78 y78Var = (y78) this.b;
                pm.g(((ra6) this.c).w);
                if (pm.H3()) {
                    Toast.makeText(y78Var.getContext(), md6.M0(2131743545, null), 0).show();
                    return;
                }
                return;
            case 21:
                y78 y78Var2 = (y78) this.b;
                wa6 wa6Var = (wa6) this.c;
                long j7 = wa6Var.c;
                f98 f98Var = y78Var2.m0;
                if (j7 != yhf.h(f98Var.g2).e() && ((gb6Var = y78Var2.l0.E0) == null || j7 != pth.n(gb6Var.l()))) {
                    if (f98Var.r3 != null) {
                        for (int i22 = 0; i22 < f98Var.r3.peers.size(); i22++) {
                            if (j7 != pth.n(f98Var.r3.peers.get(i22).peer)) {
                            }
                        }
                    }
                    Context context = y78Var2.getContext();
                    long j8 = wa6Var.c;
                    bq0 bq0Var = new bq0(y78Var2, wa6Var, (byte) 5);
                    d53 d53Var = new d53(b);
                    ny0 ny0Var = new ny0(1, (ave) d53Var, context, false);
                    ny0Var.D();
                    LinearLayout j9 = s98.j(context, 1);
                    TextView k = s98.k(context, 1, 20.0f);
                    fwe.X(k, eve.d5, d53Var);
                    k.setTypeface(pm.o());
                    k.setText(md6.M0(2131751419, null));
                    j9.addView(k, f2i.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    bh5 bh5Var = new bh5(context, d53Var);
                    bh5Var.setText(md6.M0(2131751516, null));
                    j9.addView(bh5Var, f2i.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    gg2 gg2Var = new gg2(4, 21, d53Var, context, true);
                    cg2 checkBoxRound = gg2Var.getCheckBoxRound();
                    int i23 = eve.P6;
                    int i24 = eve.a7;
                    int i25 = eve.e7;
                    checkBoxRound.b(i23, i24, i25);
                    gg2Var.e(md6.M0(2131751425, null), null, false, true, false);
                    gg2Var.setOnClickListener(new cj(gg2Var, b));
                    int i26 = eve.c6;
                    km9 d0 = eve.d0(eve.u0(i26, d53Var), 2, -1);
                    bwe M = fwe.M(i26);
                    gg2Var.setBackground(d0);
                    fwe.j(gg2Var, d0, null, M, d53Var);
                    j9.addView(gg2Var, f2i.o(-1, -2));
                    gg2 gg2Var2 = new gg2(4, 21, d53Var, context, true);
                    gg2Var2.getCheckBoxRound().b(i23, i24, i25);
                    gg2Var2.e(md6.a0(null, null, 2131751510, pth.k(yhf.w0, j8)), null, false, true, false);
                    gg2Var2.setOnClickListener(new cj(gg2Var2, (byte) 3));
                    km9 d02 = eve.d0(eve.u0(i26, d53Var), 2, -1);
                    bwe M2 = fwe.M(i26);
                    gg2Var2.setBackground(d02);
                    fwe.j(gg2Var2, d02, null, M2, d53Var);
                    j9.addView(gg2Var2, f2i.o(-1, -2));
                    gg2 gg2Var3 = new gg2(4, 21, d53Var, context, true);
                    gg2Var3.getCheckBoxRound().b(i23, i24, i25);
                    gg2Var3.e(md6.a0(null, null, 2131751491, pth.k(yhf.w0, j8)), null, false, false, false);
                    gg2Var3.setOnClickListener(new cj(gg2Var3, (byte) 4));
                    km9 d03 = eve.d0(eve.u0(i26, d53Var), 2, -1);
                    bwe M3 = fwe.M(i26);
                    gg2Var3.setBackground(d03);
                    fwe.j(gg2Var3, d03, null, M3, d53Var);
                    j9.addView(gg2Var3, f2i.o(-1, -2));
                    mse mseVar = new mse(context, d53Var);
                    mseVar.setBackgroundColor(-16777216);
                    mseVar.setFixedSize(12);
                    j9.addView(mseVar, f2i.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    e61 e61Var = new e61(d53Var, context, true);
                    e61Var.i(md6.M0(2131751436, null), false, true);
                    e61Var.setOnClickListener(new aj(gg2Var, gg2Var2, gg2Var3, bq0Var, ny0Var, (byte) 8));
                    frameLayout.addView(e61Var, f2i.d(-1, 48.0f, jq7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j9.addView(frameLayout, f2i.o(-1, -2));
                    ny0Var.Q = j9;
                    ny0Var.show();
                    return;
                }
                xje xjeVar = new xje();
                xjeVar.call = y78Var2.S;
                xjeVar.messages.add(Integer.valueOf(wa6Var.a));
                ConnectionsManager.getInstance(y78Var2.R).sendRequest(xjeVar, null);
                y78Var2.b(wa6Var.a);
                return;
            case 22:
                gb6 gb6Var2 = (gb6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                int size3 = arrayList3.size();
                int i27 = 0;
                while (i27 < size3) {
                    Object obj = arrayList3.get(i27);
                    i27++;
                    q4d q4dVar = (q4d) obj;
                    jq7.f(gb6Var2.e).k(jq7.I2, Long.valueOf(q4dVar.call.id), q4dVar, Boolean.TRUE);
                }
                return;
            case 23:
                yte yteVar = (yte) this.b;
                String str15 = (String) this.c;
                int i28 = LocalTranslate.a;
                yteVar.presentFragment(new icf(str15));
                return;
            case 24:
                nc6 nc6Var = (nc6) this.b;
                rw5 rw5Var = (rw5) this.c;
                int i29 = LocalTranslate.a;
                nc6Var.n = true;
                if (nc6Var.r) {
                    pm.r(nc6Var);
                }
                nc6Var.r = false;
                rw5Var.run();
                return;
            case 25:
                qe6 qe6Var = (qe6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.c;
                if (gLSurfaceView.getWidth() == 0 || gLSurfaceView.getHeight() == 0) {
                    return;
                }
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((gLSurfaceView.getHeight() * gLSurfaceView.getWidth()) << 2);
                GLES20.glReadPixels(0, 0, gLSurfaceView.getWidth(), gLSurfaceView.getHeight(), 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(gLSurfaceView.getWidth(), gLSurfaceView.getHeight(), Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                Matrix matrix = new Matrix();
                matrix.preScale(1.0f, -1.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, createBitmap.getWidth(), createBitmap.getHeight(), matrix, false);
                createBitmap.recycle();
                pm.h3(new vt5(qe6Var, createBitmap2, gLSurfaceView, (byte) 22));
                return;
            case 26:
                qe6 qe6Var2 = (qe6) this.b;
                cf6 cf6Var = (cf6) this.c;
                qe6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                qe6Var2.n0(cf6Var.f);
                qe6Var2.y = false;
                return;
            case 27:
                ((EditText) this.b).removeTextChangedListener((l00) this.c);
                return;
            case 28:
                zg6 zg6Var = (zg6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                xg6 xg6Var = zg6Var.a;
                int i30 = 0;
                while (true) {
                    zj2[] zj2VarArr = xg6Var.f;
                    if (i30 >= zj2VarArr.length) {
                        runnable2.run();
                        xg6Var.e = false;
                        return;
                    } else {
                        zj2VarArr[i30].E(0.0f);
                        i30++;
                    }
                }
            default:
                ih6 ih6Var = (ih6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                pj6 pj6Var = ih6Var.H;
                pj6Var.O1(false, false);
                pm.x1(ih6Var.a);
                pj6Var.S1((igd) tLObject4, false);
                return;
        }
    }
}
