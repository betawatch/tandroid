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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xb6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x05fc A[Catch: all -> 0x069a, InterruptedException -> 0x06dc, TryCatch #3 {InterruptedException -> 0x06dc, all -> 0x069a, blocks: (B:100:0x04e4, B:102:0x04e8, B:104:0x04f2, B:105:0x04fc, B:107:0x0504, B:109:0x051a, B:111:0x0521, B:114:0x0527, B:117:0x052d, B:119:0x0535, B:121:0x054a, B:123:0x054e, B:124:0x055d, B:125:0x0565, B:132:0x05a0, B:133:0x05a2, B:138:0x05ab, B:140:0x05af, B:142:0x05b8, B:144:0x05c3, B:146:0x05cb, B:148:0x05ea, B:149:0x05f2, B:150:0x05f8, B:152:0x05fc, B:157:0x0608, B:159:0x0613, B:160:0x061a, B:168:0x0570, B:170:0x058a, B:178:0x0621, B:180:0x062b, B:183:0x0630, B:185:0x0636, B:189:0x064a, B:194:0x065f, B:196:0x0663, B:198:0x066b, B:191:0x0672, B:205:0x0675), top: B:99:0x04e4 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        ByteBuffer byteBuffer;
        long j;
        String nativeSessionPush;
        String nativeSessionPush2;
        VoIPService sharedInstance;
        wl6 wl6Var;
        int i4;
        int i5;
        float f = 0.0f;
        byte b = 5;
        byte b2 = 2;
        switch (this.a) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str = LaunchActivity.G1;
                if (!(tLObject instanceof TL_account.resolvedBusinessChatLinks)) {
                    launchActivity.F0(ek.K(launchActivity, on6.M0(2131752691, null), on6.M0(2131752687, null)));
                    return;
                }
                TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject;
                ep7.s1(launchActivity.S).k4(resolvedbusinesschatlinks.users, false);
                ep7.s1(launchActivity.S).d4(resolvedbusinesschatlinks.chats, false);
                sr7.a0(launchActivity.S).q1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                Bundle bundle = new Bundle();
                TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                if (peer instanceof TLRPC.TL_peerUser) {
                    bundle.putLong("user_id", peer.user_id);
                } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                    bundle.putLong("chat_id", peer.channel_id);
                }
                zw1 zw1Var = new zw1(bundle);
                zw1Var.Oa = resolvedbusinesschatlinks;
                launchActivity.u0(zw1Var, false, true);
                return;
            case 1:
                x8 x8Var = (x8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                String str2 = LaunchActivity.G1;
                ek.r0(x8Var, on6.M0(2131753880, null), on6.M0(2131751064, null) + "\n" + tL_error.text, null);
                return;
            case 2:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                TL_account.Password password = (TL_account.Password) this.c;
                String str3 = LaunchActivity.G1;
                launchActivity2.k0(password);
                return;
            case 3:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                w41 w41Var = (w41) this.c;
                String str4 = LaunchActivity.G1;
                if (launchActivity3.U || !LaunchActivity.K1) {
                    return;
                }
                w41Var.j();
                return;
            case 4:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                pi3 pi3Var = (pi3) this.c;
                String str5 = LaunchActivity.G1;
                launchActivity4.s0.getView().setVisibility(4);
                if (cm.R1()) {
                    ActionBarLayout actionBarLayout = launchActivity4.t0;
                    if (actionBarLayout == null || actionBarLayout.getView() == null || launchActivity4.t0.getView().getVisibility() != 0) {
                        i = 4;
                    } else {
                        i = 4;
                        launchActivity4.t0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity4.u0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity4.u0.getView().setVisibility(i);
                    }
                }
                if (pi3Var != null) {
                    pi3Var.run();
                    return;
                }
                return;
            case 5:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                f9c f9cVar = (f9c) this.c;
                String str6 = LaunchActivity.G1;
                launchActivity5.t0(f9cVar);
                return;
            case 6:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                k21 k21Var = (k21) this.c;
                String str7 = LaunchActivity.G1;
                launchActivity6.S0 = null;
                launchActivity6.T0 = null;
                launchActivity6.U0 = null;
                launchActivity6.V0 = null;
                launchActivity6.Y0 = null;
                launchActivity6.W0 = null;
                if (k21Var != null) {
                    k21Var.b();
                    return;
                }
                return;
            case 7:
                k21 k21Var2 = (k21) this.b;
                ee eeVar = (ee) this.c;
                String str8 = LaunchActivity.G1;
                if (k21Var2 != null) {
                    k21Var2.b();
                }
                eeVar.dismiss();
                return;
            case 8:
                LaunchActivity launchActivity7 = (LaunchActivity) this.b;
                String str9 = (String) this.c;
                String str10 = LaunchActivity.G1;
                if (launchActivity7.s0.getFragmentStack().isEmpty()) {
                    return;
                }
                launchActivity7.s0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str9).getQueryParameter("ref")));
                return;
            case 9:
                ig6 ig6Var = (ig6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList = ig6Var.c2;
                bn9 bn9Var = ig6Var.m1;
                if (tLObject2 != null) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_chats) tLObject2).chats);
                    ig6Var.C2 = false;
                    ig6Var.D2.b(ig6Var.h2 + 4);
                    int i6 = 0;
                    while (true) {
                        if (i6 >= bn9Var.getChildCount()) {
                            i2 = 0;
                        } else if (bn9Var.getChildAt(i6) instanceof gg6) {
                            i2 = bn9Var.getChildAt(i6).getTop();
                        } else {
                            i6++;
                        }
                    }
                    ig6Var.s1();
                    if (ig6Var.f2 >= 0 && i2 != 0) {
                        ((ug6) bn9Var.getLayoutManager()).g1(ig6Var.f2 + 1, i2);
                    }
                }
                int max = Math.max(arrayList.size(), ig6Var.G2.b);
                ig6Var.r2.j(max, false);
                ig6Var.r2.setBagePosition(max / ig6Var.G2.c);
                fg6 fg6Var = ig6Var.r2;
                fg6Var.L = true;
                fg6Var.requestLayout();
                return;
            case 10:
                ((ig6) this.b).T0((jm6) this.c, true);
                return;
            case 11:
                bi6 bi6Var = (bi6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                bi6Var.c();
                if (tLObject3 != null) {
                    bi6Var.a.k0((TL_account.Password) tLObject3);
                    return;
                }
                return;
            case 12:
                bi6 bi6Var2 = (bi6) this.b;
                if (((ce5) this.c).f()) {
                    xv2.v(null, 2131742446, bi6.d(), R.raw.error, 36);
                    return;
                } else {
                    bi6Var2.v(new vfd(false), false);
                    return;
                }
            case 13:
                ((FiltersSetupActivity) this.c).j0(((bi6) this.b).a.N());
                return;
            case 14:
                hi6 hi6Var = (hi6) this.b;
                if (hi6Var.T0 == ((ni6) this.c)) {
                    hi6Var.performLongClick();
                    hi6Var.T0 = null;
                    hi6Var.R0.e(true);
                    return;
                }
                return;
            case 15:
                ((ji6) this.b).m((um6) this.c, false);
                return;
            case 16:
                rk6 rk6Var = (rk6) this.b;
                re3 re3Var = (re3) this.c;
                rk6Var.getClass();
                DictationAsr.d0();
                SparseArray sparseArray = new SparseArray();
                int i7 = 0;
                while (rk6Var.d) {
                    try {
                        byte[] readIncomingAudio = NativeInstance.readIncomingAudio();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (readIncomingAudio != null) {
                            ByteBuffer order = ByteBuffer.wrap(readIncomingAudio).order(ByteOrder.LITTLE_ENDIAN);
                            while (order.remaining() >= 8) {
                                int i8 = order.getInt();
                                int i9 = order.getInt() << 1;
                                int position = order.position();
                                if (i9 <= order.remaining()) {
                                    order.position(position + i9);
                                    if (i8 != 0 || ((sharedInstance = VoIPService.getSharedInstance()) != null && !sharedInstance.isMicMute())) {
                                        qk6 qk6Var = (qk6) sparseArray.get(i8);
                                        if (qk6Var == null) {
                                            qk6Var = new qk6(rk6Var, i8);
                                            long j2 = rk6Var.f;
                                            i3 = i9;
                                            rk6Var.f = j2 + 1;
                                            qk6Var.f = j2;
                                            if (i8 == 0 && rk6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                qk6Var.k = ep7.e1().getString("tinylid_lang", null);
                                            }
                                            sparseArray.put(i8, qk6Var);
                                        } else {
                                            i3 = i9;
                                        }
                                        int i10 = i3 / 2;
                                        if (i10 == 0) {
                                            byteBuffer = order;
                                        } else {
                                            double d = 0.0d;
                                            int i11 = 0;
                                            while (i11 < i10) {
                                                int i12 = (i11 << 1) + position;
                                                short s = (short) ((readIncomingAudio[i12] & 255) | (readIncomingAudio[i12 + 1] << 8));
                                                ByteBuffer byteBuffer2 = order;
                                                double d2 = s;
                                                d = (d2 * d2) + d;
                                                i11++;
                                                order = byteBuffer2;
                                            }
                                            byteBuffer = order;
                                            f = (float) Math.sqrt(d / i10);
                                        }
                                        boolean z = f >= 400.0f;
                                        if (z) {
                                            qk6Var.e = currentTimeMillis;
                                        }
                                        if (qk6Var.d == null) {
                                            if (z && i7 < 4) {
                                                String str11 = qk6Var.k;
                                                re3 p0 = str11 != null ? DictationAsr.p0(str11, re3Var, false) : null;
                                                if (p0 == null || !DictationAsr.I((yr3) p0.b)) {
                                                    p0 = re3Var;
                                                }
                                                ds3 c = ds3.c(p0, qk6Var);
                                                qk6Var.d = c;
                                                if (c != null) {
                                                    i7++;
                                                    qk6Var.h = 0;
                                                    qk6Var.g = 0;
                                                    qk6Var.e();
                                                    qk6Var.c(0, qk6Var.c, qk6Var.b);
                                                    ds3 ds3Var = qk6Var.d;
                                                    byte[] bArr = qk6Var.b;
                                                    int i13 = qk6Var.c;
                                                    j = 0;
                                                    long j3 = ds3Var.c;
                                                    if (j3 != 0) {
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr, 0, i13);
                                                        ds3Var.b(nativeSessionPush2);
                                                    }
                                                    qk6Var.c = 0;
                                                    if (qk6Var.d == null) {
                                                        qk6Var.d(position, i3, readIncomingAudio);
                                                        order = byteBuffer;
                                                        f = 0.0f;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (qk6Var.d == null) {
                                            }
                                        } else {
                                            j = 0;
                                        }
                                        int i14 = i3;
                                        qk6Var.c(position, i14, readIncomingAudio);
                                        ds3 ds3Var2 = qk6Var.d;
                                        long j4 = ds3Var2.c;
                                        if (j4 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j4, readIncomingAudio, position, i14);
                                            ds3Var2.b(nativeSessionPush);
                                        }
                                        qk6Var.a();
                                        order = byteBuffer;
                                        f = 0.0f;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) rk6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                    qk6 qk6Var2 = (qk6) sparseArray.valueAt(i15);
                                    long j5 = currentTimeMillis - qk6Var2.e;
                                    ds3 ds3Var3 = qk6Var2.d;
                                    if (ds3Var3 != null) {
                                        if (j5 > 6000) {
                                            ds3Var3.a();
                                            qk6Var2.d = null;
                                            i7--;
                                            qk6Var2.b();
                                            qk6Var2.e();
                                        } else if (j5 > 1600 && qk6Var2.i && !qk6Var2.j.isEmpty()) {
                                            qk6Var2.b();
                                            qk6Var2.g = qk6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                f = 0.0f;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                            qk6 qk6Var3 = (qk6) sparseArray.valueAt(i16);
                            ds3 ds3Var4 = qk6Var3.d;
                            if (ds3Var4 != null) {
                                ds3Var4.a();
                                qk6Var3.d = null;
                            }
                            qk6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            pj4.e("Dictation: live captions", th);
                            for (int i17 = 0; i17 < sparseArray.size(); i17++) {
                                qk6 qk6Var4 = (qk6) sparseArray.valueAt(i17);
                                ds3 ds3Var5 = qk6Var4.d;
                                if (ds3Var5 != null) {
                                    ds3Var5.a();
                                    qk6Var4.d = null;
                                }
                                qk6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                                qk6 qk6Var5 = (qk6) sparseArray.valueAt(i18);
                                ds3 ds3Var6 = qk6Var5.d;
                                if (ds3Var6 != null) {
                                    ds3Var6.a();
                                    qk6Var5.d = null;
                                }
                                qk6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseArray.size(); i19++) {
                    qk6 qk6Var6 = (qk6) sparseArray.valueAt(i19);
                    ds3 ds3Var7 = qk6Var6.d;
                    if (ds3Var7 != null) {
                        ds3Var7.a();
                        qk6Var6.d = null;
                    }
                    qk6Var6.b();
                }
                return;
            case 17:
                ((kub) this.b).L(ProfileActivity.i3(((ml6) this.c).c));
                return;
            case 18:
                mk8 mk8Var = (mk8) this.b;
                cm.g(((hl6) this.c).w);
                if (cm.F3()) {
                    Toast.makeText(mk8Var.getContext(), on6.M0(2131743714, null), 0).show();
                    return;
                }
                return;
            case 19:
                mk8 mk8Var2 = (mk8) this.b;
                ml6 ml6Var = (ml6) this.c;
                long j6 = ml6Var.c;
                xl8 xl8Var = mk8Var2.m0;
                if (j6 != ztc.h(xl8Var.g2).e() && ((wl6Var = mk8Var2.l0.E0) == null || j6 != gl3.n(wl6Var.l()))) {
                    if (xl8Var.r3 != null) {
                        for (int i20 = 0; i20 < xl8Var.r3.peers.size(); i20++) {
                            if (j6 != gl3.n(xl8Var.r3.peers.get(i20).peer)) {
                            }
                        }
                    }
                    Context context = mk8Var2.getContext();
                    long j7 = ml6Var.c;
                    pq0 pq0Var = new pq0(mk8Var2, ml6Var, b);
                    x93 x93Var = new x93(b2);
                    jz0 jz0Var = new jz0(1, (f6c) x93Var, context, false);
                    jz0Var.D();
                    LinearLayout k = le9.k(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    m7c.X(textView, j6c.d5, x93Var);
                    textView.setTypeface(cm.o());
                    textView.setText(on6.M0(2131751455, null));
                    k.addView(textView, zdf.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    qq5 qq5Var = new qq5(context, x93Var);
                    qq5Var.setText(on6.M0(2131751552, null));
                    k.addView(qq5Var, zdf.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    gk2 gk2Var = new gk2(context, 4, 21, true, x93Var);
                    ck2 checkBoxRound = gk2Var.getCheckBoxRound();
                    int i21 = j6c.P6;
                    int i22 = j6c.a7;
                    int i23 = j6c.e7;
                    checkBoxRound.b(i21, i22, i23);
                    gk2Var.e(on6.M0(2131751461, null), null, false, true, false);
                    gk2Var.setOnClickListener(new me(gk2Var, b2));
                    int i24 = j6c.c6;
                    w2a c0 = j6c.c0(j6c.u0(i24, x93Var), 2, -1);
                    i7c M = m7c.M(i24);
                    gk2Var.setBackground(c0);
                    m7c.j(gk2Var, c0, null, M, x93Var);
                    k.addView(gk2Var, zdf.o(-1, -2));
                    gk2 gk2Var2 = new gk2(context, 4, 21, true, x93Var);
                    gk2Var2.getCheckBoxRound().b(i21, i22, i23);
                    gk2Var2.e(on6.a0(null, null, 2131751546, gl3.k(ztc.w0, j7)), null, false, true, false);
                    gk2Var2.setOnClickListener(new me(gk2Var2, (byte) 3));
                    w2a c02 = j6c.c0(j6c.u0(i24, x93Var), 2, -1);
                    i7c M2 = m7c.M(i24);
                    gk2Var2.setBackground(c02);
                    m7c.j(gk2Var2, c02, null, M2, x93Var);
                    k.addView(gk2Var2, zdf.o(-1, -2));
                    gk2 gk2Var3 = new gk2(context, 4, 21, true, x93Var);
                    gk2Var3.getCheckBoxRound().b(i21, i22, i23);
                    gk2Var3.e(on6.a0(null, null, 2131751527, gl3.k(ztc.w0, j7)), null, false, false, false);
                    gk2Var3.setOnClickListener(new me(gk2Var3, (byte) 4));
                    w2a c03 = j6c.c0(j6c.u0(i24, x93Var), 2, -1);
                    i7c M3 = m7c.M(i24);
                    gk2Var3.setBackground(c03);
                    m7c.j(gk2Var3, c03, null, M3, x93Var);
                    k.addView(gk2Var3, zdf.o(-1, -2));
                    r3c r3cVar = new r3c(context, x93Var);
                    r3cVar.setBackgroundColor(-16777216);
                    r3cVar.setFixedSize(12);
                    k.addView(r3cVar, zdf.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    f71 f71Var = new f71(x93Var, context, true);
                    f71Var.i(on6.M0(2131751472, null), false, true);
                    f71Var.setOnClickListener(new ii(gk2Var, gk2Var2, gk2Var3, pq0Var, jz0Var, (byte) 8));
                    frameLayout.addView(f71Var, zdf.d(-1, 48.0f, v18.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    k.addView(frameLayout, zdf.o(-1, -2));
                    jz0Var.Q = k;
                    jz0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = mk8Var2.S;
                deletegroupcallmessages.messages.add(Integer.valueOf(ml6Var.a));
                ConnectionsManager.getInstance(mk8Var2.R).sendRequest(deletegroupcallmessages, null);
                mk8Var2.b(ml6Var.a);
                return;
            case 20:
                wl6 wl6Var2 = (wl6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                int size = arrayList2.size();
                int i25 = 0;
                while (i25 < size) {
                    Object obj = arrayList2.get(i25);
                    i25++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    v18.f(wl6Var2.e).k(v18.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 21:
                vo6 vo6Var = (vo6) this.b;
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
                cm.f3(new t46(vo6Var, createBitmap2, gLSurfaceView, (byte) 19));
                return;
            case 22:
                vo6 vo6Var2 = (vo6) this.b;
                ip6 ip6Var = (ip6) this.c;
                vo6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                vo6Var2.o0(ip6Var.f);
                vo6Var2.y = false;
                return;
            case 23:
                ((EditText) this.b).removeTextChangedListener((h00) this.c);
                return;
            case 24:
                fr6 fr6Var = (fr6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                dr6 dr6Var = fr6Var.a;
                int i26 = 0;
                while (true) {
                    co2[] co2VarArr = dr6Var.f;
                    if (i26 >= co2VarArr.length) {
                        runnable2.run();
                        dr6Var.e = false;
                        return;
                    } else {
                        co2VarArr[i26].E(0.0f);
                        i26++;
                    }
                }
            case 25:
                nr6 nr6Var = (nr6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ut6 ut6Var = nr6Var.H;
                ut6Var.G1(false, false);
                cm.w1(nr6Var.a);
                ut6Var.K1((TLRPC.TL_auth_authorization) tLObject4, false);
                return;
            case 26:
                nr6 nr6Var2 = (nr6) this.b;
                String str12 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = nr6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c2 = z2 ? q8a.c(cm.j1(str12), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                lr6 lr6Var = new lr6(nr6Var2, b2);
                if (z2) {
                    TL_account.Password password2 = nr6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = q8a.d(c2, password2.srp_id, password2.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                        tL_error2.text = "PASSWORD_HASH_INVALID";
                        lr6Var.run(null, tL_error2);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i4 = ((e) nr6Var2.H).currentAccount;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_auth_checkPassword, lr6Var, 10);
                        return;
                    }
                }
                return;
            case 27:
                fs6 fs6Var = (fs6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                fs6Var.T.G1(false, false);
                cm.w1(fs6Var.T.fragmentView.findFocus());
                fs6Var.T.K1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = fs6Var.S;
                if (fileLocation != null) {
                    Utilities.f.b(new xb6(fs6Var, fileLocation, (byte) 28));
                    return;
                }
                return;
            case 28:
                fs6 fs6Var2 = (fs6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i5 = ((e) fs6Var2.T).currentAccount;
                ep7 s1 = ep7.s1(i5);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(kj4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.L2 = cyb.h(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.L2, true);
                    return;
                }
                return;
            default:
                gs6 gs6Var = (gs6) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                ut6 ut6Var2 = gs6Var.K;
                ut6Var2.G1(false, true);
                if (tL_error3 != null) {
                    if (tL_error3.text.equals("2FA_RECENT_CONFIRM")) {
                        ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131745718, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        ut6Var2.H1(on6.M0(2131745674, null), tL_error3.text);
                        return;
                    }
                }
                if (gs6Var.r == null || gs6Var.s == null || gs6Var.w == null) {
                    ut6Var2.S1(0, true, null, true);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("phoneFormated", gs6Var.r);
                bundle2.putString("phoneHash", gs6Var.s);
                bundle2.putString("code", gs6Var.w);
                ut6Var2.S1(5, true, bundle2, false);
                return;
        }
    }
}
